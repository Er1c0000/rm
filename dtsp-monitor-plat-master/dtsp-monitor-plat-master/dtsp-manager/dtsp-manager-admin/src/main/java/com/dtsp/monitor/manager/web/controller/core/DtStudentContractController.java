package com.dtsp.monitor.manager.web.controller.core;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentContractQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentContractResponse;
import com.dtsp.monitor.data.system.pub.domain.DtStudentContract;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentContractService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * 学员合同信息Controller
 * 
 * @author sh
 * @date 2024-09-17
 */
@Controller
@RequestMapping("/core/contract")
public class DtStudentContractController extends BaseController
{
    private String prefix = "core/contract";

    @Autowired
    private IDtStudentContractService dtStudentContractService;

    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtSchoolService dtSchoolService;

    @RequiresPermissions("core:contract:view")
    @GetMapping()
    public String contract()
    {
        return prefix + "/contract";
    }

    /**
     * 查询学员列表
     */
    @RequiresPermissions("core:student:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtStudentContractQuery dtStudentContract) {
        logger.info("查询学员合同列表,请求参数：{}", JSONObject.toJSONString(dtStudentContract));
        /*if(Objects.nonNull(dtStudent.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudent.getJurid());
            dtStudent.setJurids(jurids);
        }*/
        if(Objects.nonNull(dtStudentContract.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtStudentContract.getJurid());
            dtStudentContract.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtStudentContract.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtStudentContract.setSchoolids(schoolids);
        }
        startPage();
        List<DtStudentContractResponse> list = dtStudentContractService.selectDtStudentContractList(dtStudentContract);
        return getDataTable(list);
    }

    /**
     * 导出学员合同信息列表
     */
    @RequiresPermissions("core:contract:export")
    @Log(title = "导出学员合同信息", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtStudentContractQuery dtStudentContract)
    {
        List<DtStudentContractResponse> list = dtStudentContractService.selectDtStudentContractList(dtStudentContract);
        ExcelUtil<DtStudentContractResponse> util = new ExcelUtil<DtStudentContractResponse>(DtStudentContractResponse.class);
        return util.exportExcel(list, "学员合同信息数据");
    }


    /**
     * 新增保存学员合同信息
     */
    @RequiresPermissions("core:contract:add")
    @Log(title = "新增学员合同信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtStudentContract dtStudentContract)
    {
        return toAjax(dtStudentContractService.insertDtStudentContract(dtStudentContract));
    }

    /**
     * 修改学员合同信息
     */
    @RequiresPermissions("core:contract:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtStudentContract dtStudentContract = dtStudentContractService.selectDtStudentContractById(id);
        mmap.put("dtStudentContract", dtStudentContract);
        return prefix + "/edit";
    }

    /**
     * 修改保存学员合同信息
     */
    @RequiresPermissions("core:contract:edit")
    @Log(title = "修改学员合同信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtStudentContract dtStudentContract)
    {
        return toAjax(dtStudentContractService.updateDtStudentContract(dtStudentContract));
    }

}
