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
import com.dtsp.monitor.data.system.pub.domain.DtTeachTime;
import com.dtsp.monitor.data.system.pub.service.IDtTeachTimeService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 学员教学日志学时记录Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/teachTime")
public class DtTeachTimeController extends BaseController
{
    private String prefix = "core/teachTime";

    @Autowired
    private IDtTeachTimeService dtTeachTimeService;

    @RequiresPermissions("core:teachTime:view")
    @GetMapping()
    public String teachTime()
    {
        return prefix + "/teachTime";
    }

    /**
     * 查询学员教学日志学时记录列表
     */
    @RequiresPermissions("core:teachTime:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTeachTime dtTeachTime)
    {
        startPage();
        List<DtTeachTime> list = dtTeachTimeService.selectDtTeachTimeList(dtTeachTime);
        return getDataTable(list);
    }

    /**
     * 导出学员教学日志学时记录列表
     */
    @RequiresPermissions("core:teachTime:export")
    @Log(title = "导出学员教学日志学时记录", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTeachTime dtTeachTime)
    {
        List<DtTeachTime> list = dtTeachTimeService.selectDtTeachTimeList(dtTeachTime);
        ExcelUtil<DtTeachTime> util = new ExcelUtil<DtTeachTime>(DtTeachTime.class);
        return util.exportExcel(list, "学员教学日志学时记录数据");
    }

    /**
     * 新增学员教学日志学时记录
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存学员教学日志学时记录
     */
    @RequiresPermissions("core:teachTime:add")
    @Log(title = "新增学员教学日志学时记录", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTeachTime dtTeachTime)
    {
        return toAjax(dtTeachTimeService.insertDtTeachTime(dtTeachTime));
    }

    /**
     * 修改学员教学日志学时记录
     */
    @RequiresPermissions("core:teachTime:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTeachTime dtTeachTime = dtTeachTimeService.selectDtTeachTimeById(id);
        mmap.put("dtTeachTime", dtTeachTime);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员教学日志学时记录
     */
    @RequiresPermissions("core:teachTime:edit")
    @Log(title = "修改学员教学日志学时记录", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTeachTime dtTeachTime)
    {
        return toAjax(dtTeachTimeService.updateDtTeachTime(dtTeachTime));
    }

    /**
     * 删除学员教学日志学时记录
     */
    @RequiresPermissions("core:teachTime:remove")
    @Log(title = "删除学员教学日志学时记录", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTeachTimeService.deleteDtTeachTimeByIds(ids));
    }
}
