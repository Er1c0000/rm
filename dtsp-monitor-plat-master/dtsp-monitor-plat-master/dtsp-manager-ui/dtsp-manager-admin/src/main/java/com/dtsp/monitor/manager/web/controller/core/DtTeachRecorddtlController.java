package com.dtsp.monitor.manager.web.controller.core;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.student.*;
import com.dtsp.monitor.data.system.pub.domain.DtRegions;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.domain.DtTrainimgInfo;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.data.system.pub.utils.DateUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 学员电子教学日志详情Controller
 *
 * @author sh
 * @date 2024-07-14
 */
@Controller
@RequestMapping("/core/teachRecorddtl")
public class DtTeachRecorddtlController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(DtTeachRecorddtlController.class);
    private String prefix = "core/teachRecorddtl";
    @Autowired
    private IDtTeachRecorddtlService dtTeachRecorddtlService;
    @Autowired
    private IDtStudentService dtStudentService;
    @Autowired
    private IDtTeachTimeService dtTeachTimeService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtJurisdictionRegionService dtJurisdictionRegionService;
    @Autowired
    private IDtTrainimgInfoService dtTrainimgInfoService;
    @Autowired
    private IDtRegionsService regionsService;

    @RequiresPermissions("core:teachRecorddtl:view")
    @GetMapping()
    public String teachRecorddtl() {
        return prefix + "/teachRecorddtl";
    }

    /**
     * 查询学员电子教学日志详情列表
     */
    @RequiresPermissions("core:teachRecorddtl:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTeachRecordDtlQuery dtTeachRecorddtl) {
        logger.info("电子教学日志明细查询，请求的参数：{}", JSONObject.toJSONString(dtTeachRecorddtl));
        startPage();
        List<DtTeachRecordDtlResponse> list = dtTeachRecorddtlService.selectTeachRecorddtlList(dtTeachRecorddtl);
        return getDataTable(list);
    }

    /**
     * 详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap) {
        logger.info("电子教学日志详情，请求的参数：{}", id);
        DtTeachRecordDtlResponse dtl = dtTeachRecorddtlService.queryDtTeachRecorddtlById(id);
        DtStudentVo dtStudent = dtStudentService.selectDtStudentVoByStunum(dtl.getStunum());
        mmap.put("dtStudent", dtStudent);
        mmap.put("recorddtl", dtl);

        /**
         * 20241021 xsj 增加培训过程明细图片展示
         */
        DtTrainimgInfo trainimg = new DtTrainimgInfo();
        trainimg.setStunum(dtl.getStunum());
        trainimg.setSubjcode(dtl.getSubjcode());
        trainimg.setStarttime(dtl.getStarttime());
        trainimg.setEndtime(dtl.getEndtime());
        List<DtTrainimgInfo> trainimgs = dtTrainimgInfoService.selectDtTrainimgInfoList(trainimg);
        for (DtTrainimgInfo info : trainimgs) {
            info.setPtime(DateUtils.format(DateUtils.yyyyMMddHHmmss2Date(info.getPtime())));
        }
        mmap.put("trainimgs", trainimgs);


        //获取轨迹
        List<Map> poitList = new ArrayList<>(16);
        String classId = dtl.getClassId();
        List<DtTeachTimeResponse> list = dtTeachTimeService.selectTeachTimeList(classId);
        poitList = list.stream().map(d->{
            Map<String, Object> map = new HashMap<>(2);
            BigDecimal latitude = new BigDecimal(d.getLatitude()).divide(new BigDecimal("1000000"));
            BigDecimal longitude =  new BigDecimal(d.getLongitude()).divide(new BigDecimal("1000000"));
            map.put("lat", latitude);
            map.put("lng", longitude);
            return map;
        }).collect(Collectors.toList());
        mmap.put("poitList", poitList);

        //获取电子围栏
        /*
        List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudent.getJurid());
        List<DtJurisdictionRegion> jurisdictionRegionList = this.dtJurisdictionRegionService.list(new LambdaQueryWrapper<DtJurisdictionRegion>()
                .in(DtJurisdictionRegion::getJuridId, jurids));
        List<Map> jurisdictionList = jurisdictionRegionList.stream().map(d->{
            String [] coordinates = d.getCoordinates().split(";");
            Map<String, Object> map = new HashMap<>(2);
            map.put("name", d.getRegionName());
            map.put("poit", coordinates);
            return map;
        }).collect(Collectors.toList());
        */
        List<DtRegions> regionList = this.regionsService.list(new LambdaQueryWrapper<DtRegions>()
                .eq(DtRegions::getInscode, dtl.getInscode()));
        List<Map> jurisdictionList = regionList.stream().map(d->{
            Map<String, Object> map = new HashMap<>(2);
            map.put("name", d.getRegionsName());
            map.put("poit", d.getPolygon());
            return map;
        }).collect(Collectors.toList());
        mmap.put("jurisdiction", jurisdictionList);

        //科目一和科目四的明细和科目二，科目三不一样，所以要分别走不同的页面
        if (dtl.getSubjectid() == 1 || dtl.getSubjectid() == 4) {
            return prefix + "/dtlDetail";
        } else {
            return prefix + "/dtlPriDetail";
        }
    }

    /**
     * 过程明细
     */
    @PostMapping("/detailProcess/")
    @ResponseBody
    public TableDataInfo detailProcess(DtTeachRecordProDtlQuery query) {
        logger.info("过程明细，请求的参数：{}", JSONObject.toJSONString(query));
        startPage();
        List<DtTeachTimeResponse> list = dtTeachTimeService.selectTeachTimeList(query.getClassId());
        return getDataTable(list);
    }


    /**
     * 导出学员电子教学日志详情列表
     */
    @RequiresPermissions("core:teachRecorddtl:export")
    @Log(title = "导出学员电子教学日志详情", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTeachRecorddtl dtTeachRecorddtl) {
        List<DtTeachRecorddtl> list = dtTeachRecorddtlService.selectDtTeachRecorddtlList(dtTeachRecorddtl);
        ExcelUtil<DtTeachRecorddtl> util = new ExcelUtil<DtTeachRecorddtl>(DtTeachRecorddtl.class);
        return util.exportExcel(list, "学员电子教学日志详情数据");
    }

    /**
     * 新增学员电子教学日志详情
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存学员电子教学日志详情
     */
    @RequiresPermissions("core:teachRecorddtl:add")
    @Log(title = "新增学员电子教学日志详情", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTeachRecorddtl dtTeachRecorddtl) {
        return toAjax(dtTeachRecorddtlService.insertDtTeachRecorddtl(dtTeachRecorddtl));
    }

    /**
     * 修改学员电子教学日志详情
     */
    @RequiresPermissions("core:teachRecorddtl:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        DtTeachRecorddtl dtTeachRecorddtl = dtTeachRecorddtlService.selectDtTeachRecorddtlById(id);
        mmap.put("dtTeachRecorddtl", dtTeachRecorddtl);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员电子教学日志详情
     */
    @RequiresPermissions("core:teachRecorddtl:edit")
    @Log(title = "修改学员电子教学日志详情", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTeachRecorddtl dtTeachRecorddtl) {
        return toAjax(dtTeachRecorddtlService.updateDtTeachRecorddtl(dtTeachRecorddtl));
    }

    /**
     * 删除学员电子教学日志详情
     */
    @RequiresPermissions("core:teachRecorddtl:remove")
    @Log(title = "删除学员电子教学日志详情", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(dtTeachRecorddtlService.deleteDtTeachRecorddtlByIds(ids));
    }


    @RequiresPermissions("core:teachRecorddtl:checkDtl")
    @Log(title = "培训时长复审", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/checkDtl/{id}")
    @ResponseBody
    public AjaxResult checkDtl(@PathVariable("id") Long id){
        DtTeachRecorddtl recorddtl = this.dtTeachRecorddtlService.getById(id);
        if(ObjectUtil.isNotEmpty(recorddtl.getExamValidtime()) && recorddtl.getExamValidtime().intValue() > 0){
            return AjaxResult.error("初审通过，无需复审");
        }
        this.dtTeachRecorddtlService.checkDtTeachRecorddtl(2, recorddtl);
        return toAjax(true);
    }

    @RequiresPermissions("core:teachRecorddtl:reCheckDtl")
    @Log(title = "培训时长终审", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/reCheckDtl/{id}")
    @ResponseBody
    public AjaxResult reCheckDtl(@PathVariable("id") Long id){
        DtTeachRecorddtl recorddtl = this.dtTeachRecorddtlService.getById(id);
        if(ObjectUtil.isNotEmpty(recorddtl.getExamValidtime()) && recorddtl.getExamValidtime().intValue() > 0){
            return AjaxResult.error("初审通过，无需终审");
        }
        if(ObjectUtil.isNotEmpty(recorddtl.getReexamValidtime()) && recorddtl.getReexamValidtime().intValue() > 0){
            return AjaxResult.error("复审通过，无需终审");
        }
        this.dtTeachRecorddtlService.checkDtTeachRecorddtl(3, recorddtl);
        return toAjax(true);
    }


}
