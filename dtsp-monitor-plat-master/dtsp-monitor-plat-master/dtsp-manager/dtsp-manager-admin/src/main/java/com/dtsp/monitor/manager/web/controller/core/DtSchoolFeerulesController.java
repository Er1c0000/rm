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
import com.dtsp.monitor.data.system.pub.domain.DtSchoolFeerules;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolFeerulesService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 驾校培训收费标准Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/schoolFeerules")
public class DtSchoolFeerulesController extends BaseController
{
    private String prefix = "core/schoolFeerules";

    @Autowired
    private IDtSchoolFeerulesService dtSchoolFeerulesService;

    @RequiresPermissions("core:schoolFeerules:view")
    @GetMapping()
    public String schoolFeerules()
    {
        return prefix + "/schoolFeerules";
    }

    /**
     * 查询驾校培训收费标准列表
     */
    @RequiresPermissions("core:schoolFeerules:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtSchoolFeerules dtSchoolFeerules)
    {
        startPage();
        List<DtSchoolFeerules> list = dtSchoolFeerulesService.selectDtSchoolFeerulesList(dtSchoolFeerules);
        return getDataTable(list);
    }

    /**
     * 导出驾校培训收费标准列表
     */
    @RequiresPermissions("core:schoolFeerules:export")
    @Log(title = "导出驾校培训收费标准", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtSchoolFeerules dtSchoolFeerules)
    {
        List<DtSchoolFeerules> list = dtSchoolFeerulesService.selectDtSchoolFeerulesList(dtSchoolFeerules);
        ExcelUtil<DtSchoolFeerules> util = new ExcelUtil<DtSchoolFeerules>(DtSchoolFeerules.class);
        return util.exportExcel(list, "驾校培训收费标准数据");
    }

    /**
     * 新增驾校培训收费标准
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存驾校培训收费标准
     */
    @RequiresPermissions("core:schoolFeerules:add")
    @Log(title = "新增驾校培训收费标准", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtSchoolFeerules dtSchoolFeerules)
    {
        return toAjax(dtSchoolFeerulesService.insertDtSchoolFeerules(dtSchoolFeerules));
    }

    /**
     * 修改驾校培训收费标准
     */
    @RequiresPermissions("core:schoolFeerules:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtSchoolFeerules dtSchoolFeerules = dtSchoolFeerulesService.selectDtSchoolFeerulesById(id);
        mmap.put("dtSchoolFeerules", dtSchoolFeerules);
        return prefix + "/edit";
    }

    /**
     * 修改保存驾校培训收费标准
     */
    @RequiresPermissions("core:schoolFeerules:edit")
    @Log(title = "修改驾校培训收费标准", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtSchoolFeerules dtSchoolFeerules)
    {
        return toAjax(dtSchoolFeerulesService.updateDtSchoolFeerules(dtSchoolFeerules));
    }

    /**
     * 删除驾校培训收费标准
     */
    @RequiresPermissions("core:schoolFeerules:remove")
    @Log(title = "删除驾校培训收费标准", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtSchoolFeerulesService.deleteDtSchoolFeerulesByIds(ids));
    }
}
