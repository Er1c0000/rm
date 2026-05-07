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
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubjectReexam;
import com.dtsp.monitor.data.system.pub.service.IDtTeachSubjectReexamService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 学员阶段培训复核Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/teachSubjectReexam")
public class DtTeachSubjectReexamController extends BaseController
{
    private String prefix = "core/teachSubjectReexam";

    @Autowired
    private IDtTeachSubjectReexamService dtTeachSubjectReexamService;

    @RequiresPermissions("core:teachSubjectReexam:view")
    @GetMapping()
    public String teachSubjectReexam()
    {
        return prefix + "/teachSubjectReexam";
    }

    /**
     * 查询学员阶段培训复核列表
     */
    @RequiresPermissions("core:teachSubjectReexam:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTeachSubjectReexam dtTeachSubjectReexam)
    {
        startPage();
        List<DtTeachSubjectReexam> list = dtTeachSubjectReexamService.selectDtTeachSubjectReexamList(dtTeachSubjectReexam);
        return getDataTable(list);
    }

    /**
     * 导出学员阶段培训复核列表
     */
    @RequiresPermissions("core:teachSubjectReexam:export")
    @Log(title = "导出学员阶段培训复核", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTeachSubjectReexam dtTeachSubjectReexam)
    {
        List<DtTeachSubjectReexam> list = dtTeachSubjectReexamService.selectDtTeachSubjectReexamList(dtTeachSubjectReexam);
        ExcelUtil<DtTeachSubjectReexam> util = new ExcelUtil<DtTeachSubjectReexam>(DtTeachSubjectReexam.class);
        return util.exportExcel(list, "学员阶段培训复核数据");
    }

    /**
     * 新增学员阶段培训复核
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存学员阶段培训复核
     */
    @RequiresPermissions("core:teachSubjectReexam:add")
    @Log(title = "新增学员阶段培训复核", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTeachSubjectReexam dtTeachSubjectReexam)
    {
        return toAjax(dtTeachSubjectReexamService.insertDtTeachSubjectReexam(dtTeachSubjectReexam));
    }

    /**
     * 修改学员阶段培训复核
     */
    @RequiresPermissions("core:teachSubjectReexam:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTeachSubjectReexam dtTeachSubjectReexam = dtTeachSubjectReexamService.selectDtTeachSubjectReexamById(id);
        mmap.put("dtTeachSubjectReexam", dtTeachSubjectReexam);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员阶段培训复核
     */
    @RequiresPermissions("core:teachSubjectReexam:edit")
    @Log(title = "修改学员阶段培训复核", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTeachSubjectReexam dtTeachSubjectReexam)
    {
        return toAjax(dtTeachSubjectReexamService.updateDtTeachSubjectReexam(dtTeachSubjectReexam));
    }

    /**
     * 删除学员阶段培训复核
     */
    @RequiresPermissions("core:teachSubjectReexam:remove")
    @Log(title = "删除学员阶段培训复核", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTeachSubjectReexamService.deleteDtTeachSubjectReexamByIds(ids));
    }
}
