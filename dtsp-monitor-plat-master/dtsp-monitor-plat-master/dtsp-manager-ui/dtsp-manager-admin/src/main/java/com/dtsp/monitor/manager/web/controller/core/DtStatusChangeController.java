package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;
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
import com.dtsp.monitor.data.system.pub.domain.DtStatusChange;
import com.dtsp.monitor.data.system.pub.service.IDtStatusChangeService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 营业状态变更Controller
 * 
 * @author sh
 * @date 2025-06-22
 */
@Controller
@RequestMapping("/pub/statusChange")
public class DtStatusChangeController extends BaseController
{
    private String prefix = "core/statusChange";

    @Autowired
    private IDtStatusChangeService dtStatusChangeService;

    @RequiresPermissions("pub:statusChange:view")
    @GetMapping()
    public String statusChange()
    {
        return prefix + "/statusChange";
    }

    /**
     * 查询营业状态变更列表
     */
    @RequiresPermissions("pub:statusChange:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtStatusChange dtStatusChange)
    {
        startPage();
        List<DtStatusChange> list = dtStatusChangeService.selectDtStatusChangeList(dtStatusChange);
        return getDataTable(list);
    }

    /**
     * 导出营业状态变更列表
     */
    @RequiresPermissions("pub:statusChange:export")
    @Log(title = "营业状态变更", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtStatusChange dtStatusChange)
    {
        List<DtStatusChange> list = dtStatusChangeService.selectDtStatusChangeList(dtStatusChange);
        ExcelUtil<DtStatusChange> util = new ExcelUtil<DtStatusChange>(DtStatusChange.class);
        return util.exportExcel(list, "营业状态变更数据");
    }

    /**
     * 新增营业状态变更
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存营业状态变更
     */
    @RequiresPermissions("pub:statusChange:add")
    @Log(title = "营业状态变更", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtStatusChange dtStatusChange)
    {
        return toAjax(dtStatusChangeService.insertDtStatusChange(dtStatusChange));
    }

    /**
     * 修改营业状态变更
     */
    @RequiresPermissions("pub:statusChange:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtStatusChange dtStatusChange = dtStatusChangeService.selectDtStatusChangeById(id);
        mmap.put("dtStatusChange", dtStatusChange);
        return prefix + "/edit";
    }

    /**
     * 修改保存营业状态变更
     */
    @RequiresPermissions("pub:statusChange:edit")
    @Log(title = "营业状态变更", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtStatusChange dtStatusChange)
    {
        return toAjax(dtStatusChangeService.updateDtStatusChange(dtStatusChange));
    }

    /**
     * 删除营业状态变更
     */
    @RequiresPermissions("pub:statusChange:remove")
    @Log(title = "营业状态变更", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtStatusChangeService.deleteDtStatusChangeByIds(ids));
    }
}
