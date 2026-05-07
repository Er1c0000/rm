package com.dtsp.monitor.manager.web.controller.core;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.Rnum;
import com.dtsp.monitor.data.system.pub.Vo.student.*;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubject;
import com.dtsp.monitor.data.system.pub.service.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 学员阶段培训Controller
 *
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/teachSubject")
public class DtTeachSubjectController extends BaseController {
    private String prefix = "core/teachSubject";

    @Autowired
    private IDtTeachSubjectService dtTeachSubjectService;
    @Autowired
    private IDtStudentService dtStudentService;
    @Autowired
    private IDtTeachRecorddtlService dtTeachRecorddtlService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;

    @RequiresPermissions("core:teachSubject:view")
    @GetMapping()
    public String teachSubject(ModelMap mmap) {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        return prefix + "/teachSubject";
    }

    /**
     * 查询学员阶段培训列表
     */
    @RequiresPermissions("core:teachSubject:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTeachSubjectQuery dtTeachSubject) {

        if(StringUtils.isNotNull(dtTeachSubject.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtTeachSubject.getJurid());
            dtTeachSubject.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtTeachSubject.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtTeachSubject.setSchoolids(schoolids);
        }

        startPage();
        List<DtTeachSubjectResponse> list = dtTeachSubjectService.selectTeachSubjectList(dtTeachSubject);
        return getDataTable(list);
    }

    /**
     * 详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap) {
        logger.info("阶段学时审核管理详情，请求的参数：{}", id);
        DtTeachSubject subject = dtTeachSubjectService.selectDtTeachSubjectById(id);
        DtStudentVo dtStudent = dtStudentService.selectDtStudentVoByStunum(subject.getStunum());
        mmap.put("dtStudent", dtStudent);
        mmap.put("subject", subject);
        return prefix + "/dtlDetail";
    }

    /**
     * 变更记录
     */
    @PostMapping("/queryTeachRecorddtlList/{id}")
    @ResponseBody
    public TableDataInfo queryTeachRecorddtlList(@PathVariable("id") Long id) {
        logger.info("查询电子教学日志审核,请求参数：{}", id);
        DtTeachSubject subject = dtTeachSubjectService.selectDtTeachSubjectById(id);
        String recArrayStr = subject.getRecArray();
        /*   recArrayStr = recArrayStr.replaceAll("(\\u00a0+| )", "");*/
        List<Rnum> rnumList = JSONObject.parseArray(recArrayStr, Rnum.class);
        List<String> rnums = rnumList.stream().map(Rnum::getRnum).collect(Collectors.toList());
        DtTeachRecordDtlQuery query = new DtTeachRecordDtlQuery();
        query.setStunum(subject.getStunum());
        query.setRecnums(rnums);
        List<DtTeachRecordDtlResponse> list = dtTeachRecorddtlService.selectTeachRecorddtlList(query);
        logger.info("查询电子教学日志审核,返回的记录列表：{}", JSONObject.toJSONString(list));
        return getDataTable(list);
    }

    /**
     * 导出学员阶段培训列表
     */
    @RequiresPermissions("core:teachSubject:export")
    @Log(title = "导出学员阶段培训", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTeachSubject dtTeachSubject) {

        if(StringUtils.isNotNull(dtTeachSubject.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtTeachSubject.getJurid());
            dtTeachSubject.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtTeachSubject.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtTeachSubject.setSchoolids(schoolids);
        }
        List<DtTeachSubject> list = dtTeachSubjectService.selectDtTeachSubjectList(dtTeachSubject);
        ExcelUtil<DtTeachSubject> util = new ExcelUtil<DtTeachSubject>(DtTeachSubject.class);
        return util.exportExcel(list, "学员阶段培训数据");
    }

    /**
     * 新增学员阶段培训
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存学员阶段培训
     */
    @RequiresPermissions("core:teachSubject:add")
    @Log(title = "新增学员阶段培训", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTeachSubject dtTeachSubject) {
        return toAjax(dtTeachSubjectService.insertDtTeachSubject(dtTeachSubject));
    }

    /**
     * 修改学员阶段培训
     */
    @RequiresPermissions("core:teachSubject:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        DtTeachSubject dtTeachSubject = dtTeachSubjectService.selectDtTeachSubjectById(id);
        mmap.put("dtTeachSubject", dtTeachSubject);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员阶段培训
     */
    @RequiresPermissions("core:teachSubject:edit")
    @Log(title = "修改学员阶段培训", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTeachSubject dtTeachSubject) {
        return toAjax(dtTeachSubjectService.updateDtTeachSubject(dtTeachSubject));
    }

    /**
     * 删除学员阶段培训
     */
    @RequiresPermissions("core:teachSubject:remove")
    @Log(title = "删除学员阶段培训", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(dtTeachSubjectService.deleteDtTeachSubjectByIds(ids));
    }

    @GetMapping("/subjectReexam/{id}")
    public String subjectReexam(@PathVariable("id") Long id, ModelMap mmap) {
        mmap.put("unionId", id);
        return "core/teachSubjectReexam/teachSubjectReexam";
    }

    @RequiresPermissions("core:teachSubject:changeCheckStatus")
    @Log(title = "变更复审状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping("/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids, Integer checkStatus, String reason) {
        int num = dtTeachSubjectService.changeCheckStatus(ids, checkStatus, reason);
        if (num > 0) {
            return AjaxResult.success();
        } else {
            return AjaxResult.error("没有需要审核的记录");
        }
    }
}
