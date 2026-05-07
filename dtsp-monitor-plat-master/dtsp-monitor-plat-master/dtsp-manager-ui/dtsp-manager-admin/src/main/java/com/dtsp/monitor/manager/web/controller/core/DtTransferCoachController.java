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
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCoach;
import com.dtsp.monitor.data.system.pub.service.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 教练员转入信息Controller
 * 
 * @author sh
 * @date 2024-12-19
 */
@Controller
@RequestMapping("/core/transferCoach")
public class DtTransferCoachController extends BaseController
{
    private String prefix = "core/transferCoach";

    @Autowired
    private IDtTransferCoachService dtTransferCoachService;

    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private ClassRecorddtlNotifyService notifyService;

    @RequiresPermissions("core:transferCoach:view")
    @GetMapping()
    public String transferCoach()
    {
        return prefix + "/transferCoach";
    }

    /**
     * 查询教练员转入信息列表
     */
    @RequiresPermissions("core:transferCoach:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTransferCoach dtCoach)
    {
        Set<String> inscodes = new HashSet<>();
        if(StringUtils.isNotEmpty(dtCoach.getSchoolName()) && StringUtils.isNotNull(dtCoach.getSchoolName())){
            List<DtSchool> schools = dtSchoolService.queryBySchoolname(dtCoach.getSchoolName());
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
                /*Set<String> inscodes = schools.stream()
                        .map(DtSchool::getInscode)
                        .collect(Collectors.toCollection(HashSet::new));*/

            }
        }
        if(StringUtils.isNotEmpty(dtCoach.getDistrict()) && StringUtils.isNotNull(dtCoach.getDistrict())) {
            DtSchool dtSchool = new DtSchool();
            dtSchool.setDistrict(dtCoach.getDistrict());
            List<DtSchool> schools = dtSchoolService.selectDtSchoolList(dtSchool);
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
            }
        }
        if(!inscodes.isEmpty()){
            dtCoach.setInscodes(inscodes);
        }

        if(StringUtils.isNotNull(dtCoach.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCoach.getJurid());
            dtCoach.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCoach.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCoach.setSchoolids(schoolids);
        }
        startPage();
        List<DtTransferCoach> list = dtTransferCoachService.selectDtTransferCoachList(dtCoach);
        return getDataTable(list);
    }

    /**
     * 导出教练员转入信息列表
     */
    @RequiresPermissions("core:transferCoach:export")
    @Log(title = "导出教练员转入信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTransferCoach dtCoach)
    {
        Set<String> inscodes = new HashSet<>();
        if(StringUtils.isNotEmpty(dtCoach.getSchoolName()) && StringUtils.isNotNull(dtCoach.getSchoolName())){
            List<DtSchool> schools = dtSchoolService.queryBySchoolname(dtCoach.getSchoolName());
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
                /*Set<String> inscodes = schools.stream()
                        .map(DtSchool::getInscode)
                        .collect(Collectors.toCollection(HashSet::new));*/

            }
        }
        if(StringUtils.isNotEmpty(dtCoach.getDistrict()) && StringUtils.isNotNull(dtCoach.getDistrict())) {
            DtSchool dtSchool = new DtSchool();
            dtSchool.setDistrict(dtCoach.getDistrict());
            List<DtSchool> schools = dtSchoolService.selectDtSchoolList(dtSchool);
            if(!schools.isEmpty()){
                for (DtSchool school : schools) {
                    inscodes.add(school.getInscode());
                }
            }
        }
        if(!inscodes.isEmpty()){
            dtCoach.setInscodes(inscodes);
        }

        if(StringUtils.isNotNull(dtCoach.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCoach.getJurid());
            dtCoach.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCoach.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCoach.setSchoolids(schoolids);
        }
        List<DtTransferCoach> list = dtTransferCoachService.selectDtTransferCoachList(dtCoach);
        ExcelUtil<DtTransferCoach> util = new ExcelUtil<DtTransferCoach>(DtTransferCoach.class);
        return util.exportExcel(list, "教练员转入信息数据");
    }

    /**
     * 新增教练员转入信息
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存教练员转入信息
     */
    @RequiresPermissions("core:transferCoach:add")
    @Log(title = "新增教练员转入信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTransferCoach dtTransferCoach)
    {
        return toAjax(dtTransferCoachService.insertDtTransferCoach(dtTransferCoach));
    }

    /**
     * 修改教练员转入信息
     */
    @RequiresPermissions("core:transferCoach:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTransferCoach dtTransferCoach = dtTransferCoachService.selectDtTransferCoachById(id);
        mmap.put("dtTransferCoach", dtTransferCoach);
        return prefix + "/edit";
    }

    /**
     * 修改保存教练员转入信息
     */
    @RequiresPermissions("core:transferCoach:edit")
    @Log(title = "修改教练员转入信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTransferCoach dtTransferCoach)
    {
        return toAjax(dtTransferCoachService.updateDtTransferCoach(dtTransferCoach));
    }

    /**
     * 删除教练员转入信息
     */
    @RequiresPermissions("core:transferCoach:remove")
    @Log(title = "删除教练员转入信息", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTransferCoachService.deleteDtTransferCoachByIds(ids));
    }


    @RequiresPermissions("core:transferCoach:changeSyncStatus")
    @Log(title = "变更转入教练员备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        DtTransferCoach transferCoach = this.dtTransferCoachService.getById(ids);
        int i = commonService.changeSyncStatus("transferCoach",ids,syncStatus,reason);
        if(i > 0){
            Map<String, Object> map = new HashMap<>(16);
            map.put("coachnum", transferCoach.getTransfernum());
            map.put("result", syncStatus == 2 ? "0" : "1");
            map.put("step", "transfer");
            notifyService.reviewNotify("3", map);
        }
        return toAjax(i);
    }

    @RequiresPermissions("core:transferCoach:changeCheckStatus")
    @Log(title = "变更转入教练员审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {

        DtTransferCoach transferCoach = this.dtTransferCoachService.getById(ids);
        int i = commonService.changeCheckStatus("transferCoach",ids,checkStatus,reason);
        if(i > 0){
            Map<String, Object> map = new HashMap<>(16);
            map.put("coachnum", transferCoach.getTransfernum());
            map.put("result", checkStatus == 1 ? "0" : "1");
            map.put("step", "submit");
            notifyService.reviewNotify("3", map);
        }
        return toAjax(i);
    }
}
