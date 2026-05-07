package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdiction;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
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
import com.dtsp.monitor.data.system.pub.domain.DtJurisdictionRegion;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionRegionService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 管辖区路面培训路段Controller
 * 
 * @author sh
 * @date 2024-08-06
 */
@Controller
@RequestMapping("/core/jurisdictionRegion")
public class DtJurisdictionRegionController extends BaseController
{
    private String prefix = "core/jurisdictionRegion";

    @Autowired
    private IDtJurisdictionRegionService dtJurisdictionRegionService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;

    @RequiresPermissions("core:jurisdictionRegion:view")
    @GetMapping()
    public String jurisdictionRegion()
    {
        return prefix + "/jurisdictionRegion";
    }

    /**
     * 查询管辖区路面培训路段列表
     */
    @RequiresPermissions("core:jurisdictionRegion:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtJurisdictionRegion dtJurisdictionRegion)
    {
        startPage();
        List<DtJurisdictionRegion> list = dtJurisdictionRegionService.selectDtJurisdictionRegionList(dtJurisdictionRegion);
        return getDataTable(list);
    }

    /**
     * 导出管辖区路面培训路段列表
     */
    @RequiresPermissions("core:jurisdictionRegion:export")
    @Log(title = "导出管辖区路面培训路段", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtJurisdictionRegion dtJurisdictionRegion)
    {
        List<DtJurisdictionRegion> list = dtJurisdictionRegionService.selectDtJurisdictionRegionList(dtJurisdictionRegion);
        ExcelUtil<DtJurisdictionRegion> util = new ExcelUtil<DtJurisdictionRegion>(DtJurisdictionRegion.class);
        return util.exportExcel(list, "管辖区路面培训路段数据");
    }

    /**
     * 新增管辖区路面培训路段
     */
    @GetMapping("/add/{juridId}")
    public String add(@PathVariable("juridId") Long juridId, ModelMap mmap)
    {
        DtJurisdiction jurisdiction = dtJurisdictionService.selectDtJurisdictionByJurid(juridId);
        mmap.put("jurname", jurisdiction.getJurname());
        mmap.put("juridId", juridId);
        return prefix + "/add";
    }

    /**
     * 新增保存管辖区路面培训路段
     */
    @RequiresPermissions("core:jurisdictionRegion:add")
    @Log(title = "新增管辖区路面培训路段", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtJurisdictionRegion dtJurisdictionRegion)
    {
        dtJurisdictionRegion.setCreateBy(ShiroUtils.getSysUser().getUserName());
        return toAjax(dtJurisdictionRegionService.insertDtJurisdictionRegion(dtJurisdictionRegion));
    }

    /**
     * 修改管辖区路面培训路段
     */
    @RequiresPermissions("core:jurisdictionRegion:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtJurisdictionRegion dtJurisdictionRegion = dtJurisdictionRegionService.selectDtJurisdictionRegionById(id);
        mmap.put("dtJurisdictionRegion", dtJurisdictionRegion);
        return prefix + "/edit";
    }

    /**
     * 修改保存管辖区路面培训路段
     */
    @RequiresPermissions("core:jurisdictionRegion:edit")
    @Log(title = "修改管辖区路面培训路段", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtJurisdictionRegion dtJurisdictionRegion)
    {
        dtJurisdictionRegion.setUpdateBy(ShiroUtils.getSysUser().getUserName());

        return toAjax(dtJurisdictionRegionService.updateDtJurisdictionRegion(dtJurisdictionRegion));
    }

    /**
     * 删除管辖区路面培训路段
     */
    @RequiresPermissions("core:jurisdictionRegion:remove")
    @Log(title = "删除管辖区路面培训路段", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtJurisdictionRegionService.deleteDtJurisdictionRegionByIds(ids));
    }
}
