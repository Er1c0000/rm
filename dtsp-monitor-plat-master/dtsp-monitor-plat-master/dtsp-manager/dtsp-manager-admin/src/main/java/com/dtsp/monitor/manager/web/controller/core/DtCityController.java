package com.dtsp.monitor.manager.web.controller.core;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.domain.DtCity;
import com.dtsp.monitor.data.system.pub.service.IDtCityService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 城市代码Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/city")
public class DtCityController extends BaseController
{
    private String prefix = "core/city";

    @Autowired
    private IDtCityService dtCityService;

    @RequiresPermissions("core:city:view")
    @GetMapping()
    public String city()
    {
        return prefix + "/city";
    }

    /**
     * 查询城市代码树列表
     */
    @RequiresPermissions("core:city:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtCity dtCity)
    {
        startPage();
        List<DtCity> list = dtCityService.selectDtCityList(dtCity);
        if(ObjectUtil.isNotEmpty(list)) {
            list.stream().forEach(d->{
                long count = this.dtCityService.count(new LambdaQueryWrapper<DtCity>().eq(DtCity::getParentCode, d.getCode()));
                if(count < 1){
                    d.setIsTreeLeaf(0);
                }
            });
        }
        return getDataTable(list);
    }

    /**
     * 查询树表子节点数据
     */
    @PostMapping("/listChild")
    @ResponseBody
    public List<DtCity> listChild(DtCity gsBuilding)
    {
        List<DtCity> list = dtCityService.selectDtCityList(gsBuilding);
        if(ObjectUtil.isNotEmpty(list)) {
            list.stream().forEach(d->{
                long count = this.dtCityService.count(new LambdaQueryWrapper<DtCity>().eq(DtCity::getParentCode, d.getCode()));
                if(count < 1){
                    d.setIsTreeLeaf(0);
                }
            });
        }
        return list;
    }

    /**
     * 导出城市代码列表
     */
    @RequiresPermissions("core:city:export")
    @Log(title = "导出城市代码", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtCity dtCity)
    {
        List<DtCity> list = dtCityService.selectDtCityList(dtCity);
        ExcelUtil<DtCity> util = new ExcelUtil<DtCity>(DtCity.class);
        return util.exportExcel(list, "城市代码数据");
    }


    /**
     * 新增保存城市代码
     */
    @RequiresPermissions("core:city:add")
    @Log(title = "新增城市代码", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtCity dtCity)
    {
        return toAjax(dtCityService.insertDtCity(dtCity));
    }

    /**
     * 修改城市代码
     */
    @RequiresPermissions("core:city:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtCity dtCity = dtCityService.selectDtCityById(id);
        mmap.put("dtCity", dtCity);
        return prefix + "/edit";
    }

    /**
     * 修改保存城市代码
     */
    @RequiresPermissions("core:city:edit")
    @Log(title = "修改城市代码", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtCity dtCity)
    {
        return toAjax(dtCityService.updateDtCity(dtCity));
    }

    /**
     * 删除
     */
    @RequiresPermissions("core:city:remove")
    @Log(title = "删除城市代码", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @GetMapping("/remove/{id}")
    @ResponseBody
    public AjaxResult remove(@PathVariable("id") Long id)
    {
        return toAjax(dtCityService.deleteDtCityById(id));
    }

    /**
     * 选择城市代码树
     */
    @GetMapping(value = { "/selectCityTree/{id}", "/selectCityTree/" })
    public String selectCityTree(@PathVariable(value = "id", required = false) Long id, ModelMap mmap)
    {
        if (StringUtils.isNotNull(id))
        {
            mmap.put("dtCity", dtCityService.selectDtCityById(id));
        }
        return prefix + "/tree";
    }

    /**
     * 加载城市代码树列表
     */
    @GetMapping("/treeData")
    @ResponseBody
    public List<Ztree> treeData()
    {
        List<Ztree> ztrees = dtCityService.selectDtCityTree();
        return ztrees;
    }
}
