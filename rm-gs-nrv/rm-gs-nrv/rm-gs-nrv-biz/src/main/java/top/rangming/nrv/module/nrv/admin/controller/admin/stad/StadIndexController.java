package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOrderRunRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOrderRunRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadIndexService;
import top.rangming.nrv.module.nrv.admin.service.stad.StadOrderRunService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;

import java.util.List;
import java.util.Map;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "数据分析 - 首页数据")
@RestController
@RequestMapping("/nrv/stad/index")
@Validated
public class StadIndexController {
    @Resource
    private StadIndexService stadIndexService;

    @GetMapping("/heatMap/dep")
    @Operation(summary = "获得起点热力图")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-Order-day-revenue:query')")
    @PermitAll
    public CommonResult<List<Map<String, Object>>> getDepHeatMap(
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateType") String dateType) {
        List<Map<String, Object>> respVO = stadIndexService.getDepHeatMap(date,dateType);
        return success(respVO);
    }

    @GetMapping("/heatMap/dest")
    @Operation(summary = "获得终点热力图")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-Order-day-revenue:query')")
    @PermitAll
    public CommonResult<List<Map<String, Object>>> getDestHeatMap(
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateType") String dateType) {
        List<Map<String, Object>> respVO = stadIndexService.getDestHeatMap(date,dateType);
        return success(respVO);
    }

}