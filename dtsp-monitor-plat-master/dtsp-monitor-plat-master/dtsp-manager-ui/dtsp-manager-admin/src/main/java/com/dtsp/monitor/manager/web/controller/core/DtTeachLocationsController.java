package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.dtsp.monitor.base.common.enums.LogLevel;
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
import com.dtsp.monitor.data.system.pub.domain.DtTeachLocations;
import com.dtsp.monitor.data.system.pub.service.IDtTeachLocationsService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;

/**
 * 培训过程位置数据Controller
 * 
 * @author sh
 * @date 2024-07-27
 */
@Controller
@RequestMapping("/pub/locations")
public class DtTeachLocationsController extends BaseController
{
    private String prefix = "pub/locations";

    @Autowired
    private IDtTeachLocationsService dtTeachLocationsService;

    @RequiresPermissions("pub:locations:view")
    @GetMapping()
    public String locations()
    {
        return prefix + "/locations";
    }


    /**
     * 导出培训过程位置数据列表
     */
    @RequiresPermissions("pub:locations:export")
    @Log(title = "导出培训过程位置数据", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTeachLocations dtTeachLocations)
    {
        List<DtTeachLocations> list = dtTeachLocationsService.selectDtTeachLocationsList(dtTeachLocations);
        ExcelUtil<DtTeachLocations> util = new ExcelUtil<DtTeachLocations>(DtTeachLocations.class);
        return util.exportExcel(list, "培训过程位置数据数据");
    }


    /**
     * 新增保存培训过程位置数据
     */
    @RequiresPermissions("pub:locations:add")
    @Log(title = "新增培训过程位置数据", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTeachLocations dtTeachLocations)
    {
        return toAjax(dtTeachLocationsService.insertDtTeachLocations(dtTeachLocations));
    }

    /**
     * 修改培训过程位置数据
     */
    @RequiresPermissions("pub:locations:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTeachLocations dtTeachLocations = dtTeachLocationsService.selectDtTeachLocationsById(id);
        mmap.put("dtTeachLocations", dtTeachLocations);
        return prefix + "/edit";
    }

    /**
     * 修改保存培训过程位置数据
     */
    @RequiresPermissions("pub:locations:edit")
    @Log(title = "修改培训过程位置数据", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTeachLocations dtTeachLocations)
    {
        return toAjax(dtTeachLocationsService.updateDtTeachLocations(dtTeachLocations));
    }

}
