package top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderDistributionDO;
import top.rangming.nrv.module.nrv.admin.service.stadOrder.StadOrderDistributionService;

@Tag(name = "管理后台 - 订单和时长维度统计")
@RestController
@RequestMapping("/nrv/stad-order-distribution")
@Validated
public class StadOrderDistributionController {

    @Resource
    private StadOrderDistributionService stadOrderDistributionService;

    @PostMapping("/create")
    @Operation(summary = "创建订单和时长维度统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-distribution:create')")
    public CommonResult<Integer> createStadOrderDistribution(@Valid @RequestBody StadOrderDistributionSaveReqVO createReqVO) {
        return success(stadOrderDistributionService.createStadOrderDistribution(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新订单和时长维度统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-distribution:update')")
    public CommonResult<Boolean> updateStadOrderDistribution(@Valid @RequestBody StadOrderDistributionSaveReqVO updateReqVO) {
        stadOrderDistributionService.updateStadOrderDistribution(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除订单和时长维度统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-distribution:delete')")
    public CommonResult<Boolean> deleteStadOrderDistribution(@RequestParam("id") Integer id) {
        stadOrderDistributionService.deleteStadOrderDistribution(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得订单和时长维度统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-order-distribution:query')")
    @PermitAll
    public CommonResult<StadOrderDistributionRespVO> getStadOrderDistribution(@RequestParam("id") Integer id) {
        StadOrderDistributionDO stadOrderDistribution = stadOrderDistributionService.getStadOrderDistribution(id);
        return success(BeanUtils.toBean(stadOrderDistribution, StadOrderDistributionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得订单和时长维度统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-order-distribution:query')")
    @PermitAll
    public CommonResult<PageResult<StadOrderDistributionRespVO>> getStadOrderDistributionPage(@Valid StadOrderDistributionPageReqVO pageReqVO) {
        PageResult<StadOrderDistributionDO> pageResult = stadOrderDistributionService.getStadOrderDistributionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadOrderDistributionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出订单和时长维度统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-distribution:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadOrderDistributionExcel(@Valid StadOrderDistributionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadOrderDistributionDO> list = stadOrderDistributionService.getStadOrderDistributionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "订单和时长维度统计.xls", "数据", StadOrderDistributionRespVO.class,
                        BeanUtils.toBean(list, StadOrderDistributionRespVO.class));
    }

}