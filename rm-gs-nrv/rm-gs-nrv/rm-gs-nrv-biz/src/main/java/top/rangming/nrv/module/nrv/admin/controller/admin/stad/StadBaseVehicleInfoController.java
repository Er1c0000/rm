package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;

import top.rangming.nrv.framework.common.pojo.CommonResult;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadBaseVehicleInfoRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadBaseVehicleInfoService;

@Tag(name = "数据分析 - 营运车辆分析")
@RestController
@RequestMapping("/nrv/stad/stadBaseVehicleInfoSta")
@Validated
public class StadBaseVehicleInfoController {

    @Resource
    private StadBaseVehicleInfoService stadBaseVehicleInfoService;

    @PostMapping("/getVehicleData")
    @Operation(summary = "营运车辆数据分析")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-base-vehicle-info:query')")
    @PermitAll
    public CommonResult<StadBaseVehicleInfoRespVO> getStadBaseVehicleInfo(
            @RequestParam(required = false) Integer allowType,
            @RequestParam(required = false) String distractCodes) {
        StadBaseVehicleInfoRespVO result = stadBaseVehicleInfoService.getVehicleStatistics(allowType, distractCodes);
        return success(result);
    }



}