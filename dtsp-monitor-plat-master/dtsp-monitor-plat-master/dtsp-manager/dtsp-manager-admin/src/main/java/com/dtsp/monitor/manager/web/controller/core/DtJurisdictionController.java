package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdictionRegion;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionRegionService;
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
import com.dtsp.monitor.data.system.pub.domain.DtJurisdiction;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;

/**
 * 管辖机构，本手工维护Controller
 * 
 * @author sh
 * @date 2024-07-29
 */
@Controller
@RequestMapping("/core/jurisdiction")
public class DtJurisdictionController extends BaseController
{
    private String prefix = "core/jurisdiction";

    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtJurisdictionRegionService dtJurisdictionRegionService;

    @RequiresPermissions("core:jurisdiction:view")
    @GetMapping()
    public String jurisdiction()
    {
        return prefix + "/jurisdiction";
    }

    /**
     * 查询管辖机构，本手工维护树列表
     */
    @RequiresPermissions("core:jurisdiction:list")
    @PostMapping("/list")
    @ResponseBody
    public List<DtJurisdiction> list(DtJurisdiction dtJurisdiction)
    {
        List<DtJurisdiction> list = dtJurisdictionService.selectDtJurisdictionList(dtJurisdiction);
        return list;
    }

    /**
     * 导出管辖机构，本手工维护列表
     */
    @RequiresPermissions("core:jurisdiction:export")
    @Log(title = "导出管辖机构", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtJurisdiction dtJurisdiction)
    {
        List<DtJurisdiction> list = dtJurisdictionService.selectDtJurisdictionList(dtJurisdiction);
        ExcelUtil<DtJurisdiction> util = new ExcelUtil<DtJurisdiction>(DtJurisdiction.class);
        return util.exportExcel(list, "管辖机构，本手工维护数据");
    }

    /**
     * 新增管辖机构，本手工维护
     */
    @GetMapping(value = { "/add/{jurid}", "/add/" })
    public String add(@PathVariable(value = "jurid", required = false) Long jurid, ModelMap mmap)
    {
        if (StringUtils.isNotNull(jurid))
        {
            mmap.put("dtJurisdiction", dtJurisdictionService.selectDtJurisdictionByJurid(jurid));
        }
        return prefix + "/add";
    }

    /**
     * 新增保存管辖机构，本手工维护
     */
    @RequiresPermissions("core:jurisdiction:add")
    @Log(title = "新增管辖机构", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtJurisdiction dtJurisdiction)
    {
        return toAjax(dtJurisdictionService.insertDtJurisdiction(dtJurisdiction));
    }

    /**
     * 修改管辖机构，本手工维护
     */
    @RequiresPermissions("core:jurisdiction:edit")
    @GetMapping("/edit/{jurid}")
    public String edit(@PathVariable("jurid") Long jurid, ModelMap mmap)
    {
        DtJurisdiction dtJurisdiction = dtJurisdictionService.selectDtJurisdictionByJurid(jurid);
        mmap.put("dtJurisdiction", dtJurisdiction);
        DtJurisdictionRegion region = new DtJurisdictionRegion();
        region.setJuridId(jurid);
        List<DtJurisdictionRegion> regions = dtJurisdictionRegionService.selectDtJurisdictionRegionList(region);
        mmap.put("regions", regions);
        return prefix + "/edit";
    }

    /**
     * 修改保存管辖机构，本手工维护
     */
    @RequiresPermissions("core:jurisdiction:edit")
    @Log(title = "修改管辖机构", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtJurisdiction dtJurisdiction)
    {
        return toAjax(dtJurisdictionService.updateDtJurisdiction(dtJurisdiction));
    }

    /**
     * 删除
     */
    @RequiresPermissions("core:jurisdiction:remove")
    @Log(title = "删除管辖机构", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @GetMapping("/remove/{jurid}")
    @ResponseBody
    public AjaxResult remove(@PathVariable("jurid") Long jurid)
    {
        return toAjax(dtJurisdictionService.deleteDtJurisdictionByJurid(jurid));
    }

    /**
     * 选择管辖机构，本手工维护树
     */
    @GetMapping(value = { "/selectJurisdictionTree/{jurid}", "/selectJurisdictionTree/" })
    public String selectJurisdictionTree(@PathVariable(value = "jurid", required = false) Long jurid, ModelMap mmap)
    {
        if (StringUtils.isNotNull(jurid))
        {
            mmap.put("dtJurisdiction", dtJurisdictionService.selectDtJurisdictionByJurid(jurid));
        }
        return prefix + "/tree";
    }

    /**
     * 加载管辖机构，本手工维护树列表
     */
    @GetMapping("/treeData")
    @ResponseBody
    public List<Ztree> treeData()
    {
        List<Ztree> ztrees = dtJurisdictionService.selectDtJurisdictionTree();
        return ztrees;
    }

    @GetMapping("/regions/{jurid}")
    public String regions(@PathVariable(value = "jurid") Long jurid, ModelMap mmap)
    {
        DtJurisdiction jurisdiction = dtJurisdictionService.selectDtJurisdictionByJurid(jurid);
        mmap.put("jurid", jurid);
        mmap.put("jurname", jurisdiction.getJurname());

        return "core/jurisdictionRegion/jurisdictionRegion";
    }
}
