package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverMonthRevenueDO;
import top.rangming.nrv.module.nrv.admin.service.stadDriver.StadDriverMonthRevenueService;

@Tag(name = "管理后台 - 驾驶员月营收情况统计")
@RestController
@RequestMapping("/nrv/stad-driver-month-revenue")
@Validated
public class StadDriverMonthRevenueController {

    @Resource
    private StadDriverMonthRevenueService stadDriverMonthRevenueService;

    @PostMapping("/create")
    @Operation(summary = "创建驾驶员月营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-month-revenue:create')")
    public CommonResult<String> createStadDriverMonthRevenue(@Valid @RequestBody StadDriverMonthRevenueSaveReqVO createReqVO) {
        return success(stadDriverMonthRevenueService.createStadDriverMonthRevenue(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾驶员月营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-month-revenue:update')")
    public CommonResult<Boolean> updateStadDriverMonthRevenue(@Valid @RequestBody StadDriverMonthRevenueSaveReqVO updateReqVO) {
        stadDriverMonthRevenueService.updateStadDriverMonthRevenue(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾驶员月营收情况统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-month-revenue:delete')")
    public CommonResult<Boolean> deleteStadDriverMonthRevenue(
            @RequestParam("showDate") String showDate,
            @RequestParam("address") String address,
            @RequestParam("companyId") String companyId,
            @RequestParam("licenseId") String licenseId) {
        stadDriverMonthRevenueService.deleteStadDriverMonthRevenue(showDate, address, companyId, licenseId);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员月营收情况统计")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-month-revenue:query')")
    @PermitAll
    public CommonResult<StadDriverMonthRevenueRespVO> getStadDriverMonthRevenue(
            @RequestParam("showDate") String showDate,
            @RequestParam("address") String address,
            @RequestParam("companyId") String companyId,
            @RequestParam("licenseId") String licenseId) {
        StadDriverMonthRevenueDO stadDriverMonthRevenue = stadDriverMonthRevenueService.getStadDriverMonthRevenue(showDate, address, companyId, licenseId);
        return success(BeanUtils.toBean(stadDriverMonthRevenue, StadDriverMonthRevenueRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员月营收情况统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-month-revenue:query')")
    @PermitAll
    public CommonResult<PageResult<StadDriverMonthRevenueRespVO>> getStadDriverMonthRevenuePage(@Valid StadDriverMonthRevenuePageReqVO pageReqVO) {
        PageResult<StadDriverMonthRevenueDO> pageResult = stadDriverMonthRevenueService.getStadDriverMonthRevenuePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadDriverMonthRevenueRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员月营收情况统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-month-revenue:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadDriverMonthRevenueExcel(@Valid StadDriverMonthRevenuePageReqVO pageReqVO,
                                                  HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadDriverMonthRevenueDO> list = stadDriverMonthRevenueService.getStadDriverMonthRevenuePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员月营收情况统计.xls", "数据", StadDriverMonthRevenueRespVO.class,
                BeanUtils.toBean(list, StadDriverMonthRevenueRespVO.class));
    }
}
