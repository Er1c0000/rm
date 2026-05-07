package top.rangming.nrv.module.nrv.admin.controller.admin.stad;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadCompanyRunStatisticsRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDailyReportRespVO;
import top.rangming.nrv.module.nrv.admin.service.stad.StadOperatePayDayService;
import top.rangming.nrv.module.nrv.admin.service.stadOperate.StadOperatePayMonthService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;

@Tag(name = "统计报表 - 日报月报年报")
@RestController
@RequestMapping("/nrv/stad/report/")
@Validated
@Slf4j
public class StadReportController {
    @Resource
    private StadOperatePayDayService stadOperatePayDayService;
    @Resource
    private StadOperatePayMonthService stadOperatePayMonthService;

    @PostMapping("/dailyReport")
    @Operation(summary = "获取日报统计")
//    @PreAuthorize("@ss.hasPermission('nrv/stad/orderSta/query')")
    @PermitAll
    public CommonResult<List<StadDailyReportRespVO>> getDailyReport(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
            @RequestParam("date") String date) {
        List<StadDailyReportRespVO> result = stadOperatePayDayService.getDailyReport(distractCodes, date);
        return CommonResult.success(result);
    }

    @PostMapping("/monthlyReport")
    @Operation(summary = "获取月报统计")
//    @PreAuthorize("@ss.hasPermission('nrv/stad/orderSta/query')")
    @PermitAll
    public CommonResult<List<StadDailyReportRespVO>> getMonthlyReport(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
            @RequestParam("date") String date) {
        List<StadDailyReportRespVO> result = stadOperatePayMonthService.getMonthlyReport(distractCodes, date);
        return CommonResult.success(result);
    }

    @PostMapping("/yearlyReport")
    @Operation(summary = "获取年报统计")
//    @PreAuthorize("@ss.hasPermission('nrv/stad/orderSta/query')")
    @PermitAll
    public CommonResult<List<StadDailyReportRespVO>> getYearlyReport(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
            @RequestParam("date") String date) {
        List<StadDailyReportRespVO> result = stadOperatePayMonthService.getYearlyReport(distractCodes, date);
        return CommonResult.success(result);
    }
}
