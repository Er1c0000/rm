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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleOrderSumMonthDO;
import top.rangming.nrv.module.nrv.admin.service.stadVehicle.StadVehicleOrderSumMonthService;

@Tag(name = "管理后台 - 车辆日均运营情况月报")
@RestController
@RequestMapping("/nrv/stad-vehicle-order-sum-month")
@Validated
public class StadVehicleOrderSumMonthController {

    @Resource
    private StadVehicleOrderSumMonthService stadVehicleOrderSumMonthService;

    @PostMapping("/create")
    @Operation(summary = "创建车辆日均运营情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-order-sum-month:create')")
    public CommonResult<Long> createStadVehicleOrderSumMonth(@Valid @RequestBody StadVehicleOrderSumMonthSaveReqVO createReqVO) {
        return success(stadVehicleOrderSumMonthService.createStadVehicleOrderSumMonth(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆日均运营情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-order-sum-month:update')")
    public CommonResult<Boolean> updateStadVehicleOrderSumMonth(@Valid @RequestBody StadVehicleOrderSumMonthSaveReqVO updateReqVO) {
        stadVehicleOrderSumMonthService.updateStadVehicleOrderSumMonth(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车辆日均运营情况月报")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-order-sum-month:delete')")
    public CommonResult<Boolean> deleteStadVehicleOrderSumMonth(@RequestParam("id") Long id) {
        stadVehicleOrderSumMonthService.deleteStadVehicleOrderSumMonth(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车辆日均运营情况月报")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-order-sum-month:query')")
    @PermitAll
    public CommonResult<StadVehicleOrderSumMonthRespVO> getStadVehicleOrderSumMonth(@RequestParam("id") Long id) {
        StadVehicleOrderSumMonthDO stadVehicleOrderSumMonth = stadVehicleOrderSumMonthService.getStadVehicleOrderSumMonth(id);
        return success(BeanUtils.toBean(stadVehicleOrderSumMonth, StadVehicleOrderSumMonthRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车辆日均运营情况月报分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-order-sum-month:query')")
    @PermitAll
    public CommonResult<PageResult<StadVehicleOrderSumMonthRespVO>> getStadVehicleOrderSumMonthPage(@Valid StadVehicleOrderSumMonthPageReqVO pageReqVO) {
        PageResult<StadVehicleOrderSumMonthDO> pageResult = stadVehicleOrderSumMonthService.getStadVehicleOrderSumMonthPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadVehicleOrderSumMonthRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车辆日均运营情况月报 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-order-sum-month:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadVehicleOrderSumMonthExcel(@Valid StadVehicleOrderSumMonthPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadVehicleOrderSumMonthDO> list = stadVehicleOrderSumMonthService.getStadVehicleOrderSumMonthPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车辆日均运营情况月报.xls", "数据", StadVehicleOrderSumMonthRespVO.class,
                        BeanUtils.toBean(list, StadVehicleOrderSumMonthRespVO.class));
    }

}