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
import com.dtsp.monitor.data.system.pub.domain.DtEvaluation;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.service.IDtCoachService;
import com.dtsp.monitor.data.system.pub.service.IDtEvaluationService;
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
 * @注释 评价信息Controller
 * @Author liuchuanping
 * @Date 2024-07-18 9:18
 */
@Controller
@RequestMapping("/core/evaluation")
public class DtEvaluationController extends BaseController {

    private String prefix = "core/evaluation";

    @Autowired
    private IDtEvaluationService dtEvaluationService;

    @Autowired
    private IDtCoachService dtCoachService;


    @Autowired
    private IDtSchoolService dtSchoolService;

    @Autowired
    private IDtStudentService dtStudentService;

    @RequiresPermissions("core:evaluationlist:view")
    @GetMapping()
    public String evaluationlist() {
        return prefix + "/evaluationlist";
    }

    /**
     * @Author liuchuanping
     * @Description //查询所有评价信息列表
     * @Date 2024/07/18 9:19
     * @Param * @param null
     * @return * @return {@link List<DtEvaluation> }
     **/
    @RequiresPermissions("core:evaluationlist:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtEvaluation evaluation){
        startPage();
        List<DtEvaluation> list = dtEvaluationService.selectDtEvaluationList(evaluation);
        return getDataTable(list);
    }

    /**
     * @Author liuchuanping
     * @Description //TODO 导出评价信息列表
     * @Date 2024/07/19 9:11
     * @Param * @param null
     * @return * @return {@link null }
     **/
    @RequiresPermissions("core:evaluation:export")
    @Log(title = "导出评价信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtEvaluation dtEvaluation){
        List<DtEvaluation> list = dtEvaluationService.selectDtEvaluationList(dtEvaluation);
        ExcelUtil<DtEvaluation> util = new ExcelUtil<DtEvaluation>(DtEvaluation.class);
        return util.exportExcel(list, "评价信息列表数据");
    }


    /**
     * 修改投诉信息
     */
    @RequiresPermissions("core:complaint:edit")
    @GetMapping("/detail/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        DtEvaluation dtEvaluation = dtEvaluationService.getById(id);
        mmap.put("dtEvaluation", dtEvaluation);
        /**
         *      * 1:教练员
         *      * 2:培训机构
         */
        int type = dtEvaluation.getType();
        String objenum = dtEvaluation.getEvalobject();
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
        String stuNum = dtEvaluation.getStunum();
        DtStudentVo dtStudent = dtStudentService.selectDtStudentVoByStunum(stuNum);
        mmap.put("dtStudent", dtStudent);
        return prefix + "/detail";
    }
}
