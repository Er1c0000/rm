package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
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
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChg;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 培训机构信息变更Controller
 * 
 * @author sh
 * @date 2024-07-18
 */
@Controller
@RequestMapping("/core/schoolChg")
public class DtSchoolChgController extends BaseController
{
    private String prefix = "core/schoolChg";

    @Autowired
    private IDtSchoolChgService dtSchoolChgService;
    @Autowired
    private IDtSchoolService dtSchoolService;

    @RequiresPermissions("core:schoolChg:view")
    @GetMapping()
    public String schoolChg()
    {
        return prefix + "/schoolChg";
    }

    /**
     * 查询培训机构信息变更列表
     */
    @RequiresPermissions("core:schoolChg:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtSchoolChg dtSchoolChg)
    {
        startPage();
        List<DtSchoolChg> list = dtSchoolChgService.selectDtSchoolChgList(dtSchoolChg);
        return getDataTable(list);
    }

    /**
     * 变更记录
     */
    @PostMapping("/changeRecord/{id}")
    @ResponseBody
    public TableDataInfo changeRecord(@PathVariable("id") Integer id) {
        logger.info("查询培训机构变更记录,请求参数：{}", id);
        DtSchool dtSchool = dtSchoolService.selectDtSchoolById(Long.valueOf(id));
        DtSchoolChg dtSchoolChg = new DtSchoolChg();
        dtSchoolChg.setInscode(dtSchool.getInscode());
        List<DtSchoolChg> list = dtSchoolChgService.selectDtSchoolChgList(dtSchoolChg);
        logger.info("查询培训机构变更记录,返回的记录列表：{}", JSONObject.toJSONString(list));
        return getDataTable(list);
    }

    /**
     * 导出培训机构信息变更列表
     */
    @RequiresPermissions("core:schoolChg:export")
    @Log(title = "导出培训机构信息变更", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtSchoolChg dtSchoolChg)
    {
        List<DtSchoolChg> list = dtSchoolChgService.selectDtSchoolChgList(dtSchoolChg);
        ExcelUtil<DtSchoolChg> util = new ExcelUtil<DtSchoolChg>(DtSchoolChg.class);
        return util.exportExcel(list, "培训机构信息变更数据");
    }

    /**
     * 新增培训机构信息变更
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存培训机构信息变更
     */
    @RequiresPermissions("core:schoolChg:add")
    @Log(title = "新增培训机构信息变更", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtSchoolChg dtSchoolChg)
    {
        return toAjax(dtSchoolChgService.insertDtSchoolChg(dtSchoolChg));
    }

    /**
     * 修改培训机构信息变更
     */
    @RequiresPermissions("core:schoolChg:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtSchoolChg dtSchoolChg = dtSchoolChgService.selectDtSchoolChgById(id);
        mmap.put("dtSchoolChg", dtSchoolChg);
        return prefix + "/edit";
    }

    /**
     * 修改保存培训机构信息变更
     */
    @RequiresPermissions("core:schoolChg:edit")
    @Log(title = "修改培训机构信息变更", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtSchoolChg dtSchoolChg)
    {
        return toAjax(dtSchoolChgService.updateDtSchoolChg(dtSchoolChg));
    }

    /**
     * 删除培训机构信息变更
     */
    @RequiresPermissions("core:schoolChg:remove")
    @Log(title = "删除培训机构信息变更", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtSchoolChgService.deleteDtSchoolChgByIds(ids));
    }
}
