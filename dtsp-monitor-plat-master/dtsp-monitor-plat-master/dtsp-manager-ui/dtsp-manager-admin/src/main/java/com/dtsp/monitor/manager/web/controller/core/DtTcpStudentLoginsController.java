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
import com.dtsp.monitor.data.system.pub.domain.DtTcpStudentLogins;
import com.dtsp.monitor.data.system.pub.service.IDtTcpStudentLoginsService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * tcp学员登录数据Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/tcpStudentLogins")
public class DtTcpStudentLoginsController extends BaseController
{
    private String prefix = "core/tcpStudentLogins";

    @Autowired
    private IDtTcpStudentLoginsService dtTcpStudentLoginsService;

    @RequiresPermissions("core:tcpStudentLogins:view")
    @GetMapping()
    public String tcpStudentLogins()
    {
        return prefix + "/tcpStudentLogins";
    }

    /**
     * 查询tcp学员登录数据列表
     */
    @RequiresPermissions("core:tcpStudentLogins:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTcpStudentLogins dtTcpStudentLogins)
    {
        startPage();
        List<DtTcpStudentLogins> list = dtTcpStudentLoginsService.selectDtTcpStudentLoginsList(dtTcpStudentLogins);
        return getDataTable(list);
    }

    /**
     * 导出tcp学员登录数据列表
     */
    @RequiresPermissions("core:tcpStudentLogins:export")
    @Log(title = "导出tcp学员登录数据", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTcpStudentLogins dtTcpStudentLogins)
    {
        List<DtTcpStudentLogins> list = dtTcpStudentLoginsService.selectDtTcpStudentLoginsList(dtTcpStudentLogins);
        ExcelUtil<DtTcpStudentLogins> util = new ExcelUtil<DtTcpStudentLogins>(DtTcpStudentLogins.class);
        return util.exportExcel(list, "tcp学员登录数据数据");
    }

    /**
     * 新增tcp学员登录数据
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存tcp学员登录数据
     */
    @RequiresPermissions("core:tcpStudentLogins:add")
    @Log(title = "新增tcp学员登录数据", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTcpStudentLogins dtTcpStudentLogins)
    {
        return toAjax(dtTcpStudentLoginsService.insertDtTcpStudentLogins(dtTcpStudentLogins));
    }

    /**
     * 修改tcp学员登录数据
     */
    @RequiresPermissions("core:tcpStudentLogins:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTcpStudentLogins dtTcpStudentLogins = dtTcpStudentLoginsService.selectDtTcpStudentLoginsById(id);
        mmap.put("dtTcpStudentLogins", dtTcpStudentLogins);
        return prefix + "/edit";
    }

    /**
     * 修改保存tcp学员登录数据
     */
    @RequiresPermissions("core:tcpStudentLogins:edit")
    @Log(title = "修改tcp学员登录数据", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTcpStudentLogins dtTcpStudentLogins)
    {
        return toAjax(dtTcpStudentLoginsService.updateDtTcpStudentLogins(dtTcpStudentLogins));
    }

    /**
     * 删除tcp学员登录数据
     */
    @RequiresPermissions("core:tcpStudentLogins:remove")
    @Log(title = "删除tcp学员登录数据", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTcpStudentLoginsService.deleteDtTcpStudentLoginsByIds(ids));
    }
}
