package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOrderRunRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadOrderRunService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;

import java.util.List;
import java.util.Map;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "数据分析 - 订单运营情况统计")
@RestController
@RequestMapping("/nrv/stad/operate")
@Validated
public class StadOrderRunController {
    @Resource
    private StadOrderRunService stadOrderRunService;

    @PostMapping("/orderData")
    @Operation(summary = "获得订单运营情况统计")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-Order-day-revenue:query')")
    @PermitAll
    public CommonResult<StadOrderRunRespVO> getStadOrderRunData(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
            @RequestParam(value = "companyId", required = false) String companyId,
            @RequestParam(value = "allowType", required = false) Integer allowType,
            @RequestParam("dateType") Integer dateType) {
        StadOrderRunRespVO respVO = stadOrderRunService.getStadOrderRunData(distractCodes, companyId, allowType, dateType);
        return success(respVO);
    }

    @GetMapping("/orderRank")
    @Operation(summary = "获得企业日订单排名")
//    @PreAuthorize("@ss.hasPermission('nrv:stad:operate:query')")
    @PermitAll
    public CommonResult<List<Map<String, Object>>> getStadOrderRunRank() {
        return success(stadOrderRunService.getStadOrderRunRank());
    }

    @GetMapping("/lastDay")
    @Operation(summary = "分时订单量24h")
//    @PreAuthorize("@ss.hasPermission('nrv:stad:operate:query')")
    @PermitAll
    public CommonResult<Map<String, Object>> getStadOrderLastDay() {
        return success(stadOrderRunService.getStadOrderLastDay());
    }

    @GetMapping("/lastWeek")
    @Operation(summary = "分时订单量近一周")
//    @PreAuthorize("@ss.hasPermission('nrv:stad:operate:query')")
    @PermitAll
    public CommonResult<Map<String, Object>> getStadOrderLastWeek() {
        return success(stadOrderRunService.getStadOrderLastWeek());
    }

    @GetMapping("/lastMonth")
    @Operation(summary = "分时订单量近一月")
//    @PreAuthorize("@ss.hasPermission('nrv:stad:operate:query')")
    @PermitAll
    public CommonResult<Map<String, Object>> getStadOrderLastMonth() {
        return success(stadOrderRunService.getStadOrderLastMonth());
    }

}
