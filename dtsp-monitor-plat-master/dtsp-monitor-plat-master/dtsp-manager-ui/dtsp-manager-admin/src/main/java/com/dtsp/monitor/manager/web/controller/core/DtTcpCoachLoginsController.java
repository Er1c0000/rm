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
import com.dtsp.monitor.data.system.pub.domain.DtTcpCoachLogins;
import com.dtsp.monitor.data.system.pub.service.IDtTcpCoachLoginsService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * tcp教练登录数据Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/tcpCoachLogins")
public class DtTcpCoachLoginsController extends BaseController
{
    private String prefix = "core/tcpCoachLogins";

    @Autowired
    private IDtTcpCoachLoginsService dtTcpCoachLoginsService;

    @RequiresPermissions("core:tcpCoachLogins:view")
    @GetMapping()
    public String tcpCoachLogins()
    {
        return prefix + "/tcpCoachLogins";
    }

    /**
     * 查询tcp教练登录数据列表
     */
    @RequiresPermissions("core:tcpCoachLogins:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTcpCoachLogins dtTcpCoachLogins)
    {
        startPage();
        List<DtTcpCoachLogins> list = dtTcpCoachLoginsService.selectDtTcpCoachLoginsList(dtTcpCoachLogins);
        return getDataTable(list);
    }

    /**
     * 导出tcp教练登录数据列表
     */
    @RequiresPermissions("core:tcpCoachLogins:export")
    @Log(title = "导出tcp教练登录数据", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTcpCoachLogins dtTcpCoachLogins)
    {
        List<DtTcpCoachLogins> list = dtTcpCoachLoginsService.selectDtTcpCoachLoginsList(dtTcpCoachLogins);
        ExcelUtil<DtTcpCoachLogins> util = new ExcelUtil<DtTcpCoachLogins>(DtTcpCoachLogins.class);
        return util.exportExcel(list, "tcp教练登录数据数据");
    }

    /**
     * 新增tcp教练登录数据
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存tcp教练登录数据
     */
    @RequiresPermissions("core:tcpCoachLogins:add")
    @Log(title = "新增tcp教练登录数据", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTcpCoachLogins dtTcpCoachLogins)
    {
        return toAjax(dtTcpCoachLoginsService.insertDtTcpCoachLogins(dtTcpCoachLogins));
    }

    /**
     * 修改tcp教练登录数据
     */
    @RequiresPermissions("core:tcpCoachLogins:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTcpCoachLogins dtTcpCoachLogins = dtTcpCoachLoginsService.selectDtTcpCoachLoginsById(id);
        mmap.put("dtTcpCoachLogins", dtTcpCoachLogins);
        return prefix + "/edit";
    }

    /**
     * 修改保存tcp教练登录数据
     */
    @RequiresPermissions("core:tcpCoachLogins:edit")
    @Log(title = "修改tcp教练登录数据", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTcpCoachLogins dtTcpCoachLogins)
    {
        return toAjax(dtTcpCoachLoginsService.updateDtTcpCoachLogins(dtTcpCoachLogins));
    }

    /**
     * 删除tcp教练登录数据
     */
    @RequiresPermissions("core:tcpCoachLogins:remove")
    @Log(title = "删除tcp教练登录数据", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTcpCoachLoginsService.deleteDtTcpCoachLoginsByIds(ids));
    }
}
