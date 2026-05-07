package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;
import java.util.Objects;

import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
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
import com.dtsp.monitor.data.system.pub.domain.DtStudentExam;
import com.dtsp.monitor.data.system.pub.service.IDtStudentExamService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;

/**
 * 学员考试成绩Controller
 * 
 * @author sh
 * @date 2024-09-25
 */
@Controller
@RequestMapping("/core/studentExam")
public class DtStudentExamController extends BaseController
{
    private String prefix = "core/studentExam";

    @Autowired
    private IDtStudentExamService dtStudentExamService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;


    @RequiresPermissions("core:studentExam:view")
    @GetMapping()
    public String studentExam()
    {
        return prefix + "/studentExam";
    }

    /**
     * 查询学员考试成绩列表
     */
    @RequiresPermissions("core:studentExam:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtStudentExam dtStudentExam)
    {
        if(Objects.nonNull(dtStudentExam.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudentExam.getJurid());
            dtStudentExam.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtStudentExam.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtStudentExam.setSchoolids(schoolids);
        }
        startPage();
        List<DtStudentExam> list = dtStudentExamService.selectDtStudentExamList(dtStudentExam);
        return getDataTable(list);
    }

    /**
     * 导出学员考试成绩列表
     */
    @RequiresPermissions("core:studentExam:export")
    @Log(title = "导出学员考试成绩", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtStudentExam dtStudentExam)
    {
        List<DtStudentExam> list = dtStudentExamService.selectDtStudentExamList(dtStudentExam);
        ExcelUtil<DtStudentExam> util = new ExcelUtil<DtStudentExam>(DtStudentExam.class);
        return util.exportExcel(list, "学员考试成绩数据");
    }

    /**
     * 新增学员考试成绩
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存学员考试成绩
     */
    @RequiresPermissions("core:studentExam:add")
    @Log(title = "新增学员考试成绩", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtStudentExam dtStudentExam)
    {
        return toAjax(dtStudentExamService.insertDtStudentExam(dtStudentExam));
    }

    /**
     * 修改学员考试成绩
     */
    @RequiresPermissions("core:studentExam:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtStudentExam dtStudentExam = dtStudentExamService.selectDtStudentExamById(id);
        mmap.put("dtStudentExam", dtStudentExam);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员考试成绩
     */
    @RequiresPermissions("core:studentExam:edit")
    @Log(title = "修改学员考试成绩", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtStudentExam dtStudentExam)
    {
        return toAjax(dtStudentExamService.updateDtStudentExam(dtStudentExam));
    }

    /**
     * 删除学员考试成绩
     */
    @RequiresPermissions("core:studentExam:remove")
    @Log(title = "删除学员考试成绩", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtStudentExamService.deleteDtStudentExamByIds(ids));
    }
}
