package com.dtsp.monitor.manager.web.controller.core;

import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlatLogins;
import com.dtsp.monitor.data.system.pub.service.IDtTcpPlatLoginsService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 平台登录记录Controller
 * 
 * @author sh
 * @date 2024-07-23
 */
@Controller
@RequestMapping("/pub/logins")
public class DtTcpPlatLoginsController extends BaseController
{
    private String prefix = "pub/logins";

    @Autowired
    private IDtTcpPlatLoginsService dtTcpPlatLoginsService;

    @RequiresPermissions("pub:logins:view")
    @GetMapping()
    public String logins()
    {
        return prefix + "/logins";
    }


    /**
     * 导出平台登录记录列表
     */
    @RequiresPermissions("pub:logins:export")
    @Log(title = "导出平台登录记录", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTcpPlatLogins dtTcpPlatLogins)
    {
        List<DtTcpPlatLogins> list = dtTcpPlatLoginsService.selectDtTcpPlatLoginsList(dtTcpPlatLogins);
        ExcelUtil<DtTcpPlatLogins> util = new ExcelUtil<DtTcpPlatLogins>(DtTcpPlatLogins.class);
        return util.exportExcel(list, "平台登录记录数据");
    }


    /**
     * 新增保存平台登录记录
     */
    @RequiresPermissions("pub:logins:add")
    @Log(title = "新增平台登录记录", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTcpPlatLogins dtTcpPlatLogins)
    {
        return toAjax(dtTcpPlatLoginsService.insertDtTcpPlatLogins(dtTcpPlatLogins));
    }

    /**
     * 修改平台登录记录
     */
    @RequiresPermissions("pub:logins:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTcpPlatLogins dtTcpPlatLogins = dtTcpPlatLoginsService.selectDtTcpPlatLoginsById(id);
        mmap.put("dtTcpPlatLogins", dtTcpPlatLogins);
        return prefix + "/edit";
    }

    /**
     * 修改保存平台登录记录
     */
    @RequiresPermissions("pub:logins:edit")
    @Log(title = "修改平台登录记录", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTcpPlatLogins dtTcpPlatLogins)
    {
        return toAjax(dtTcpPlatLoginsService.updateDtTcpPlatLogins(dtTcpPlatLogins));
    }

}
