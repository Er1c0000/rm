package com.dtsp.monitor.manager.web.controller.core;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.DtTraintype;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.domain.DtBasedataCheck;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.manager.system.service.ISysDictDataService;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 教练信息Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Slf4j
@Controller
@RequestMapping("/core/coach")
public class DtCoachController extends BaseController
{
    private String prefix = "core/coach";

    @Autowired
    private IDtCoachService dtCoachService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtSchoolService dtSchoolService;

    @Autowired
    private IDtBasedataCheckService dtBasedataCheckService;

    @Autowired
    private IDtJurisdictionService dtJurisdictionService;

    @Autowired
    private IDtFileService dtFileService;
    @Autowired
    private ISysDictDataService sysDictDataService;

    @RequiresPermissions("core:coach:view")
    @GetMapping()
    public String coach()
    {
        return prefix + "/coach";
    }

    /**
     * 查询教练信息列表
     */
    @RequiresPermissions("core:coach:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtCoach dtCoach)
    {
        if(StringUtils.isNotEmpty(dtCoach.getNamePy()) && StringUtils.isNotNull(dtCoach.getNamePy())){
            dtCoach.setNamePy(dtCoach.getNamePy().toLowerCase());
        }
        Set<String> inscodes = new HashSet<>();
        if(StringUtils.isNotEmpty(dtCoach.getSchoolName()) && StringUtils.isNotNull(dtCoach.getSchoolName())){
            List<DtSchool> schools = dtSchoolService.queryBySchoolname(dtCoach.getSchoolName());
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
                /*Set<String> inscodes = schools.stream()
                        .map(DtSchool::getInscode)
                        .collect(Collectors.toCollection(HashSet::new));*/

            }
        }
        if(StringUtils.isNotEmpty(dtCoach.getDistrict()) && StringUtils.isNotNull(dtCoach.getDistrict())) {
            DtSchool dtSchool = new DtSchool();
            dtSchool.setDistrict(dtCoach.getDistrict());
            List<DtSchool> schools = dtSchoolService.selectDtSchoolList(dtSchool);
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
            }
        }
        if(!inscodes.isEmpty()){
            dtCoach.setInscodes(inscodes);
        }

        if(StringUtils.isNotNull(dtCoach.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCoach.getJurid());
            dtCoach.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCoach.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCoach.setSchoolids(schoolids);
        }
        startPage();
        List<DtCoach> list = dtCoachService.queryDtCoachList(dtCoach);
        return getDataTable(list);
    }

    /**
     * 导出教练信息列表
     */
    @RequiresPermissions("core:coach:export")
    @Log(title = "导出教练信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtCoach dtCoach)
    {
        if(StringUtils.isNotEmpty(dtCoach.getNamePy()) && StringUtils.isNotNull(dtCoach.getNamePy())){
            dtCoach.setNamePy(dtCoach.getNamePy().toLowerCase());
        }
        Set<String> inscodes = new HashSet<>();
        if(StringUtils.isNotEmpty(dtCoach.getSchoolName()) && StringUtils.isNotNull(dtCoach.getSchoolName())){
            List<DtSchool> schools = dtSchoolService.queryBySchoolname(dtCoach.getSchoolName());
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
                /*Set<String> inscodes = schools.stream()
                        .map(DtSchool::getInscode)
                        .collect(Collectors.toCollection(HashSet::new));*/

            }
        }
        if(StringUtils.isNotEmpty(dtCoach.getDistrict()) && StringUtils.isNotNull(dtCoach.getDistrict())) {
            DtSchool dtSchool = new DtSchool();
            dtSchool.setDistrict(dtCoach.getDistrict());
            List<DtSchool> schools = dtSchoolService.selectDtSchoolList(dtSchool);
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
            }
        }
        if(!inscodes.isEmpty()){
            dtCoach.setInscodes(inscodes);
        }

        if(StringUtils.isNotNull(dtCoach.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCoach.getJurid());
            dtCoach.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCoach.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCoach.setSchoolids(schoolids);
        }
        List<DtCoach> list = dtCoachService.selectDtCoachList(dtCoach);
        ExcelUtil<DtCoach> util = new ExcelUtil<DtCoach>(DtCoach.class);
        return util.exportExcel(list, "教练信息数据");
    }


    /**
     * 新增保存教练信息
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        return prefix + "/add";
    }
    /**
     * 新增保存教练信息
     */
    @RequiresPermissions("core:coach:add")
    @Log(title = "新增教练信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtCoach dtCoach = JSON.parseObject(str, DtCoach.class);
        DtSchool dtSchool = new DtSchool();
        dtSchool.setInscode(dtCoach.getInscode());
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        if(list.size() == 1) {
            if(null!=photo){
                //上传文件
                RestResult<ImageResponse> result = commonService.uploadImage("12", photo);
                if(result.getErrorcode().equals("000000")){
                    dtCoach.setPhoto(String.valueOf(result.getData().getId()));
                }else{
                    return AjaxResult.error(result.getMessage());
                }
            }
            dtCoach.setEmploystatus(1);
            dtCoach.setSyncStatus(2);
            dtCoach.setCheckStatus(1);
            dtCoach.setBlackStatus(0);
            return toAjax(dtCoachService.insertDtCoach(dtCoach));
        }else{
            return AjaxResult.error("培训机构编号不存在或不唯一");
        }

    }

    /**
     * 修改教练信息
     */
    @RequiresPermissions("core:coach:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        DtCoach dtCoach = dtCoachService.selectDtCoachById(id);
        mmap.put("dtCoach", dtCoach);
        List<DtTraintype> dripermitteds = sysDictDataService.selectTraintype("dt_common_traintype") ;
        List<DtTraintype> teachpermitteds = sysDictDataService.selectTraintype("dt_common_traintype") ;
        String[] dripermitted = dtCoach.getDripermitted().split(",");//准驾车型
        String[] teachpermitted = dtCoach.getTeachpermitted().split(",");//准教车型
        if(dripermitteds.size()>0){
            for (DtTraintype type : dripermitteds) {
                for (String dri : dripermitted) {
                    if(type.getId().equals(dri)){
                        type.setFlag(true);
                        break;
                    }
                }
            }
        }
        if(teachpermitteds.size()>0){
            for (DtTraintype type : teachpermitteds) {
                for (String teach : teachpermitted) {
                    if(type.getId().equals(teach)){
                        type.setFlag(true);
                        break;
                    }
                }
            }
        }
        mmap.put("dripermitteds", dripermitteds);
        mmap.put("teachpermitteds", teachpermitteds);
        return prefix + "/edit";
    }

    /**
     * 修改保存教练信息
     */
    @RequiresPermissions("core:coach:edit")
    @Log(title = "修改教练信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtCoach dtCoach = JSON.parseObject(str, DtCoach.class);
        if(null!=photo){
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("12", photo);
            if(result.getErrorcode().equals("000000")){
                dtCoach.setPhoto(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtCoachService.updateDtCoach(dtCoach));
    }

    /**
     * 删除车辆信息
     */
    @RequiresPermissions("core:coach:remove")
    @Log(title = "删除教练信息", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtCoachService.deleteDtCoachByIds(ids));
    }

    @RequiresPermissions("core:coach:changeSyncStatus")
    @Log(title = "变更教练备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        return toAjax(commonService.changeSyncStatus("coach",ids,syncStatus,reason));
    }

    @RequiresPermissions("core:coach:changeCheckStatus")
    @Log(title = "变更教练审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        return toAjax(commonService.changeCheckStatus("coach",ids,checkStatus,reason));
    }

    @RequiresPermissions("core:coach:changeBlackStatus")
    @Log(title = "变更教练拉黑状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeBlackStatus")
    @ResponseBody
    public AjaxResult changeBlackStatus(String ids,Integer blackStatus,String reason)
    {
        return toAjax(commonService.changeBlackStatus("coach",ids,blackStatus,reason));
    }

    @RequiresPermissions("core:coach:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView()
    {
        return prefix + "/syncStatusView";
    }

    @RequiresPermissions("core:coach:checkStatusView")
    @GetMapping("/checkStatusView")
    public String checkStatusView()
    {
        return prefix + "/checkStatusView";
    }

    @RequiresPermissions("core:coach:blackStatusView")
    @GetMapping("/blackStatusView")
    public String blackStatusView()
    {
        return prefix + "/blackStatusView";
    }

    @RequiresPermissions("core:coach:edit")
    @Log(title = "变更教练培训状态", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/changeBusistatus")
    @ResponseBody
    public AjaxResult changeBusistatus(String ids,Integer busistatus,String reason)
    {
        /*dtCoach.setUpdateBy(ShiroUtils.getSysUser().getUserName());
        return toAjax(dtCoachService.changeBusistatus(dtCoach));*/
        return toAjax(commonService.changeBusistatus("coach",ids,busistatus,reason));

    }

    @GetMapping("/dtl/{id}")
    public String dtl(@PathVariable("id") Long id,ModelMap mmap)
    {
        DtCoach dtCoach = dtCoachService.selectDtCoachById(id);
        //转入转出证明 photo1
        if(StringUtils.isNotNull(dtCoach.getPhoto1()) || StringUtils.isNotEmpty(dtCoach.getPhoto1())){
            DtFile file = new DtFile();
            file.setFileId(Long.valueOf(dtCoach.getPhoto1()));
            List<DtFile> files1 = dtFileService.selectDtFileList(file);
            if(!files1.isEmpty()){
                dtCoach.setPhoto1(files1.get(0).getUrl());
            }
        }
        //驾驶证照片 photo2
        if(StringUtils.isNotNull(dtCoach.getPhoto2()) || StringUtils.isNotEmpty(dtCoach.getPhoto2())){
            DtFile file = new DtFile();
            file.setFileId(Long.valueOf(dtCoach.getPhoto2()));
            List<DtFile> files = dtFileService.selectDtFileList(file);
            if(!files.isEmpty()){
                dtCoach.setPhoto2(files.get(0).getUrl());
            }
        }
        //行驶证照片 drilicenseprint
        if(StringUtils.isNotNull(dtCoach.getDrilicenseprint()) || StringUtils.isNotEmpty(dtCoach.getDrilicenseprint())){
            DtFile file = new DtFile();
            file.setFileId(Long.valueOf(dtCoach.getDrilicenseprint()));
            List<DtFile> files = dtFileService.selectDtFileList(file);
            if(!files.isEmpty()){
                dtCoach.setDrilicenseprint(files.get(0).getUrl());
            }
        }
        //转入转出证明 photo1
        if(StringUtils.isNotNull(dtCoach.getPhoto()) || StringUtils.isNotEmpty(dtCoach.getPhoto())){
            DtFile file = new DtFile();
            try {
                Long num = Long.parseLong(dtCoach.getPhoto());
                file.setFileId(num);
                List<DtFile> files = dtFileService.selectDtFileList(file);
                if(!files.isEmpty()){
                    dtCoach.setPhotourl(files.get(0).getUrl());
                }
            }catch (Exception e){
                dtCoach.setPhotourl(dtCoach.getPhoto());
            }

        }

        mmap.put("dtCoach", dtCoach);

        DtBasedataCheck check = new DtBasedataCheck();
        check.setObjId(dtCoach.getId());
        check.setCheckType(3L);
        List<DtBasedataCheck> operates = dtBasedataCheckService.selectDtBasedataCheckList(check);
        mmap.put("operates", operates);


        return prefix + "/dtl";
    }

    @RequiresPermissions("core:coach:createNamePy")
    @Log(title = "生成教练姓名拼音", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/createNamePy")
    @ResponseBody
    public AjaxResult createNamePy(DtCoach dtCoach)
    {
        List<DtCoach> dtCoachList = this.dtCoachService.list(new LambdaQueryWrapper<DtCoach>().isNotNull(DtCoach::getCoachName));
        this.dtCoachService.createNamePy(dtCoachList);
        return AjaxResult.success("处理完毕");
    }
}
