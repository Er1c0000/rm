package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOperateDistributionRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadMonthlyOperateDistributionService;
import top.rangming.nrv.module.nrv.admin.service.stad.StadOperateDistributionService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;

import java.util.List;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "数据分析 - 营运数据分布统计")
@RestController
@RequestMapping("/nrv/stad/operate")
@Validated
public class StadOperateDistributionController {
    @Resource
    private StadOperateDistributionService stadOperateDistributionService;
    @Resource
    private StadMonthlyOperateDistributionService stadMonthlyOperateDistributionService;

    @GetMapping("/operateDistribution")
    @Operation(summary = "营运数据分布统计")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-Order-day-revenue:query')")
    @PermitAll
    public CommonResult<List<StadOperateDistributionRespVO>> getOperateDistribution(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
            @RequestParam(value = "companyId", required = false) String companyId,
            @RequestParam(value = "allowType", required = false) Integer allowType,
            @RequestParam("dateType") Integer dateType) {
        // dateType 1: 按天查询, 2: 按月查询
        List<StadOperateDistributionRespVO> respVOList;
        if (dateType == 1) {
            // 按天查询
            respVOList = stadOperateDistributionService.getOperateDistributionData(distractCodes, companyId, allowType);
        } else if (dateType == 2) {
            // 按月查询
            respVOList = stadMonthlyOperateDistributionService.getMonthlyOperateDistributionData(distractCodes, companyId, allowType);
        } else {
            respVOList = stadOperateDistributionService.getOperateDistributionData(distractCodes, companyId, allowType);
        }

        return success(respVOList);
    }

}
