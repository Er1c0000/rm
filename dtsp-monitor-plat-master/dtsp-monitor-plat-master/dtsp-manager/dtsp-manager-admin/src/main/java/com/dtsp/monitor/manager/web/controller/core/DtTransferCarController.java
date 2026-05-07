package com.dtsp.monitor.manager.web.controller.core;

import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCar;
import com.dtsp.monitor.data.system.pub.service.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 车辆转入信息Controller
 * 
 * @author sh
 * @date 2024-12-19
 */
@Controller
@RequestMapping("/core/transferCar")
public class DtTransferCarController extends BaseController
{
    private String prefix = "core/transferCar";

    @Autowired
    private IDtTransferCarService dtTransferCarService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private ClassRecorddtlNotifyService notifyService;

    @RequiresPermissions("core:transferCar:view")
    @GetMapping()
    public String transferCar()
    {
        return prefix + "/transferCar";
    }

    /**
     * 查询车辆转入信息列表
     */
    @RequiresPermissions("core:transferCar:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTransferCar dtCar)
    {
        if(StringUtils.isNotNull(dtCar.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCar.getJurid());
            dtCar.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCar.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCar.setSchoolids(schoolids);
        }
        startPage();
        List<DtTransferCar> list = dtTransferCarService.selectDtTransferCarList(dtCar);
        return getDataTable(list);
    }

    /**
     * 导出车辆转入信息列表
     */
    @RequiresPermissions("core:transferCar:export")
    @Log(title = "导出车辆转入信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTransferCar dtCar)
    {
        if(StringUtils.isNotNull(dtCar.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCar.getJurid());
            dtCar.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCar.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCar.setSchoolids(schoolids);
        }
        List<DtTransferCar> list = dtTransferCarService.selectDtTransferCarList(dtCar);
        ExcelUtil<DtTransferCar> util = new ExcelUtil<DtTransferCar>(DtTransferCar.class);
        return util.exportExcel(list, "车辆转入信息数据");
    }

    /**
     * 新增车辆转入信息
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存车辆转入信息
     */
    @RequiresPermissions("core:transferCar:add")
    @Log(title = "新增车辆转入信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTransferCar dtTransferCar)
    {
        return toAjax(dtTransferCarService.insertDtTransferCar(dtTransferCar));
    }

    /**
     * 修改车辆转入信息
     */
    @RequiresPermissions("core:transferCar:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTransferCar dtTransferCar = dtTransferCarService.selectDtTransferCarById(id);
        mmap.put("dtTransferCar", dtTransferCar);
        return prefix + "/edit";
    }

    /**
     * 修改保存车辆转入信息
     */
    @RequiresPermissions("core:transferCar:edit")
    @Log(title = "修改车辆转入信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTransferCar dtTransferCar)
    {
        return toAjax(dtTransferCarService.updateDtTransferCar(dtTransferCar));
    }

    /**
     * 删除车辆转入信息
     */
    @RequiresPermissions("core:transferCar:remove")
    @Log(title = "删除车辆转入信息", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTransferCarService.deleteDtTransferCarByIds(ids));
    }


    /**
     * 车辆转入备案信息
     * @param ids
     * @return
     */
    @RequiresPermissions("core:transferCar:changeSyncStatus")
    @Log(title = "变更转入车辆备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        DtTransferCar transferCar = this.dtTransferCarService.getById(ids);
        int i = commonService.changeSyncStatus("transferCar",ids, syncStatus,reason);
        if(i > 0){
            Map<String, Object> map = new HashMap<>(16);
            map.put("carnum", transferCar.getTransfernum());
            map.put("result", syncStatus == 2 ? "0" : "1");
            map.put("step", "transfer");
            notifyService.reviewNotify("4", map);
        }
        return toAjax(i);
    }

    @RequiresPermissions("core:transferCar:changeCheckStatus")
    @Log(title = "变更转入车辆审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        DtTransferCar transferCar = this.dtTransferCarService.getById(ids);
        int i = commonService.changeCheckStatus("transferCar",ids,checkStatus,reason);
        if(i > 0){
            Map<String, Object> map = new HashMap<>(16);
            map.put("carnum", transferCar.getTransfernum());
            map.put("result", checkStatus == 1 ? "0" : "1");
            map.put("step", "submit");
            notifyService.reviewNotify("4", map);
        }
        return toAjax(i);
    }




}
