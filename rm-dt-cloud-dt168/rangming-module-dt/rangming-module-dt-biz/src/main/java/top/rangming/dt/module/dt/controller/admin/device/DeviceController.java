package top.rangming.dt.module.dt.controller.admin.device;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

import top.rangming.dt.framework.excel.core.util.ExcelUtils;

import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;
import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.dt.module.dt.controller.admin.device.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.device.DeviceDO;
import top.rangming.dt.module.dt.service.device.DeviceService;

@Tag(name = "管理后台 - 计时终端")
@RestController
@RequestMapping("/dt168/device")
@Validated
public class DeviceController {

    @Resource
    private DeviceService deviceService;

    @PostMapping("/create")
    @Operation(summary = "创建计时终端")
    @PreAuthorize("@ss.hasPermission('dt:device:create')")
    public CommonResult<Integer> createDevice(@Valid @RequestBody DeviceSaveReqVO createReqVO) {
        return success(deviceService.createDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新计时终端")
    @PreAuthorize("@ss.hasPermission('dt:device:update')")
    public CommonResult<Boolean> updateDevice(@Valid @RequestBody DeviceSaveReqVO updateReqVO) {
        deviceService.updateDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除计时终端")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:device:delete')")
    public CommonResult<Boolean> deleteDevice(@RequestParam("id") Integer id) {
        deviceService.deleteDevice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得计时终端")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('dt:device:query')")
    public CommonResult<DeviceRespVO> getDevice(@RequestParam("id") Integer id) {
        DeviceDO device = deviceService.getDevice(id);
        return success(BeanUtils.toBean(device, DeviceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得计时终端分页")
    @PreAuthorize("@ss.hasPermission('dt:device:query')")
    public CommonResult<PageResult<DeviceRespVO>> getDevicePage(@Valid DevicePageReqVO pageReqVO) {
        PageResult<DeviceDO> pageResult = deviceService.getDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DeviceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出计时终端 Excel")
    @PreAuthorize("@ss.hasPermission('dt:device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeviceExcel(@Valid DevicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DeviceDO> list = deviceService.getDevicePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "计时终端.xls", "数据", DeviceRespVO.class,
                        BeanUtils.toBean(list, DeviceRespVO.class));
    }

}