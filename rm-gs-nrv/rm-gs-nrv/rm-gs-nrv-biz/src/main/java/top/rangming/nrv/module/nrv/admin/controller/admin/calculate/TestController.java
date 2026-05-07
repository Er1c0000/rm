package top.rangming.nrv.module.nrv.admin.controller.admin.calculate;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;

import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.nrv.admin.service.calculate.CalculateStadService;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "测试")
@RestController
@RequestMapping("/nrv/test")
@Validated
public class TestController {

    @Resource
    private CalculateStadService calculateStadService;

    @PostMapping("/driverInfoStad")
    @Operation(summary = "生成从业人员基础数据统计")
//    @PreAuthorize("@ss.hasPermission('base:company-info:create')")
    @PermitAll
    public CommonResult<Integer> driverInfoStad() {
        return success(calculateStadService.calculateDriverInfoStatistics());
    }

    @PostMapping("/vehicleInfoStad")
    @Operation(summary = "生成从业人员基础数据统计")
//    @PreAuthorize("@ss.hasPermission('base:company-info:create')")
    @PermitAll
    public CommonResult<Integer> vehicleInfoStad() {
        return success(calculateStadService.calculateVehicleInfoStatistics());
    }

    @PostMapping("/companyRunStad")
    @Operation(summary = "生成企业营运数据统计")
    @PermitAll
    public CommonResult<Integer> companyRunStad() {
        return success(calculateStadService.calculateCompanyRunStatistics());
    }

    @PostMapping("/vehicleRunDayStad")
    @Operation(summary = "生成车辆日营运数据统计")
    @PermitAll
    public CommonResult<Integer> vehicleRunDayStad() {
        return success(calculateStadService.calculateVehicleRunDayStatistics());
    }

    @PostMapping("/vehicleRunMonthStad")
    @Operation(summary = "生成车辆月营运数据统计")
    @PermitAll
    public CommonResult<Integer> vehicleRunMonthStad() {
        return success(calculateStadService.calculateVehicleRunMonthStatistics());
    }

    @PostMapping("/driverRunDayStad")
    @Operation(summary = "生成驾驶员日营运数据统计")
    @PermitAll
    public CommonResult<Integer> driverRunDayStad() {
        return success(calculateStadService.calculateDriverRunDayStatistics());
    }

    @PostMapping("/driverRunMonthStad")
    @Operation(summary = "生成驾驶员月营运数据统计")
    @PermitAll
    public CommonResult<Integer> driverRunMonthStad() {
        return success(calculateStadService.calculateDriverRunMonthStatistics());
    }

    @PostMapping("/orderRunDayStad")
    @Operation(summary = "生成订单日营运数据统计")
    @PermitAll
    public CommonResult<Integer> orderRunDayStad() {
        return success(calculateStadService.calculateOrderRunDayStatistics());
    }

    @PostMapping("/orderRunMonthStad")
    @Operation(summary = "生成订单月营运数据统计")
    @PermitAll
    public CommonResult<Integer> orderRunMonthStad() {
        return success(calculateStadService.calculateOrderRunMonthStatistics());
    }

    @PostMapping("/operateDistributionDayStad")
    @Operation(summary = "生成营运数据日分布统计")
    @PermitAll
    public CommonResult<Integer> operateDistributionDayStad() {
        return success(calculateStadService.calculateOperateDistributionDayStatistics());
    }

    @PostMapping("/operateDistributionMonthStad")
    @Operation(summary = "生成营运数据月分布统计")
    @PermitAll
    public CommonResult<Integer> operateDistributionMonthStad() {
        return success(calculateStadService.calculateOperateDistributionMonthStatistics());
    }

    @PostMapping("/driverRevenueStad")
    @Operation(summary = "生成驾驶员营收统计")
    @PermitAll
    public CommonResult<Integer> driverRevenueStad() {
        return success(calculateStadService.calculateDriverRevenueStatistics());
    }

    @PostMapping("/vehicleRevenueStad")
    @Operation(summary = "生成车辆营收统计")
    @PermitAll
    public CommonResult<Integer> vehicleRevenueStad() {
        return success(calculateStadService.calculateVehicleRevenueStatistics());
    }


}