package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.alibaba.fastjson.JSON;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.DtTraintype;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtExamine;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.manager.system.service.ISysDictDataService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.enums.BusinessType;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import org.springframework.web.multipart.MultipartFile;

/**
 * 考核员信息Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/examine")
public class DtExamineController extends BaseController
{
    private String prefix = "core/examine";

    @Autowired
    private IDtExamineService dtExamineService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private ISysDictDataService sysDictDataService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtSchoolChgbasedataService dtSchoolChgbasedataService;
    @Autowired
    private ISysDictDataService dictDataService;

    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @RequiresPermissions("core:examine:view")
    @GetMapping()
    public String examine()
    {
        return prefix + "/examine";
    }

    /**
     * 查询考核员信息列表
     */
    @RequiresPermissions("core:examine:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtExamine dtExamine)
    {
        if(StringUtils.isNotNull(dtExamine.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtExamine.getJurid());
            dtExamine.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtExamine.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtExamine.setSchoolids(schoolids);
        }
        startPage();
        List<DtExamine> list = dtExamineService.selectDtExamineList(dtExamine);
        return getDataTable(list);
    }


    /**
     * 导出考核员信息列表
     */
    @RequiresPermissions("core:examine:export")
    @Log(title = "导出考核员信息列表", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtExamine dtExamine)
    {
        if(StringUtils.isNotNull(dtExamine.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtExamine.getJurid());
            dtExamine.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtExamine.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtExamine.setSchoolids(schoolids);
        }
        List<DtExamine> list = dtExamineService.selectDtExamineList(dtExamine);
        ExcelUtil<DtExamine> util = new ExcelUtil<DtExamine>(DtExamine.class);
        return util.exportExcel(list, "考核员信息数据");
    }

    /**
     * 新增保存考核员信息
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
     * 新增保存考核员信息
     */
    @RequiresPermissions("core:examine:add")
    @Log(title = "新增保存考核员信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtExamine dtExamine = JSON.parseObject(str, DtExamine.class);
        DtSchool dtSchool = new DtSchool();
        dtSchool.setInscode(dtExamine.getInscode());
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        if(list.size() == 1) {
            if(null!=photo){
                //上传文件
                RestResult<ImageResponse> result = commonService.uploadImage("14", photo);
                if(result.getErrorcode().equals("000000")){
                    dtExamine.setPhoto(String.valueOf(result.getData().getId()));
                }else{
                    return AjaxResult.error(result.getMessage());
                }
            }
            //dtExamine.setPhoto("1");
            dtExamine.setSchoolName(list.get(0).getSchoolname());
            dtExamine.setCheckStatus(1);
            dtExamine.setSyncStatus(2);
            dtExamine.setSourceType(1);
            dtExamine.setDelstatus(0);
            dtExamine.setEmploystatus(0);
            return toAjax(dtExamineService.insertDtExamine(dtExamine));
        }else{
            return AjaxResult.error("培训机构编号不存在或不唯一");
        }

    }

    /**
     * 修改考核员信息
     */
    @RequiresPermissions("core:examine:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        DtExamine dtExamine = dtExamineService.selectDtExamineById(id);
        mmap.put("dtExamine", dtExamine);
        List<DtTraintype> dripermitteds = sysDictDataService.selectTraintype("dt_common_traintype") ;
        List<DtTraintype> teachpermitteds = sysDictDataService.selectTraintype("dt_common_traintype") ;
        String[] dripermitted = dtExamine.getDripermitted().split(",");//准驾车型
        String[] teachpermitted = dtExamine.getTeachpermitted().split(",");//准教车型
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
     * 修改保存考核员信息
     */
    @RequiresPermissions("core:examine:edit")
    @Log(title = "修改保存考核员信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtExamine dtExamine = JSON.parseObject(str, DtExamine.class);
        if(null!=photo){
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("14", photo);
            if(result.getErrorcode().equals("000000")){
                dtExamine.setPhoto(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtExamineService.updateDtExamine(dtExamine));
    }

    /**
     * 删除考核员信息
     */
    @RequiresPermissions("core:examine:remove")
    @Log(title = "删除考核员信息", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtExamineService.deleteDtExamineByIds(ids));
    }

    @RequiresPermissions("core:examine:changeSyncStatus")
    @Log(title = "变更考核员备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        return toAjax(commonService.changeSyncStatus("examine",ids,syncStatus,reason));
    }

    @RequiresPermissions("core:examine:changeCheckStatus")
    @Log(title = "变更考核员审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        return toAjax(commonService.changeCheckStatus("examine",ids,checkStatus,reason));
    }

    @RequiresPermissions("core:examine:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView()
    {
        return prefix + "/syncStatusView";
    }

    @RequiresPermissions("core:examine:checkStatusView")
    @GetMapping("/checkStatusView")
    public String checkStatusView()
    {
        return prefix + "/checkStatusView";
    }

    @GetMapping("/dtl/{id}")
    public String dtl(@PathVariable("id") Integer id,ModelMap mmap)
    {
        DtExamine dtExamine = dtExamineService.selectDtExamineById(id);
        mmap.put("dtExamine", dtExamine);

        /*String sexvalue = dictDataService.selectDictLabel("dt_common_sex", String.valueOf(dtExamine.getSex()));
        dtExamine.setSexvalue(sexvalue);

        String occupationlevelvalue = dictDataService.selectDictLabel("dt_common_occupationlevel", String.valueOf(dtExamine.getOccupationlevel()));
        dtExamine.setOccupationlevelvalue(occupationlevelvalue);

        String employstatusvalue = dictDataService.selectDictLabel("dt_common_employstatus", String.valueOf(dtExamine.getEmploystatus()));
        dtExamine.setEmploystatusvalue(employstatusvalue);

        String syncstatusvalue = dictDataService.selectDictLabel("dt_common_syncstatus", String.valueOf(dtExamine.getSyncStatus()));
        dtExamine.setSyncStatusvalue(syncstatusvalue);

        String checkstatusvalue = dictDataService.selectDictLabel("dt_common_checkstatus", String.valueOf(dtExamine.getCheckStatus()));
        dtExamine.setCheckStatusvalue(checkstatusvalue);

        String sourcetypevalue = dictDataService.selectDictLabel("dt_common_sourcetype", String.valueOf(dtExamine.getSourceType()));
        dtExamine.setSourceTypevalue(sourcetypevalue);

        String delstatusvalue = dictDataService.selectDictLabel("dt_common_delstatus", String.valueOf(dtExamine.getDelstatus()));
        dtExamine.setDelstatusvalue(delstatusvalue);*/

        /*DtSchoolChgbasedata data = new DtSchoolChgbasedata();
        data.setBasecode(dtExamine.getExamnum());
        data.setChgtype("exa");
        List<DtSchoolChgbasedata> chgs = dtSchoolChgbasedataService.selectDtSchoolChgbasedataList(data);
        mmap.put("chgs", chgs);*/

        return prefix + "/dtl";
    }
}
