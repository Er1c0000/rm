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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDayRevenueDO;
import top.rangming.nrv.module.nrv.admin.service.stadVehicle.StadVehicleDayRevenueService;

@Tag(name = "管理后台 - 车辆日营收情况统计")
@RestController
@RequestMapping("/nrv/stad-vehicle-day-revenue")
@Validated
public class StadVehicleDayRevenueController {

    @Resource
    private StadVehicleDayRevenueService stadVehicleDayRevenueService;

/*    @PostMapping("/create")
    @Operation(summary = "创建车辆日营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-day-revenue:create')")
    public CommonResult<String> createStadVehicleDayRevenue(@Valid @RequestBody StadVehicleDayRevenueSaveReqVO createReqVO) {
        return success(stadVehicleDayRevenueService.createStadVehicleDayRevenue(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆日营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-day-revenue:update')")
    public CommonResult<Boolean> updateStadVehicleDayRevenue(@Valid @RequestBody StadVehicleDayRevenueSaveReqVO updateReqVO) {
        stadVehicleDayRevenueService.updateStadVehicleDayRevenue(updateReqVO);
        return success(true);
    }*/

    @DeleteMapping("/delete")
    @Operation(summary = "删除车辆日营收情况统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-day-revenue:delete')")
    public CommonResult<Boolean> deleteStadVehicleDayRevenue(@RequestParam("id") String id) {
        stadVehicleDayRevenueService.deleteStadVehicleDayRevenue(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车辆日营收情况统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-day-revenue:query')")
    public CommonResult<StadVehicleDayRevenueRespVO> getStadVehicleDayRevenue(@RequestParam("id") String id) {
        StadVehicleDayRevenueDO stadVehicleDayRevenue = stadVehicleDayRevenueService.getStadVehicleDayRevenue(id);
        return success(BeanUtils.toBean(stadVehicleDayRevenue, StadVehicleDayRevenueRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车辆日营收情况统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-day-revenue:query')")
    @PermitAll
    public CommonResult<PageResult<StadVehicleDayRevenueRespVO>> getStadVehicleDayRevenuePage(@Valid StadVehicleDayRevenuePageReqVO pageReqVO) {
        PageResult<StadVehicleDayRevenueDO> pageResult = stadVehicleDayRevenueService.getStadVehicleDayRevenuePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadVehicleDayRevenueRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车辆日营收情况统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-day-revenue:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadVehicleDayRevenueExcel(@Valid StadVehicleDayRevenuePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadVehicleDayRevenueDO> list = stadVehicleDayRevenueService.getStadVehicleDayRevenuePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车辆日营收情况统计.xls", "数据", StadVehicleDayRevenueRespVO.class,
                        BeanUtils.toBean(list, StadVehicleDayRevenueRespVO.class));
    }

}