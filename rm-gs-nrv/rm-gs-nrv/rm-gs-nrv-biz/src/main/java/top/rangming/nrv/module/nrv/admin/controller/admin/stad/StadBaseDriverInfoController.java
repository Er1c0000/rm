package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadBaseDriverInfoRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadBaseDriverInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "数据分析 - 从业人员分析")
@RestController
@RequestMapping("/nrv/stad/driverSta")
@Validated
public class StadBaseDriverInfoController {
    @Resource
    private StadBaseDriverInfoService stadBaseDriverInfoService;

    @PostMapping("/loadDriverData")
    @Operation(summary = "从业人员数据分析")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-base-driver-info:query')")
    @PermitAll
    public CommonResult<StadBaseDriverInfoRespVO> getStadBaseDriverInfo(
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) String address) {
        StadBaseDriverInfoRespVO result = stadBaseDriverInfoService.getDriverStatistics(type, address);
        return success(result);
    }

}