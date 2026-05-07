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
import com.dtsp.monitor.data.system.pub.Vo.StudentGraduateVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordProDtlQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachTimeResponse;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtStudentGraduate;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecord;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentGraduateService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


/**
 * @version 1.8
 * @注释 学员结业表Controller
 * @Author liuchuanping
 * @Date 2024-07-18 14:25
 */
@Controller
@RequestMapping("/core/graduate")
public class DtStudentGraduateController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(DtStudentGraduateController.class);
    private String prefix = "core/graduate";
    @Autowired
    private IDtStudentGraduateService dtStudentGraduateService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtSchoolService dtSchoolService;

    @RequiresPermissions("core:graduate:view")
    @GetMapping()
    public String graduate(ModelMap mmp) {
        /*DtStudentGraduate dtStudentGraduate = new DtStudentGraduate();
        List<DtStudentGraduate> list = dtStudentGraduateService.selectDtUniqueName(dtStudentGraduate);
        mmp.put("schoolNames", list);*/
        return prefix + "/graduate";
    }


    /**
     * @return * @return {@link null }
     * @Author liuchuanping
     * @Description //TODO 查询所有学员信息表
     * @Date 2024/07/19 10:35
     * @Param * @param null
     **/
    @RequiresPermissions("core:graduate:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtStudentGraduate dtStudentGraduate) {

        if(StringUtils.isNotNull(dtStudentGraduate.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudentGraduate.getJurid());
            dtStudentGraduate.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtStudentGraduate.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtStudentGraduate.setSchoolids(schoolids);
        }

        startPage();
        List<DtStudentGraduate> list = dtStudentGraduateService.selectDtStudentGraduateList(dtStudentGraduate);
        return getDataTable(list);
    }

    /**
     * 导出学员结业列表
     */
    @RequiresPermissions("core:graduate:export")
    @Log(title = "学员结业", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtStudentGraduate dtStudentGraduate) {
        if(StringUtils.isNotNull(dtStudentGraduate.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudentGraduate.getJurid());
            dtStudentGraduate.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtStudentGraduate.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtStudentGraduate.setSchoolids(schoolids);
        }
        List<DtStudentGraduate> list = dtStudentGraduateService.selectDtStudentGraduateList(dtStudentGraduate);
        ExcelUtil<DtStudentGraduate> util = new ExcelUtil<DtStudentGraduate>(DtStudentGraduate.class);
        return util.exportExcel(list, "学员结业数据");
    }


    /**
     * 新增保存学员结业
     */
    @RequiresPermissions("core:graduate:add")
    @Log(title = "新增学员结业", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtStudentGraduate dtStudentGraduate) {
        return toAjax(dtStudentGraduateService.insertDtStudentGraduate(dtStudentGraduate));
    }

    /**
     * 修改学员结业
     */
    @RequiresPermissions("core:graduate:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        DtStudentGraduate dtStudentGraduate = dtStudentGraduateService.selectDtStudentGraduateById(id);
        mmap.put("dtStudentGraduate", dtStudentGraduate);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员结业
     */
    @RequiresPermissions("core:graduate:edit")
    @Log(title = "修改学员结业", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtStudentGraduate dtStudentGraduate) {
        return toAjax(dtStudentGraduateService.updateDtStudentGraduate(dtStudentGraduate));
    }

    /**
     * @return { List<DtStudentGraduate> }
     * @Author liuchuaning
     * @Description 查询详情界面
     * @Date 2024/07/24 20:33
     **/
    @GetMapping("/dtl/{id}")
    public String dtl(@PathVariable("id") Long id, ModelMap mmap) {
        logger.info("结业详情信息，请求参数信息:{}", id);
        StudentGraduateVo dtStudentGraduate = dtStudentGraduateService.selectStudentGraduateById(id);
        mmap.put("graduate", dtStudentGraduate);
        return prefix + "/detail";
    }

    /**
     * 驾驶培训教学日志
     */
    @PostMapping("/detailProcess/")
    @ResponseBody
    public TableDataInfo detailProcess() {
        return getDataTable(null);
    }
}
