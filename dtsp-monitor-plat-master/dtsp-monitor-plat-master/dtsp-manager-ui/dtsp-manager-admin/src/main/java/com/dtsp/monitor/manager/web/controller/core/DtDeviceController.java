package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.service.ICommonService;
import com.dtsp.monitor.data.system.pub.service.IDtDeviceService;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.enums.BusinessType;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;

/**
 * 计时终端Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/device")
public class DtDeviceController extends BaseController
{
    private String prefix = "core/device";

    @Autowired
    private IDtDeviceService dtDeviceService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;

    @RequiresPermissions("core:device:view")
    @GetMapping()
    public String device()
    {
        return prefix + "/device";
    }

    /**
     * 查询计时终端列表
     */
    @RequiresPermissions("core:device:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtDevice dtDevice)
    {
        if(StringUtils.isNotNull(dtDevice.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtDevice.getJurid());
            dtDevice.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtDevice.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtDevice.setSchoolids(schoolids);
        }
        startPage();
        List<DtDevice> list = dtDeviceService.selectDtDeviceList(dtDevice);
        return getDataTable(list);
    }

    /**
     * 导出计时终端列表
     */
    @RequiresPermissions("core:device:export")
    @Log(title = "导出计时终端列表", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtDevice dtDevice)
    {
        if(StringUtils.isNotNull(dtDevice.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtDevice.getJurid());
            dtDevice.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtDevice.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtDevice.setSchoolids(schoolids);
        }
        List<DtDevice> list = dtDeviceService.selectDtDeviceList(dtDevice);
        ExcelUtil<DtDevice> util = new ExcelUtil<DtDevice>(DtDevice.class);
        return util.exportExcel(list, "计时终端数据");
    }

    /**
     * 新增保存计时终端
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
     * 新增保存计时终端
     */
    @RequiresPermissions("core:device:add")
    @Log(title = "新增保存计时终端", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtDevice dtDevice)
    {
        DtSchool dtSchool = new DtSchool();
        dtSchool.setInscode(dtDevice.getInscode());
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        if(list.size() == 1) {
            dtDevice.setSchoolName(list.get(0).getSchoolname());
            dtDevice.setCheckStatus(1);
            dtDevice.setSyncStatus(2);
            dtDevice.setSourceType(1);
            dtDevice.setDelstatus(0);
            return toAjax(dtDeviceService.insertDtDevice(dtDevice));
        }else{
            return AjaxResult.error("培训机构编号不存在或不唯一");
        }

    }

    /**
     * 修改计时终端
     */
    @RequiresPermissions("core:device:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        DtDevice dtDevice = dtDeviceService.selectDtDeviceById(id);
        mmap.put("dtDevice", dtDevice);
        return prefix + "/edit";
    }

    /**
     * 修改保存计时终端
     */
    @RequiresPermissions("core:device:edit")
    @Log(title = "修改保存计时终端", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtDevice dtDevice)
    {
        return toAjax(dtDeviceService.updateDtDevice(dtDevice));
    }

    /**
     * 删除计时终端
     */
    @RequiresPermissions("core:device:remove")
    @Log(title = "删除计时终端", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtDeviceService.deleteDtDeviceByIds(ids));
    }

    @RequiresPermissions("core:device:changeSyncStatus")
    @Log(title = "变更计时终端备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        return toAjax(commonService.changeSyncStatus("device",ids,syncStatus,reason));
    }

    @RequiresPermissions("core:device:changeCheckStatus")
    @Log(title = "变更计时终端审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        return toAjax(commonService.changeCheckStatus("device",ids,checkStatus,reason));
    }

    @RequiresPermissions("core:device:changeBlackStatus")
    @Log(title = "变更计时终端拉黑状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeBlackStatus")
    @ResponseBody
    public AjaxResult changeBlackStatus(String ids,Integer blackStatus,String reason)
    {
        return toAjax(commonService.changeBlackStatus("device",ids,blackStatus,reason));
    }

    /**
     * @Author liuchuanping
     * @Description 计时终端解除绑定
     * @Date 2024/07/22 16:56
     * @Param * @param null
     * @return * @return {@link null }
     **/
    @RequiresPermissions("core:device:bind")
    @Log(title = "变更计时终端绑定状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeBindStatus")
    @ResponseBody
    public AjaxResult changeBindStatus(Integer id)
    {

        int row = dtDeviceService.changeBindStatus(id);
        if (row > 0){
            return AjaxResult.success();
        }
        return AjaxResult.error("修改失败");
    }

    /**
     * @Author liuchuaning
     * @Description 计时终端解除备案
     * @Date 2024/07/23 11:02
     * @Param * @param null
     * @return * @return {@link null }
     **/
    @RequiresPermissions("core:device:sync")
    @Log(title = "变更计时终端解除备案", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatuss")
    @ResponseBody
    public AjaxResult changeSyncStatuss(Integer id)
    {

        int row = dtDeviceService.changeSyncStatuss(id);
        if (row > 0){
            return AjaxResult.success();
        }
        return AjaxResult.error("修改失败");
    }

    @RequiresPermissions("core:device:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView()
    {
        return prefix + "/syncStatusView";
    }

    @RequiresPermissions("core:device:checkStatusView")
    @GetMapping("/checkStatusView")
    public String checkStatusView()
    {
        return prefix + "/checkStatusView";
    }

    @RequiresPermissions("core:device:blackStatusView")
    @GetMapping("/blackStatusView")
    public String blackStatusView()
    {
        return prefix + "/blackStatusView";
    }

    @RequiresPermissions("core:device:dtl")
    @GetMapping("/dtl/{id}")
    public String dtl(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtDevice dtDevice = dtDeviceService.selectDtDeviceById(id);
        mmap.put("dtDevice", dtDevice);
        return prefix + "/dtl";
    }
}
