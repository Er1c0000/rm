package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;

import top.rangming.nrv.framework.common.pojo.CommonResult;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDriverRunRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadDriverRunService;

@Tag(name = "数据分析 - 驾驶员营运情况统计")
@RestController
@RequestMapping("/nrv/stad/operate")
@Validated
public class StadDriverRunController {

    @Resource
    private StadDriverRunService stadDriverRunService;

    @PostMapping("/driverData")
    @Operation(summary = "驾驶员营运情况统计")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-day-revenue:query')")
    @PermitAll
    public CommonResult<StadDriverRunRespVO> getStadDriverDayRevenue(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
            @RequestParam(value = "companyId", required = false) String companyId,
            @RequestParam(value = "allowType", required = false) Integer allowType,
            @RequestParam("dateType") Integer dateType) {
        StadDriverRunRespVO respVO = stadDriverRunService.getStadDriverDayRevenue(distractCodes, companyId, allowType, dateType);
        return success(respVO);
    }
}