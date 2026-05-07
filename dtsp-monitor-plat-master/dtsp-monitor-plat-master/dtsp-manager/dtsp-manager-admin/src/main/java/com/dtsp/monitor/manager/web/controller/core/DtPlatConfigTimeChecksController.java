package com.dtsp.monitor.manager.web.controller.core;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtPlatConfigTimeChecks;
import com.dtsp.monitor.data.system.pub.service.IDtPlatConfigTimeChecksService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 平台配置信息Controller
 * 
 * @author sh
 * @date 2024-08-14
 */
@Controller
@RequestMapping("/core/checks")
public class DtPlatConfigTimeChecksController extends BaseController
{
    private String prefix = "core/checks";

    @Autowired
    private IDtPlatConfigTimeChecksService dtPlatConfigTimeChecksService;

    @RequiresPermissions("core:checks:view")
    @GetMapping()
    public String checks()
    {
        return prefix + "/checks";
    }

    /**
     * 查询学员列表
     */
    @RequiresPermissions("core:checks:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtPlatConfigTimeChecks query) {
        logger.info("学时审查规则,请求参数：{}", JSONObject.toJSONString(query));
        startPage();
        List<DtPlatConfigTimeChecks> list = dtPlatConfigTimeChecksService.selectDtPlatConfigTimeChecksList(query);
        return getDataTable(list);
    }
    /**
     * 导出平台配置信息列表
     */
    @RequiresPermissions("pub:checks:export")
    @Log(title = "导出平台配置信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtPlatConfigTimeChecks dtPlatConfigTimeChecks)
    {
        List<DtPlatConfigTimeChecks> list = dtPlatConfigTimeChecksService.selectDtPlatConfigTimeChecksList(dtPlatConfigTimeChecks);
        ExcelUtil<DtPlatConfigTimeChecks> util = new ExcelUtil<DtPlatConfigTimeChecks>(DtPlatConfigTimeChecks.class);
        return util.exportExcel(list, "平台配置信息数据");
    }
    /**
     * 新增保存平台配置信息
     */
    @RequiresPermissions("pub:checks:add")
    @Log(title = "新增平台配置信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtPlatConfigTimeChecks dtPlatConfigTimeChecks)
    {
        return toAjax(dtPlatConfigTimeChecksService.insertDtPlatConfigTimeChecks(dtPlatConfigTimeChecks));
    }

    /**
     * 修改平台配置信息
     */
    @RequiresPermissions("pub:checks:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtPlatConfigTimeChecks dtPlatConfigTimeChecks = dtPlatConfigTimeChecksService.selectDtPlatConfigTimeChecksById(id);
        mmap.put("dtPlatConfigTimeChecks", dtPlatConfigTimeChecks);
        return prefix + "/edit";
    }

    /**
     * 修改保存平台配置信息
     */
    @RequiresPermissions("pub:checks:edit")
    @Log(title = "修改平台配置信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtPlatConfigTimeChecks dtPlatConfigTimeChecks)
    {
        return toAjax(dtPlatConfigTimeChecksService.updateDtPlatConfigTimeChecks(dtPlatConfigTimeChecks));
    }

    @RequiresPermissions("core:checks:edit")
    @Log(title = "变更平台配置信息状态", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/changeStatus")
    @ResponseBody
    public AjaxResult changeStatus(DtPlatConfigTimeChecks dtPlatConfigTimeChecks)
    {
        dtPlatConfigTimeChecks.setUpdateBy(ShiroUtils.getSysUser().getUserName());
        dtPlatConfigTimeChecks.setUpdateTime(LocalDateTime.now());
        return toAjax(dtPlatConfigTimeChecksService.changeStatus(dtPlatConfigTimeChecks));
    }
}
