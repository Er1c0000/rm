package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.LogLevel;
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
import com.dtsp.monitor.data.system.pub.domain.DtTcpDeviceLocations;
import com.dtsp.monitor.data.system.pub.service.IDtTcpDeviceLocationsService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;

/**
 * tcp上传轨迹数据Controller
 * 
 * @author sh
 * @date 2024-07-13
 */
@Controller
@RequestMapping("/core/tcpDeviceLocations")
public class DtTcpDeviceLocationsController extends BaseController
{
    private String prefix = "core/tcpDeviceLocations";

    @Autowired
    private IDtTcpDeviceLocationsService dtTcpDeviceLocationsService;

    @RequiresPermissions("core:tcpDeviceLocations:view")
    @GetMapping()
    public String tcpDeviceLocations()
    {
        return prefix + "/tcpDeviceLocations";
    }

    /**
     * 查询tcp上传轨迹数据列表
     */
    @RequiresPermissions("core:tcpDeviceLocations:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtTcpDeviceLocations dtTcpDeviceLocations)
    {
        startPage();
        List<DtTcpDeviceLocations> list = dtTcpDeviceLocationsService.selectDtTcpDeviceLocationsList(dtTcpDeviceLocations);
        return getDataTable(list);
    }

    /**
     * 导出tcp上传轨迹数据列表
     */
    @RequiresPermissions("core:tcpDeviceLocations:export")
    @Log(title = "导出tcp上传轨迹数据", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtTcpDeviceLocations dtTcpDeviceLocations)
    {
        List<DtTcpDeviceLocations> list = dtTcpDeviceLocationsService.selectDtTcpDeviceLocationsList(dtTcpDeviceLocations);
        ExcelUtil<DtTcpDeviceLocations> util = new ExcelUtil<DtTcpDeviceLocations>(DtTcpDeviceLocations.class);
        return util.exportExcel(list, "tcp上传轨迹数据数据");
    }

    /**
     * 新增tcp上传轨迹数据
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存tcp上传轨迹数据
     */
    @RequiresPermissions("core:tcpDeviceLocations:add")
    @Log(title = "新增tcp上传轨迹数据", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtTcpDeviceLocations dtTcpDeviceLocations)
    {
        return toAjax(dtTcpDeviceLocationsService.insertDtTcpDeviceLocations(dtTcpDeviceLocations));
    }

    /**
     * 修改tcp上传轨迹数据
     */
    @RequiresPermissions("core:tcpDeviceLocations:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtTcpDeviceLocations dtTcpDeviceLocations = dtTcpDeviceLocationsService.selectDtTcpDeviceLocationsById(id);
        mmap.put("dtTcpDeviceLocations", dtTcpDeviceLocations);
        return prefix + "/edit";
    }

    /**
     * 修改保存tcp上传轨迹数据
     */
    @RequiresPermissions("core:tcpDeviceLocations:edit")
    @Log(title = "修改tcp上传轨迹数据", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtTcpDeviceLocations dtTcpDeviceLocations)
    {
        return toAjax(dtTcpDeviceLocationsService.updateDtTcpDeviceLocations(dtTcpDeviceLocations));
    }

    /**
     * 删除tcp上传轨迹数据
     */
    @RequiresPermissions("core:tcpDeviceLocations:remove")
    @Log(title = "删除tcp上传轨迹数据", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtTcpDeviceLocationsService.deleteDtTcpDeviceLocationsByIds(ids));
    }
}
