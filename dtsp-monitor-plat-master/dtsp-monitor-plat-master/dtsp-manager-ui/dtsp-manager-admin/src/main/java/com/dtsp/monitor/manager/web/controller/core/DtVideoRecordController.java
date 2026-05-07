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
import com.dtsp.monitor.data.system.pub.domain.DtVideoRecord;
import com.dtsp.monitor.data.system.pub.service.IDtVideoRecordService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 培训过程视频资料Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/videoRecord")
public class DtVideoRecordController extends BaseController
{
    private String prefix = "core/videoRecord";

    @Autowired
    private IDtVideoRecordService dtVideoRecordService;

    @RequiresPermissions("core:videoRecord:view")
    @GetMapping()
    public String videoRecord()
    {
        return prefix + "/videoRecord";
    }

    /**
     * 查询培训过程视频资料列表
     */
    @RequiresPermissions("core:videoRecord:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtVideoRecord dtVideoRecord)
    {
        startPage();
        List<DtVideoRecord> list = dtVideoRecordService.selectDtVideoRecordList(dtVideoRecord);
        return getDataTable(list);
    }

    /**
     * 导出培训过程视频资料列表
     */
    @RequiresPermissions("core:videoRecord:export")
    @Log(title = "导出培训过程视频资料", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtVideoRecord dtVideoRecord)
    {
        List<DtVideoRecord> list = dtVideoRecordService.selectDtVideoRecordList(dtVideoRecord);
        ExcelUtil<DtVideoRecord> util = new ExcelUtil<DtVideoRecord>(DtVideoRecord.class);
        return util.exportExcel(list, "培训过程视频资料数据");
    }

    /**
     * 新增培训过程视频资料
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存培训过程视频资料
     */
    @RequiresPermissions("core:videoRecord:add")
    @Log(title = "新增培训过程视频资料", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtVideoRecord dtVideoRecord)
    {
        return toAjax(dtVideoRecordService.insertDtVideoRecord(dtVideoRecord));
    }

    /**
     * 修改培训过程视频资料
     */
    @RequiresPermissions("core:videoRecord:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtVideoRecord dtVideoRecord = dtVideoRecordService.selectDtVideoRecordById(id);
        mmap.put("dtVideoRecord", dtVideoRecord);
        return prefix + "/edit";
    }

    /**
     * 修改保存培训过程视频资料
     */
    @RequiresPermissions("core:videoRecord:edit")
    @Log(title = "修改培训过程视频资料", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtVideoRecord dtVideoRecord)
    {
        return toAjax(dtVideoRecordService.updateDtVideoRecord(dtVideoRecord));
    }

    /**
     * 删除培训过程视频资料
     */
    @RequiresPermissions("core:videoRecord:remove")
    @Log(title = "删除培训过程视频资料", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtVideoRecordService.deleteDtVideoRecordByIds(ids));
    }
}
