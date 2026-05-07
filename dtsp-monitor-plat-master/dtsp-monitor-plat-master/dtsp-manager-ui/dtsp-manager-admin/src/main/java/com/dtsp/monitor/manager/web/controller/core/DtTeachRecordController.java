package com.dtsp.monitor.manager.web.controller.core;

import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordResponse;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecord;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtTeachRecordService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * 学员电子教学日志Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/teachRecord")
public class DtTeachRecordController extends BaseController
{
    private String prefix = "core/teachRecord";

    @Autowired
    private IDtTeachRecordService dtTeachRecordService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;

    @RequiresPermissions("core:teachRecord:view")
    @GetMapping()
    public String teachRecord(ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        return prefix + "/teachRecord";
    }

    /**
     * 查询学员电子教学日志列表
     */
    @RequiresPermissions("core:teachRecord:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTeachRecordQuery dtTeachRecord)
    {
        if(StringUtils.isNotNull(dtTeachRecord.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtTeachRecord.getJurid());
            dtTeachRecord.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtTeachRecord.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtTeachRecord.setSchoolids(schoolids);
        }
        startPage();
        List<DtTeachRecordResponse> list = dtTeachRecordService.selectTeachRecordList(dtTeachRecord);
        return getDataTable(list);
    }

    /**
     * 导出学员电子教学日志列表
     */
    @RequiresPermissions("core:teachRecord:export")
    @Log(title = "导出学员电子教学日志", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTeachRecord dtTeachRecord)
    {
        List<DtTeachRecord> list = dtTeachRecordService.selectDtTeachRecordList(dtTeachRecord);
        ExcelUtil<DtTeachRecord> util = new ExcelUtil<DtTeachRecord>(DtTeachRecord.class);
        return util.exportExcel(list, "学员电子教学日志数据");
    }

    /**
     * 新增学员电子教学日志
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存学员电子教学日志
     */
    @RequiresPermissions("core:teachRecord:add")
    @Log(title = "新增学员电子教学日志", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTeachRecord dtTeachRecord)
    {
        return toAjax(dtTeachRecordService.insertDtTeachRecord(dtTeachRecord));
    }

    /**
     * 修改学员电子教学日志
     */
    @RequiresPermissions("core:teachRecord:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTeachRecord dtTeachRecord = dtTeachRecordService.selectDtTeachRecordById(id);
        mmap.put("dtTeachRecord", dtTeachRecord);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员电子教学日志
     */
    @RequiresPermissions("core:teachRecord:edit")
    @Log(title = "修改学员电子教学日志", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTeachRecord dtTeachRecord)
    {
        return toAjax(dtTeachRecordService.updateDtTeachRecord(dtTeachRecord));
    }

    /**
     * 删除学员电子教学日志
     */
    @RequiresPermissions("core:teachRecord:remove")
    @Log(title = "删除学员电子教学日志", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTeachRecordService.deleteDtTeachRecordByIds(ids));
    }

    @GetMapping("/recorddtl/{id}")
    public String recorddtl(@PathVariable("id") Long id,ModelMap mmap)
    {
        DtTeachRecord dtTeachRecord = dtTeachRecordService.selectDtTeachRecordById(id);
        mmap.put("teachRecord",dtTeachRecord);
        return "core/teachRecorddtl/teachRecorddtl";
    }
}
