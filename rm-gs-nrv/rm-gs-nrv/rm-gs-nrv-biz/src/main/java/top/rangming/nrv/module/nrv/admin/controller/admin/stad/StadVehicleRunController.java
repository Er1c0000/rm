package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;

import top.rangming.nrv.framework.common.pojo.CommonResult;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadVehicleRunRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadVehicleRunService;

@Tag(name = "数据分析 - 车辆营运情况统计")
@RestController
@RequestMapping("/nrv/stad/operate")
@Validated
public class StadVehicleRunController {

    @Resource
    private StadVehicleRunService stadVehicleRunService;

    @PostMapping("/vehicleData")
    @Operation(summary = "车辆营运情况统计")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-day-revenue:query')")
    @PermitAll
    public CommonResult<StadVehicleRunRespVO> getStadVehicleDayRevenue(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
                @RequestParam(value = "companyId", required = false) String companyId,
            @RequestParam(value = "allowType", required = false) Integer allowType,
            @RequestParam("dateType") Integer dateType) {
        StadVehicleRunRespVO respVO = stadVehicleRunService.getStadVehicleDayRevenue(distractCodes, companyId, allowType, dateType);
        return success(respVO);
    }
}