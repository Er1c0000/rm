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
import com.dtsp.monitor.data.system.pub.domain.DtTrainimgInfo;
import com.dtsp.monitor.data.system.pub.service.IDtTrainimgInfoService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 培训过程图片资料Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/trainimgInfo")
public class DtTrainimgInfoController extends BaseController
{
    private String prefix = "core/trainimgInfo";

    @Autowired
    private IDtTrainimgInfoService dtTrainimgInfoService;

    @RequiresPermissions("core:trainimgInfo:view")
    @GetMapping()
    public String trainimgInfo()
    {
        return prefix + "/trainimgInfo";
    }

    /**
     * 查询培训过程图片资料列表
     */
    @RequiresPermissions("core:trainimgInfo:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTrainimgInfo dtTrainimgInfo)
    {
        startPage();
        List<DtTrainimgInfo> list = dtTrainimgInfoService.selectDtTrainimgInfoList(dtTrainimgInfo);
        return getDataTable(list);
    }

    /**
     * 导出培训过程图片资料列表
     */
    @RequiresPermissions("core:trainimgInfo:export")
    @Log(title = "导出培训过程图片资料", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTrainimgInfo dtTrainimgInfo)
    {
        List<DtTrainimgInfo> list = dtTrainimgInfoService.selectDtTrainimgInfoList(dtTrainimgInfo);
        ExcelUtil<DtTrainimgInfo> util = new ExcelUtil<DtTrainimgInfo>(DtTrainimgInfo.class);
        return util.exportExcel(list, "培训过程图片资料数据");
    }

    /**
     * 新增培训过程图片资料
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存培训过程图片资料
     */
    @RequiresPermissions("core:trainimgInfo:add")
    @Log(title = "新增培训过程图片资料", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTrainimgInfo dtTrainimgInfo)
    {
        return toAjax(dtTrainimgInfoService.insertDtTrainimgInfo(dtTrainimgInfo));
    }

    /**
     * 修改培训过程图片资料
     */
    @RequiresPermissions("core:trainimgInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTrainimgInfo dtTrainimgInfo = dtTrainimgInfoService.selectDtTrainimgInfoById(id);
        mmap.put("dtTrainimgInfo", dtTrainimgInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存培训过程图片资料
     */
    @RequiresPermissions("core:trainimgInfo:edit")
    @Log(title = "修改培训过程图片资料", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTrainimgInfo dtTrainimgInfo)
    {
        return toAjax(dtTrainimgInfoService.updateDtTrainimgInfo(dtTrainimgInfo));
    }

    /**
     * 删除培训过程图片资料
     */
    @RequiresPermissions("core:trainimgInfo:remove")
    @Log(title = "删除培训过程图片资料", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTrainimgInfoService.deleteDtTrainimgInfoByIds(ids));
    }
}
