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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverDayRevenueDO;
import top.rangming.nrv.module.nrv.admin.service.stadDriver.StadDriverDayRevenueService;

@Tag(name = "管理后台 - 驾驶员日营收情况统计")
@RestController
@RequestMapping("/nrv/stad-driver-day-revenue")
@Validated
public class StadDriverDayRevenueController {

    @Resource
    private StadDriverDayRevenueService stadDriverDayRevenueService;

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员日营收情况统计")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-day-revenue:query')")
    @PermitAll
    public CommonResult<StadDriverDayRevenueRespVO> getStadDriverDayRevenue(
            @RequestParam("showDate") String showDate,
            @RequestParam("address") String address,
            @RequestParam("companyId") String companyId,
            @RequestParam("licenseId") String licenseId) {
        StadDriverDayRevenueDO stadDriverDayRevenue = stadDriverDayRevenueService.getStadDriverDayRevenue(showDate, address, companyId, licenseId);
        return success(BeanUtils.toBean(stadDriverDayRevenue, StadDriverDayRevenueRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员日营收情况统计分页")
    //    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-day-revenue:query')")
    @PermitAll
    public CommonResult<PageResult<StadDriverDayRevenueRespVO>> getStadDriverDayRevenuePage(@Valid StadDriverDayRevenuePageReqVO pageReqVO) {
        PageResult<StadDriverDayRevenueDO> pageResult = stadDriverDayRevenueService.getStadDriverDayRevenuePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadDriverDayRevenueRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员日营收情况统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-day-revenue:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadDriverDayRevenueExcel(@Valid StadDriverDayRevenuePageReqVO pageReqVO,
                                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadDriverDayRevenueDO> list = stadDriverDayRevenueService.getStadDriverDayRevenuePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员日营收情况统计.xls", "数据", StadDriverDayRevenueRespVO.class,
                BeanUtils.toBean(list, StadDriverDayRevenueRespVO.class));
    }
}
