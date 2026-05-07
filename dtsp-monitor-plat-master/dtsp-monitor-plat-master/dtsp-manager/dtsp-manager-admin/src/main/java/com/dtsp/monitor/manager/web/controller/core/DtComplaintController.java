package com.dtsp.monitor.manager.web.controller.core;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentVo;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtComplaint;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.service.IDtCoachService;
import com.dtsp.monitor.data.system.pub.service.IDtComplaintService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @version 1.8
 * @注释 投诉信息Controller
 * @Author liuchuanping
 * @Date 2024-07-18 12:13
 */
@Controller
@RequestMapping("/core/complaint")
public class DtComplaintController extends BaseController {
    private String prefix = "core/complaint";

    @Autowired
    private IDtComplaintService dtComplatinService;

    @Autowired
    private IDtCoachService dtCoachService;


    @Autowired
    private IDtSchoolService dtSchoolService;

    @Autowired
    private IDtStudentService dtStudentService;



    @RequiresPermissions("core:complaint:view")
    @GetMapping()
    public String blacklist() {
        return prefix + "/complaint";
    }

    /**
     * @return * @return
     * @Author liuchuanping
     * @Description //TODO 查询所有投诉信息列表
     * @Date 2024/07/18 14:54
     * @Param * @param null
     **/
    @RequiresPermissions("core:complaint:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtComplaint dtComplaint) {
        startPage();
        List<DtComplaint> list = dtComplatinService.selectComplatinList(dtComplaint);
        return getDataTable(list);
    }

    /**
     * 导出投诉信息列表
     */
    @RequiresPermissions("core:complaint:export")
    @Log(title = "导出投诉信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtComplaint dtComplaint) {
        List<DtComplaint> list = dtComplatinService.selectComplatinList(dtComplaint);
        ExcelUtil<DtComplaint> util = new ExcelUtil<DtComplaint>(DtComplaint.class);
        return util.exportExcel(list, "投诉信息数据");
    }

    /**
     * 新增投诉信息
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存投诉信息
     */
    @RequiresPermissions("core:complaint:add")
    @Log(title = "新增投诉信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtComplaint dtComplaint) {
        return toAjax(dtComplatinService.insertDtComplaint(dtComplaint));
    }

    /**
     * 修改投诉信息
     */
    @RequiresPermissions("core:complaint:edit")
    @GetMapping("/detail/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        DtComplaint dtComplaint = dtComplatinService.selectDtComplaintById(id);
        mmap.put("dtComplaint", dtComplaint);
        /**
         *      * 1:教练员
         *      * 2:培训机构
         */
        int type = dtComplaint.getType();
        String objenum = dtComplaint.getObjenum();
        switch (type){
            case 1:
                //教练信息  dt_coach
                DtCoach dtCoach = dtCoachService.getOne(new LambdaQueryWrapper<DtCoach>().eq(DtCoach::getCoachnum, objenum));
                mmap.put("dtCoach", dtCoach);
                break;
            case 2:
                //机构信息
                DtSchool dtSchool = dtSchoolService.getOne(new LambdaQueryWrapper<DtSchool>().eq(DtSchool::getInscode, objenum));
                mmap.put("dtSchool", dtSchool);
                break;
        }
        //学员信息  dt_student
        String stuNum = dtComplaint.getStunum();
        DtStudentVo dtStudent = dtStudentService.selectDtStudentVoByStunum(stuNum);
        mmap.put("dtStudent", dtStudent);
        return prefix + "/detail";
    }

    /**
     * 修改保存投诉信息
     */
    @RequiresPermissions("core:complaint:edit")
    @Log(title = "修改投诉信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtComplaint dtComplaint) {
        return toAjax(dtComplatinService.updateDtComplaint(dtComplaint));
    }

    /**
     * 删除投诉信息
     */
    @RequiresPermissions("core:complaint:remove")
    @Log(title = "删除投诉信息", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(dtComplatinService.deleteDtComplaintByIds(ids));
    }
}
