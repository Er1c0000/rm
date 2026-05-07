package com.dtsp.monitor.manager.web.controller.core;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.data.system.pub.domain.DtCoachEducation;
import com.dtsp.monitor.data.system.pub.service.IDtCoachEducationService;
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
import com.dtsp.monitor.data.system.pub.domain.DtCoachEdudtl;
import com.dtsp.monitor.data.system.pub.service.IDtCoachEdudtlService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 教练员年度再教育明细Controller
 * 
 * @author sh
 * @date 2024-12-29
 */
@Controller
@RequestMapping("/core/coachEdudtl")
public class DtCoachEdudtlController extends BaseController
{
    private String prefix = "core/coachEdudtl";

    @Autowired
    private IDtCoachEdudtlService dtCoachEdudtlService;
    @Autowired
    private IDtCoachEducationService dtCoachEducationService;

    @RequiresPermissions("core:coachEdudtl:view")
    @GetMapping()
    public String coachEdudtl()
    {
        return prefix + "/coachEdudtl";
    }

    /**
     * 查询教练员年度再教育明细列表
     */
    @RequiresPermissions("core:coachEdudtl:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtCoachEdudtl dtCoachEdudtl)
    {
        startPage();
        List<DtCoachEdudtl> list = dtCoachEdudtlService.selectDtCoachEdudtlList(dtCoachEdudtl);
        return getDataTable(list);
    }

    @PostMapping("/query/{idcard}")
    @ResponseBody
    public TableDataInfo query(@PathVariable("idcard") String idcard)
    {
        DtCoachEducation dtCoachEducation = new DtCoachEducation();
        dtCoachEducation.setIdcard(idcard);
        List<DtCoachEducation> edulist = dtCoachEducationService.selectDtCoachEducationList(dtCoachEducation);
        List<Long> eduids = edulist.stream().map(DtCoachEducation::getEduid)
                .collect(Collectors.toList());
        List<DtCoachEdudtl> list;
        if(eduids.isEmpty()){
            list = new ArrayList<>();
        }else{
            DtCoachEdudtl dtCoachEdudtl = new DtCoachEdudtl();
            dtCoachEdudtl.setEduids(eduids);
            startPage();
            list = dtCoachEdudtlService.selectDtCoachEdudtlList(dtCoachEdudtl);
        }
        return getDataTable(list);
    }

    /**
     * 导出教练员年度再教育明细列表
     */
    @RequiresPermissions("core:coachEdudtl:export")
    @Log(title = "新增教练员年度再教育明细", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtCoachEdudtl dtCoachEdudtl)
    {
        List<DtCoachEdudtl> list = dtCoachEdudtlService.selectDtCoachEdudtlList(dtCoachEdudtl);
        ExcelUtil<DtCoachEdudtl> util = new ExcelUtil<DtCoachEdudtl>(DtCoachEdudtl.class);
        return util.exportExcel(list, "教练员年度再教育明细数据");
    }

    /**
     * 新增教练员年度再教育明细
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存教练员年度再教育明细
     */
    @RequiresPermissions("core:coachEdudtl:add")
    @Log(title = "新增教练员年度再教育明细", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtCoachEdudtl dtCoachEdudtl)
    {
        return toAjax(dtCoachEdudtlService.insertDtCoachEdudtl(dtCoachEdudtl));
    }

    /**
     * 修改教练员年度再教育明细
     */
    @RequiresPermissions("core:coachEdudtl:edit")
    @GetMapping("/edit/{eduid}")
    public String edit(@PathVariable("eduid") Long eduid, ModelMap mmap)
    {
        DtCoachEdudtl dtCoachEdudtl = dtCoachEdudtlService.selectDtCoachEdudtlByEduid(eduid);
        mmap.put("dtCoachEdudtl", dtCoachEdudtl);
        return prefix + "/edit";
    }

    /**
     * 修改保存教练员年度再教育明细
     */
    @RequiresPermissions("core:coachEdudtl:edit")
    @Log(title = "修改教练员年度再教育明细", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtCoachEdudtl dtCoachEdudtl)
    {
        return toAjax(dtCoachEdudtlService.updateDtCoachEdudtl(dtCoachEdudtl));
    }

    /**
     * 删除教练员年度再教育明细
     */
    @RequiresPermissions("core:coachEdudtl:remove")
    @Log(title = "删除教练员年度再教育明细", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtCoachEdudtlService.deleteDtCoachEdudtlByEduids(ids));
    }
}
