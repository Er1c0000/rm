package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;
import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

import top.rangming.nrv.framework.excel.core.util.ExcelUtils;

import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleMonthRevenueDO;
import top.rangming.nrv.module.nrv.admin.service.stadVehicle.StadVehicleMonthRevenueService;

@Tag(name = "管理后台 - 车辆月营收情况统计")
@RestController
@RequestMapping("/nrv/stad-vehicle-month-revenue")
@Validated
public class StadVehicleMonthRevenueController {

    @Resource
    private StadVehicleMonthRevenueService stadVehicleMonthRevenueService;

    @PostMapping("/create")
    @Operation(summary = "创建车辆月营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-month-revenue:create')")
    public CommonResult<String> createStadVehicleMonthRevenue(@Valid @RequestBody StadVehicleMonthRevenueSaveReqVO createReqVO) {
        return success(stadVehicleMonthRevenueService.createStadVehicleMonthRevenue(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆月营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-month-revenue:update')")
    public CommonResult<Boolean> updateStadVehicleMonthRevenue(@Valid @RequestBody StadVehicleMonthRevenueSaveReqVO updateReqVO) {
        stadVehicleMonthRevenueService.updateStadVehicleMonthRevenue(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车辆月营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-month-revenue:delete')")
    public CommonResult<Boolean> deleteStadVehicleMonthRevenue(
            @RequestParam("showDate") String showDate,
            @RequestParam("address") String address,
            @RequestParam("companyId") String companyId,
            @RequestParam("vehicleNo") String vehicleNo) {
        stadVehicleMonthRevenueService.deleteStadVehicleMonthRevenue(showDate, address, companyId, vehicleNo);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车辆月营收情况统计")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-month-revenue:query')")
    @PermitAll
    public CommonResult<StadVehicleMonthRevenueRespVO> getStadVehicleMonthRevenue(
            @RequestParam("showDate") String showDate,
            @RequestParam("address") String address,
            @RequestParam("companyId") String companyId,
            @RequestParam("vehicleNo") String vehicleNo) {
        StadVehicleMonthRevenueDO stadVehicleMonthRevenue = stadVehicleMonthRevenueService.getStadVehicleMonthRevenue(showDate, address, companyId, vehicleNo);
        return success(BeanUtils.toBean(stadVehicleMonthRevenue, StadVehicleMonthRevenueRespVO.class));
    }


    @GetMapping("/page")
    @Operation(summary = "获得车辆月营收情况统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-month-revenue:query')")
    @PermitAll
    public CommonResult<PageResult<StadVehicleMonthRevenueRespVO>> getStadVehicleMonthRevenuePage(@Valid StadVehicleMonthRevenuePageReqVO pageReqVO) {
        PageResult<StadVehicleMonthRevenueDO> pageResult = stadVehicleMonthRevenueService.getStadVehicleMonthRevenuePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadVehicleMonthRevenueRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车辆月营收情况统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-month-revenue:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadVehicleMonthRevenueExcel(@Valid StadVehicleMonthRevenuePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadVehicleMonthRevenueDO> list = stadVehicleMonthRevenueService.getStadVehicleMonthRevenuePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车辆月营收情况统计.xls", "数据", StadVehicleMonthRevenueRespVO.class,
                        BeanUtils.toBean(list, StadVehicleMonthRevenueRespVO.class));
    }

}