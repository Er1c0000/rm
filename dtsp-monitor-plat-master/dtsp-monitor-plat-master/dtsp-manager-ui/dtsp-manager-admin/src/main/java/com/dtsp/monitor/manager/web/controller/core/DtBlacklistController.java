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
import com.dtsp.monitor.data.system.pub.domain.DtBlacklist;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.service.IDtBlacklistService;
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
 * 黑名单列Controller
 * 
 * @author sh
 * @date 2024-07-09
 */
@Controller
@RequestMapping("/core/blacklist")
public class DtBlacklistController extends BaseController
{
    private String prefix = "core/blacklist";

    @Autowired
    private IDtBlacklistService dtBlacklistService;

    @RequiresPermissions("core:blacklist:view")
    @GetMapping()
    public String blacklist()
    {
        return prefix + "/blacklist";
    }

    /**
     * 查询黑名单列列表
     */
    @RequiresPermissions("core:blacklist:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtBlacklist dtBlacklist)
    {
        startPage();
        List<DtBlacklist> list = dtBlacklistService.selectDtBlacklistList(dtBlacklist);
        return getDataTable(list);
    }

    /**
     * 导出黑名单列列表
     */
    @RequiresPermissions("core:blacklist:export")
    @Log(title = "导出黑名单", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtBlacklist dtBlacklist)
    {
        List<DtBlacklist> list = dtBlacklistService.selectDtBlacklistList(dtBlacklist);
        ExcelUtil<DtBlacklist> util = new ExcelUtil<DtBlacklist>(DtBlacklist.class);
        return util.exportExcel(list, "黑名单列数据");
    }

    /**
     * 新增黑名单列
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存黑名单列
     */
    @RequiresPermissions("core:blacklist:add")
    @Log(title = "新增黑名单", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtBlacklist dtBlacklist)
    {
        return toAjax(dtBlacklistService.insertDtBlacklist(dtBlacklist));
    }

    /**
     * 修改黑名单列
     */
    @RequiresPermissions("core:blacklist:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtBlacklist dtBlacklist = dtBlacklistService.selectDtBlacklistById(id);
        mmap.put("dtBlacklist", dtBlacklist);
        return prefix + "/edit";
    }

    /**
     * 修改保存黑名单列
     */
    @RequiresPermissions("core:blacklist:edit")
    @Log(title = "修改黑名单", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtBlacklist dtBlacklist)
    {
        return toAjax(dtBlacklistService.updateDtBlacklist(dtBlacklist));
    }

    /**
     * 删除黑名单列
     */
    @RequiresPermissions("core:blacklist:remove")
    @Log(title = "删除黑名单", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtBlacklistService.deleteDtBlacklistByIds(ids));
    }

    @PostMapping("/changeRecord/{basecode}/{type}")
    @ResponseBody
    public TableDataInfo changeRecord(@PathVariable("basecode") String basecode,@PathVariable("type") String type) {
        logger.info("查询黑名单记录,请求参数：{},{}", basecode, type);
        DtBlacklist black = new DtBlacklist();
        black.setBasecode(basecode);
        black.setBlacktype(type);
        List<DtBlacklist> list = dtBlacklistService.selectDtBlacklistList(black);
        logger.info("查询黑名单记录,返回的记录列表：{}", JSONObject.toJSONString(list));
        return getDataTable(list);
    }
}
