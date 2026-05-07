package com.dtsp.monitor.manager.web.controller.core;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.Vo.StudentGraduateVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentResponse;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentVo;
import com.dtsp.monitor.data.system.pub.domain.*;
import com.dtsp.monitor.data.system.pub.service.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

/**
 * 学员Controller
 *
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/student")
public class DtStudentController extends BaseController {

    private static final Logger logger = LoggerFactory.getLogger(DtStudentController.class);

    private String prefix = "core/student";
    @Autowired
    private IDtStudentService dtStudentService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtFileService dtFileService;
    @Autowired
    private IDtCityService dtCityService;

    @Autowired
    private IDtStudentGraduateService dtStudentGraduateService;

    @RequiresPermissions("core:student:view")
    @GetMapping()
    public String student(ModelMap mmap) {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = new ArrayList<>();
        //List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        return prefix + "/student";
    }

    /**
     * 查询学员列表
     */
    @RequiresPermissions("core:student:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtStudentQuery dtStudent) {
        logger.info("查询学员列表,请求参数：{}", JSONObject.toJSONString(dtStudent));
        /*if(Objects.nonNull(dtStudent.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudent.getJurid());
            dtStudent.setJurids(jurids);
        }*/
        Set<String> inscodes = new HashSet<>();
        if(StringUtils.isNotEmpty(dtStudent.getSchoolname()) && StringUtils.isNotNull(dtStudent.getSchoolname())){
            List<DtSchool> schools = dtSchoolService.queryBySchoolname(dtStudent.getSchoolname());
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
                /*inscodes = schools.stream()
                        .map(DtSchool::getInscode)
                        .collect(Collectors.toCollection(HashSet::new));*/
            }
        }
        if(StringUtils.isNotEmpty(dtStudent.getDistrict()) && StringUtils.isNotNull(dtStudent.getDistrict())) {
            DtSchool dtSchool = new DtSchool();
            dtSchool.setDistrict(dtStudent.getDistrict());
            List<DtSchool> schools = dtSchoolService.selectDtSchoolList(dtSchool);
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
            }
        }
        if(!inscodes.isEmpty()){
            dtStudent.setInscodes(inscodes);
        }
        if(Objects.nonNull(dtStudent.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudent.getJurid());
            dtStudent.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtStudent.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtStudent.setSchoolids(schoolids);
        }
        startPage();
        List<DtStudentResponse> list = dtStudentService.selectStudentList(dtStudent);
        return getDataTable(list);
    }

    /**
     * 导出学员列表
     */
    @RequiresPermissions("core:student:export")
    @Log(title = "导出学员", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtStudent dtStudent) {
        if(Objects.nonNull(dtStudent.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudent.getJurid());
            dtStudent.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtStudent.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtStudent.setSchoolids(schoolids);
        }
        List<DtStudent> list = dtStudentService.selectDtStudentList(dtStudent);
        ExcelUtil<DtStudent> util = new ExcelUtil<DtStudent>(DtStudent.class);
        return util.exportExcel(list, "学员数据");
    }

    /**
     * 详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Integer id, ModelMap mmap) {
        DtStudentVo dtStudent = dtStudentService.selectDtStudentVoById(id);

        //头像
        if(StringUtils.isNotNull(dtStudent.getPhoto()) || StringUtils.isNotEmpty(dtStudent.getPhoto())){
            Set<String> fileids = new HashSet<>();
            fileids.add(dtStudent.getPhoto());
            List<DtFile> files = dtFileService.queryByFileids(fileids);
            if(!files.isEmpty()){
                dtStudent.setAvatar(files.get(0).getUrl());
            }else{
                dtStudent.setAvatar(dtStudent.getPhoto());
            }
            /*DtFile file = new DtFile();
            file.setFileId(Long.valueOf(dtStudent.getPhoto()));
            List<DtFile> files1 = dtFileService.selectDtFileList(file);
            if(!files1.isEmpty()){
                dtStudent.setAvatar(files1.get(0).getUrl());
            }*/
        }
        //转入转出证明 photo1
        if(StringUtils.isNotNull(dtStudent.getPhoto1()) || StringUtils.isNotEmpty(dtStudent.getPhoto1())){
            DtFile file = new DtFile();
            file.setFileId(Long.valueOf(dtStudent.getPhoto1()));
            List<DtFile> files1 = dtFileService.selectDtFileList(file);
            if(!files1.isEmpty()){
                dtStudent.setPhoto1(files1.get(0).getUrl());
            }
        }

        //districtName
        if(StringUtils.isNotNull(dtStudent.getDistrict()) || StringUtils.isNotEmpty(dtStudent.getDistrict())) {
            DtCity city = dtCityService.getCityByCode(dtStudent.getDistrict());
            if(null != city){
                dtStudent.setDistrictName(dtStudent.getDistrictName()+city.getName());
            }

        }
        mmap.put("dtStudent", dtStudent);

        logger.info("结业详情信息，请求参数信息:{}", id);
        DtStudentGraduate dtStudentGraduate = new DtStudentGraduate();
        dtStudentGraduate.setStunum(dtStudent.getStunum());
        List<DtStudentGraduate> graduates = dtStudentGraduateService.selectDtStudentGraduateList(dtStudentGraduate);
        DtStudentGraduate graduate;
        if(!graduates.isEmpty()){
            graduate = graduates.get(0);
            String pdfid = graduates.get(0).getPdfid();
            DtFile file = dtFileService.selectDtFileByFilId(Long.valueOf(pdfid));
            if(null != file){
                graduate.setPdfid(file.getUrl());
            }
        }else{
            graduate = new DtStudentGraduate();
        }
        mmap.put("graduate", graduate);

        return prefix + "/stuDetail";
    }

    /**
     * 变更记录
     */
    @PostMapping("/changeRecord/{id}")
    @ResponseBody
    public TableDataInfo changeRecord(@PathVariable("id") Integer id) {
        logger.info("查询学员变更记录,请求参数：{}", id);
        List<DtStudent> list = dtStudentService.querychangeRecord(id);
        if(ObjectUtil.isNotEmpty(list)) {
            logger.info("查询学员变更记录,返回的记录列表：{}", JSONObject.toJSONString(list));
        }
        return getDataTable(list);
    }

    /**
     * 新增学员
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存学员
     */
    @RequiresPermissions("core:student:add")
    @Log(title = "新增学员", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestParam("str") String str, MultipartFile photo) {
        DtStudent dtStudent = JSON.parseObject(str, DtStudent.class);
        if (null != photo) {
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("10", photo);
            if (result.getErrorcode().equals("000000")) {
                dtStudent.setPhoto(String.valueOf(result.getData().getId()));
            } else {
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtStudentService.insertDtStudent(dtStudent));
    }


    /**
     * 修改学员
     */
    @RequiresPermissions("core:student:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, ModelMap mmap) {
        DtStudent dtStudent = dtStudentService.selectDtStudentById(id);
        mmap.put("dtStudent", dtStudent);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员
     */
    @RequiresPermissions("core:student:edit")
    @Log(title = "修改学员", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestParam("str") String str, MultipartFile photo) {
        DtStudent dtStudent = JSON.parseObject(str, DtStudent.class);
        if (null != photo) {
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("10", photo);
            if (result.getErrorcode().equals("000000")) {
                dtStudent.setPhoto(String.valueOf(result.getData().getId()));
            } else {
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtStudentService.updateDtStudent(dtStudent));
    }

    /**
     * 删除学员
     */
    @RequiresPermissions("core:student:remove")
    @Log(title = "删除学员", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(dtStudentService.deleteDtStudentByIds(ids));
    }

    @RequiresPermissions("core:student:changeSyncStatus")
    @Log(title = "变更学员备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping("/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids, Integer syncStatus, String reason) {
        return toAjax(commonService.changeSyncStatus("student", ids, syncStatus, reason));
    }

    @RequiresPermissions("core:student:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView() {
        return prefix + "/syncStatusView";
    }
}
