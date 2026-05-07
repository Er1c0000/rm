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
import com.dtsp.monitor.data.system.pub.domain.DtCoachEducation;
import com.dtsp.monitor.data.system.pub.service.IDtCoachEducationService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 教练员年度再教育汇总Controller
 * 
 * @author sh
 * @date 2024-12-29
 */
@Controller
@RequestMapping("/core/coachEducation")
public class DtCoachEducationController extends BaseController
{
    private String prefix = "core/coachEducation";

    @Autowired
    private IDtCoachEducationService dtCoachEducationService;

    @RequiresPermissions("core:coachEducation:view")
    @GetMapping()
    public String coachEducation()
    {
        return prefix + "/coachEducation";
    }

    /**
     * 查询教练员年度再教育汇总列表
     */
    @RequiresPermissions("core:coachEducation:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtCoachEducation dtCoachEducation)
    {
        startPage();
        List<DtCoachEducation> list = dtCoachEducationService.selectDtCoachEducationList(dtCoachEducation);
        return getDataTable(list);
    }

    @PostMapping("/query/{idcard}")
    @ResponseBody
    public TableDataInfo query(@PathVariable("idcard") String idcard)
    {
        DtCoachEducation dtCoachEducation = new DtCoachEducation();
        dtCoachEducation.setIdcard(idcard);
        startPage();
        List<DtCoachEducation> list = dtCoachEducationService.selectDtCoachEducationList(dtCoachEducation);
        return getDataTable(list);
    }

    /**
     * 导出教练员年度再教育汇总列表
     */
    @RequiresPermissions("core:coachEducation:export")
    @Log(title = "导出教练员年度再教育汇总", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtCoachEducation dtCoachEducation)
    {
        List<DtCoachEducation> list = dtCoachEducationService.selectDtCoachEducationList(dtCoachEducation);
        ExcelUtil<DtCoachEducation> util = new ExcelUtil<DtCoachEducation>(DtCoachEducation.class);
        return util.exportExcel(list, "教练员年度再教育汇总数据");
    }

    /**
     * 新增教练员年度再教育汇总
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存教练员年度再教育汇总
     */
    @RequiresPermissions("core:coachEducation:add")
    @Log(title = "新增教练员年度再教育汇总", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtCoachEducation dtCoachEducation)
    {
        return toAjax(dtCoachEducationService.insertDtCoachEducation(dtCoachEducation));
    }

    /**
     * 修改教练员年度再教育汇总
     */
    @RequiresPermissions("core:coachEducation:edit")
    @GetMapping("/edit/{eduid}")
    public String edit(@PathVariable("eduid") Long eduid, ModelMap mmap)
    {
        DtCoachEducation dtCoachEducation = dtCoachEducationService.selectDtCoachEducationByEduid(eduid);
        mmap.put("dtCoachEducation", dtCoachEducation);
        return prefix + "/edit";
    }

    /**
     * 修改保存教练员年度再教育汇总
     */
    @RequiresPermissions("core:coachEducation:edit")
    @Log(title = "修改教练员年度再教育汇总", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtCoachEducation dtCoachEducation)
    {
        return toAjax(dtCoachEducationService.updateDtCoachEducation(dtCoachEducation));
    }

    /**
     * 删除教练员年度再教育汇总
     */
    @RequiresPermissions("core:coachEducation:remove")
    @Log(title = "删除教练员年度再教育汇总", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtCoachEducationService.deleteDtCoachEducationByEduids(ids));
    }

    @GetMapping("/edudtl/{eduid}")
    public String edudtl(@PathVariable("eduid") String eduid,ModelMap mmap)
    {
        mmap.put("eduid", eduid);
        return "core/coachEdudtl/coachEdudtl";
    }
}
