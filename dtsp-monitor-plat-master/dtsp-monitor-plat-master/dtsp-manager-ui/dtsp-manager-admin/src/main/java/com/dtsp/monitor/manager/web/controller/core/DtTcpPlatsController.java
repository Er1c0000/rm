package com.dtsp.monitor.manager.web.controller.core;

import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlats;
import com.dtsp.monitor.data.system.pub.service.IDtTcpPlatsService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 平台信息Controller
 * 
 * @author sh
 * @date 2024-07-23
 */
@Controller
@RequestMapping("/pub/plats")
public class DtTcpPlatsController extends BaseController
{
    private String prefix = "pub/plats";

    @Autowired
    private IDtTcpPlatsService dtTcpPlatsService;

    @RequiresPermissions("pub:plats:view")
    @GetMapping()
    public String plats()
    {
        return prefix + "/plats";
    }


    /**
     * 导出平台信息列表
     */
    @RequiresPermissions("pub:plats:export")
    @Log(title = "导出平台信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTcpPlats dtTcpPlats)
    {
        List<DtTcpPlats> list = dtTcpPlatsService.selectDtTcpPlatsList(dtTcpPlats);
        ExcelUtil<DtTcpPlats> util = new ExcelUtil<DtTcpPlats>(DtTcpPlats.class);
        return util.exportExcel(list, "平台信息数据");
    }


    /**
     * 新增保存平台信息
     */
    @RequiresPermissions("pub:plats:add")
    @Log(title = "新增平台信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTcpPlats dtTcpPlats)
    {
        return toAjax(dtTcpPlatsService.insertDtTcpPlats(dtTcpPlats));
    }

    /**
     * 修改平台信息
     */
    @RequiresPermissions("pub:plats:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTcpPlats dtTcpPlats = dtTcpPlatsService.selectDtTcpPlatsById(id);
        mmap.put("dtTcpPlats", dtTcpPlats);
        return prefix + "/edit";
    }

    /**
     * 修改保存平台信息
     */
    @RequiresPermissions("pub:plats:edit")
    @Log(title = "修改平台信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTcpPlats dtTcpPlats)
    {
        return toAjax(dtTcpPlatsService.updateDtTcpPlats(dtTcpPlats));
    }

}
