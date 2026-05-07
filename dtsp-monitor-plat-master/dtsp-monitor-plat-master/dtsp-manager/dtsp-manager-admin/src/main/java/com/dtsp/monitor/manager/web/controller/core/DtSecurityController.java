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
import com.dtsp.monitor.data.system.pub.domain.DtExamine;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtSecurity;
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
 * 安全员Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/security")
public class DtSecurityController extends BaseController
{
    private String prefix = "core/security";

    @Autowired
    private IDtSecurityService dtSecurityService;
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

    @RequiresPermissions("core:security:view")
    @GetMapping()
    public String security()
    {
        return prefix + "/security";
    }

    /**
     * 查询安全员列表
     */
    @RequiresPermissions("core:security:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtSecurity dtSecurity)
    {
        if(StringUtils.isNotNull(dtSecurity.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtSecurity.getJurid());
            dtSecurity.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtSecurity.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtSecurity.setSchoolids(schoolids);
        }
        startPage();
        List<DtSecurity> list = dtSecurityService.selectDtSecurityList(dtSecurity);
        return getDataTable(list);
    }

    /**
     * 导出安全员列表
     */
    @RequiresPermissions("core:security:export")
    @Log(title = "导出安全员", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtSecurity dtSecurity)
    {
        if(StringUtils.isNotNull(dtSecurity.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtSecurity.getJurid());
            dtSecurity.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtSecurity.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtSecurity.setSchoolids(schoolids);
        }
        List<DtSecurity> list = dtSecurityService.selectDtSecurityList(dtSecurity);
        ExcelUtil<DtSecurity> util = new ExcelUtil<DtSecurity>(DtSecurity.class);
        return util.exportExcel(list, "安全员数据");
    }


    /**
     * 新增保存安全员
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
     * 新增保存安全员
     */
    @RequiresPermissions("core:security:add")
    @Log(title = "新增安全员", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtSecurity dtSecurity = JSON.parseObject(str, DtSecurity.class);
        DtSchool dtSchool = new DtSchool();
        dtSchool.setInscode(dtSecurity.getInscode());
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        if(list.size() == 1){
            if(null!=photo){
                //上传文件
                RestResult<ImageResponse> result = commonService.uploadImage("16", photo);
                if(result.getErrorcode().equals("000000")){
                    dtSecurity.setPhoto(String.valueOf(result.getData().getId()));
                }else{
                    return AjaxResult.error(result.getMessage());
                }
            }
            //dtSecurity.setPhoto("1");
            dtSecurity.setSchoolName(list.get(0).getSchoolname());
            dtSecurity.setCheckStatus(1);
            dtSecurity.setSyncStatus(2);
            dtSecurity.setSourceType(1);
            dtSecurity.setDelstatus(0);
            dtSecurity.setEmploystatus(0);
            return toAjax(dtSecurityService.insertDtSecurity(dtSecurity));
        }else{
            return AjaxResult.error("培训机构编号不存在或不唯一");
        }

    }

    /**
     * 修改安全员
     */
    @RequiresPermissions("core:security:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        DtSecurity dtSecurity = dtSecurityService.selectDtSecurityById(id);
        mmap.put("dtSecurity", dtSecurity);

        List<DtTraintype> dripermitteds = sysDictDataService.selectTraintype("dt_common_traintype") ;
        List<DtTraintype> teachpermitteds = sysDictDataService.selectTraintype("dt_common_traintype") ;
        String[] dripermitted = dtSecurity.getDripermitted().split(",");//准驾车型
        String[] teachpermitted = dtSecurity.getTeachpermitted().split(",");//准教车型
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
     * 修改保存安全员
     */
    @RequiresPermissions("core:security:edit")
    @Log(title = "修改安全员", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtSecurity dtSecurity = JSON.parseObject(str, DtSecurity.class);
        if(null!=photo){
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("16", photo);
            if(result.getErrorcode().equals("000000")){
                dtSecurity.setPhoto(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtSecurityService.updateDtSecurity(dtSecurity));
    }

    /**
     * 删除安全员
     */
    @RequiresPermissions("core:security:remove")
    @Log(title = "删除安全员", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtSecurityService.deleteDtSecurityByIds(ids));
    }

    @RequiresPermissions("core:security:changeSyncStatus")
    @Log(title = "变更安全员备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        return toAjax(commonService.changeSyncStatus("security",ids,syncStatus,reason));
    }

    @RequiresPermissions("core:security:changeCheckStatus")
    @Log(title = "变更安全员审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        return toAjax(commonService.changeCheckStatus("security",ids,checkStatus,reason));
    }

    @RequiresPermissions("core:security:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView()
    {
        return prefix + "/syncStatusView";
    }

    @RequiresPermissions("core:security:checkStatusView")
    @GetMapping("/checkStatusView")
    public String checkStatusView()
    {
        return prefix + "/checkStatusView";
    }

    @GetMapping("/dtl/{id}")
    public String dtl(@PathVariable("id") Long id,ModelMap mmap)
    {
        DtSecurity dtSecurity = dtSecurityService.selectDtSecurityById(id);
        mmap.put("dtSecurity", dtSecurity);

        /*String sexvalue = dictDataService.selectDictLabel("dt_common_sex", String.valueOf(dtSecurity.getSex()));
        dtSecurity.setSexvalue(sexvalue);

        String employstatusvalue = dictDataService.selectDictLabel("dt_common_employstatus", String.valueOf(dtSecurity.getEmploystatus()));
        dtSecurity.setEmploystatusvalue(employstatusvalue);

        String syncstatusvalue = dictDataService.selectDictLabel("dt_common_syncstatus", String.valueOf(dtSecurity.getSyncStatus()));
        dtSecurity.setSyncStatusvalue(syncstatusvalue);

        String checkstatusvalue = dictDataService.selectDictLabel("dt_common_checkstatus", String.valueOf(dtSecurity.getCheckStatus()));
        dtSecurity.setCheckStatusvalue(checkstatusvalue);

        String sourcetypevalue = dictDataService.selectDictLabel("dt_common_sourcetype", String.valueOf(dtSecurity.getSourceType()));
        dtSecurity.setSourceTypevalue(sourcetypevalue);

        String delstatusvalue = dictDataService.selectDictLabel("dt_common_delstatus", String.valueOf(dtSecurity.getDelstatus()));
        dtSecurity.setDelstatusvalue(delstatusvalue);*/

        /*DtSchoolChgbasedata data = new DtSchoolChgbasedata();
        data.setChgtype("sec");
        data.setBasecode(dtSecurity.getSecunum());
        List<DtSchoolChgbasedata> chgs = dtSchoolChgbasedataService.selectDtSchoolChgbasedataList(data);
        mmap.put("chgs", chgs);*/

        return prefix + "/dtl";
    }
}
