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
import com.dtsp.monitor.data.system.pub.domain.DtCoachCertificate;
import com.dtsp.monitor.data.system.pub.service.IDtCoachCertificateService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 教练员执教卡Controller
 * 
 * @author sh
 * @date 2024-12-29
 */
@Controller
@RequestMapping("/core/coachCertificate")
public class DtCoachCertificateController extends BaseController
{
    private String prefix = "core/coachCertificate";

    @Autowired
    private IDtCoachCertificateService dtCoachCertificateService;

    @RequiresPermissions("core:coachCertificate:view")
    @GetMapping()
    public String coachCertificate()
    {
        return prefix + "/coachCertificate";
    }

    /**
     * 查询教练员执教卡列表
     */
    @RequiresPermissions("core:coachCertificate:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtCoachCertificate dtCoachCertificate)
    {
        startPage();
        List<DtCoachCertificate> list = dtCoachCertificateService.selectDtCoachCertificateList(dtCoachCertificate);
        return getDataTable(list);
    }

    @PostMapping("/query/{idcard}")
    @ResponseBody
    public TableDataInfo query(@PathVariable("idcard") String idcard)
    {
        DtCoachCertificate dtCoachCertificate = new DtCoachCertificate();
        dtCoachCertificate.setIdcard(idcard);
        startPage();
        List<DtCoachCertificate> list = dtCoachCertificateService.selectDtCoachCertificateList(dtCoachCertificate);
        return getDataTable(list);
    }

    /**
     * 导出教练员执教卡列表
     */
    @RequiresPermissions("core:coachCertificate:export")
    @Log(title = "导出教练员执教卡", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtCoachCertificate dtCoachCertificate)
    {
        List<DtCoachCertificate> list = dtCoachCertificateService.selectDtCoachCertificateList(dtCoachCertificate);
        ExcelUtil<DtCoachCertificate> util = new ExcelUtil<DtCoachCertificate>(DtCoachCertificate.class);
        return util.exportExcel(list, "教练员执教卡数据");
    }

    /**
     * 新增教练员执教卡
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存教练员执教卡
     */
    @RequiresPermissions("core:coachCertificate:add")
    @Log(title = "新增教练员执教卡", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtCoachCertificate dtCoachCertificate)
    {
        return toAjax(dtCoachCertificateService.insertDtCoachCertificate(dtCoachCertificate));
    }

    /**
     * 修改教练员执教卡
     */
    @RequiresPermissions("core:coachCertificate:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtCoachCertificate dtCoachCertificate = dtCoachCertificateService.selectDtCoachCertificateById(id);
        mmap.put("dtCoachCertificate", dtCoachCertificate);
        return prefix + "/edit";
    }

    /**
     * 修改保存教练员执教卡
     */
    @RequiresPermissions("core:coachCertificate:edit")
    @Log(title = "修改教练员执教卡", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtCoachCertificate dtCoachCertificate)
    {
        return toAjax(dtCoachCertificateService.updateDtCoachCertificate(dtCoachCertificate));
    }

    /**
     * 删除教练员执教卡
     */
    @RequiresPermissions("core:coachCertificate:remove")
    @Log(title = "删除教练员执教卡", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtCoachCertificateService.deleteDtCoachCertificateByIds(ids));
    }
}
