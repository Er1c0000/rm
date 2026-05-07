package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.domain.DtBasedataCheck;
import com.dtsp.monitor.data.system.pub.domain.DtBlacklist;
import com.dtsp.monitor.data.system.pub.service.IDtBasedataCheckService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 驾校基础信息审核Controller
 * 
 * @author sh
 * @date 2024-07-09
 */
@Controller
@RequestMapping("/core/basedataCheck")
public class DtBasedataCheckController extends BaseController
{
    private String prefix = "core/basedataCheck";

    @Autowired
    private IDtBasedataCheckService dtBasedataCheckService;

    @RequiresPermissions("core:basedataCheck:view")
    @GetMapping()
    public String basedataCheck()
    {
        return prefix + "/basedataCheck";
    }

    /**
     * 查询驾校基础信息审核列表
     */
    @RequiresPermissions("core:basedataCheck:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtBasedataCheck dtBasedataCheck)
    {
        startPage();
        List<DtBasedataCheck> list = dtBasedataCheckService.selectDtBasedataCheckList(dtBasedataCheck);
        return getDataTable(list);
    }

    /**
     * 导出驾校基础信息审核列表
     */
    @RequiresPermissions("core:basedataCheck:export")
    @Log(title = "导出驾校基础信息审核", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtBasedataCheck dtBasedataCheck)
    {
        List<DtBasedataCheck> list = dtBasedataCheckService.selectDtBasedataCheckList(dtBasedataCheck);
        ExcelUtil<DtBasedataCheck> util = new ExcelUtil<DtBasedataCheck>(DtBasedataCheck.class);
        return util.exportExcel(list, "驾校基础信息审核数据");
    }

    /**
     * 新增驾校基础信息审核
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存驾校基础信息审核
     */
    @RequiresPermissions("core:basedataCheck:add")
    @Log(title = "新增驾校基础信息审核", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtBasedataCheck dtBasedataCheck)
    {
        return toAjax(dtBasedataCheckService.insertDtBasedataCheck(dtBasedataCheck));
    }

    /**
     * 修改驾校基础信息审核
     */
    @RequiresPermissions("core:basedataCheck:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtBasedataCheck dtBasedataCheck = dtBasedataCheckService.selectDtBasedataCheckById(id);
        mmap.put("dtBasedataCheck", dtBasedataCheck);
        return prefix + "/edit";
    }

    /**
     * 修改保存驾校基础信息审核
     */
    @RequiresPermissions("core:basedataCheck:edit")
    @Log(title = "修改驾校基础信息审核", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtBasedataCheck dtBasedataCheck)
    {
        return toAjax(dtBasedataCheckService.updateDtBasedataCheck(dtBasedataCheck));
    }

    /**
     * 删除驾校基础信息审核
     */
    @RequiresPermissions("core:basedataCheck:remove")
    @Log(title = "删除基础信息审核", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtBasedataCheckService.deleteDtBasedataCheckByIds(ids));
    }

    @PostMapping("/changeRecord/{basecode}/{type}")
    @ResponseBody
    public TableDataInfo changeRecord(@PathVariable("basecode") String basecode,@PathVariable("type") Long type) {
        logger.info("查询操作记录,请求参数：{},{}", basecode, type);
        DtBasedataCheck check = new DtBasedataCheck();
        check.setObjnum(basecode);
        check.setCheckType(type);
        List<DtBasedataCheck> list = dtBasedataCheckService.selectDtBasedataCheckList(check);
        logger.info("查询操作记录,返回的记录列表：{}", JSONObject.toJSONString(list));
        return getDataTable(list);
    }
}
