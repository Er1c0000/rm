package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChg;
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
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 驾校相关基础数据变更Controller
 * 
 * @author sh
 * @date 2024-07-29
 */
@Controller
@RequestMapping("/core/schoolChgbasedata")
public class DtSchoolChgbasedataController extends BaseController
{
    private String prefix = "core/schoolChgbasedata";

    @Autowired
    private IDtSchoolChgbasedataService dtSchoolChgbasedataService;

    @RequiresPermissions("core:schoolChgbasedata:view")
    @GetMapping()
    public String schoolChgbasedata()
    {
        return prefix + "/schoolChgbasedata";
    }

    /**
     * 查询驾校相关基础数据变更列表
     */
    @RequiresPermissions("core:schoolChgbasedata:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtSchoolChgbasedata dtSchoolChgbasedata)
    {
        startPage();
        List<DtSchoolChgbasedata> list = dtSchoolChgbasedataService.selectDtSchoolChgbasedataList(dtSchoolChgbasedata);
        return getDataTable(list);
    }

    /**
     * 导出驾校相关基础数据变更列表
     */
    @RequiresPermissions("core:schoolChgbasedata:export")
    @Log(title = "导出驾校相关基础数据变更", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtSchoolChgbasedata dtSchoolChgbasedata)
    {
        List<DtSchoolChgbasedata> list = dtSchoolChgbasedataService.selectDtSchoolChgbasedataList(dtSchoolChgbasedata);
        ExcelUtil<DtSchoolChgbasedata> util = new ExcelUtil<DtSchoolChgbasedata>(DtSchoolChgbasedata.class);
        return util.exportExcel(list, "驾校相关基础数据变更数据");
    }

    /**
     * 新增驾校相关基础数据变更
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存驾校相关基础数据变更
     */
    @RequiresPermissions("core:schoolChgbasedata:add")
    @Log(title = "新增驾校相关基础数据变更", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtSchoolChgbasedata dtSchoolChgbasedata)
    {
        return toAjax(dtSchoolChgbasedataService.insertDtSchoolChgbasedata(dtSchoolChgbasedata));
    }

    /**
     * 修改驾校相关基础数据变更
     */
    @RequiresPermissions("core:schoolChgbasedata:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtSchoolChgbasedata dtSchoolChgbasedata = dtSchoolChgbasedataService.selectDtSchoolChgbasedataById(id);
        mmap.put("dtSchoolChgbasedata", dtSchoolChgbasedata);
        return prefix + "/edit";
    }

    /**
     * 修改保存驾校相关基础数据变更
     */
    @RequiresPermissions("core:schoolChgbasedata:edit")
    @Log(title = "修改驾校相关基础数据变更", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtSchoolChgbasedata dtSchoolChgbasedata)
    {
        return toAjax(dtSchoolChgbasedataService.updateDtSchoolChgbasedata(dtSchoolChgbasedata));
    }

    /**
     * 删除驾校相关基础数据变更
     */
    @RequiresPermissions("core:schoolChgbasedata:remove")
    @Log(title = "删除驾校相关基础数据变更", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtSchoolChgbasedataService.deleteDtSchoolChgbasedataByIds(ids));
    }

    /**
     * 变更记录
     */
    @PostMapping("/changeRecord/{basecode}/{type}")
    @ResponseBody
    public TableDataInfo changeRecord(@PathVariable("basecode") String basecode,@PathVariable("type") String type) {
        logger.info("查询培训机构变更记录,请求参数：{},{}", basecode, type);
        DtSchoolChgbasedata data = new DtSchoolChgbasedata();
        data.setBasecode(basecode);
        data.setChgtype(type);
        startPage();
        List<DtSchoolChgbasedata> list = dtSchoolChgbasedataService.selectDtSchoolChgbasedataList(data);
        logger.info("查询培训机构变更记录,返回的记录列表：{}", JSONObject.toJSONString(list));
        return getDataTable(list);
    }
}
