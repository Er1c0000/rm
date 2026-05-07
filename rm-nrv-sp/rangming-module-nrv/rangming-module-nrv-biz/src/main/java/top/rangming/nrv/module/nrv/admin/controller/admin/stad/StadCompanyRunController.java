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

@Tag(name = "数据分析 - 企业运营分析")
@RestController
@RequestMapping("/nrv/stad/orderSta/")
@Validated
@Slf4j
public class StadCompanyRunController {
    @Resource
    private StadOperatePayDayService stadOperatePayDayService;
    @Resource
    private StadOperatePayMonthService stadOperatePayMonthService;


    @PostMapping("/companyData")
    @Operation(summary = "企业运营数据分析")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day:query')")
    @PermitAll
    public CommonResult<StadCompanyRunStatisticsRespVO> getStadOperatePayDay(
            @RequestParam(value = "distractCodes", required = false) String distractCodes,
            @RequestParam("dateType") String dateType,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "month", required = false) String month) {


        StadCompanyRunStatisticsRespVO result;
        String unifiedDate = null;
        if ("1".equals(dateType)) {
            // 日查询，直接使用date参数
            unifiedDate = date;
        } else {
            // 月查询，将month参数转换为日期范围格式
            if (month != null && !month.isEmpty()) {
                    YearMonth yearMonth = YearMonth.parse(month);
                    LocalDate firstDay = yearMonth.atDay(1);
                    LocalDate lastDay = yearMonth.atEndOfMonth();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    unifiedDate = firstDay.format(formatter) + " ~ " + lastDay.format(formatter);
            }
        }
        result = stadOperatePayDayService.getStadOperatePayDayStatistics(distractCodes, unifiedDate);

        return CommonResult.success(result);

    }

    @PostMapping("/companyWithOrder")
    @Operation(summary = "获取有订单企业列表")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day:query')")
    @PermitAll
    public CommonResult<List<HashMap<String, String>>> getStadCompanyWithOrder() {
        List<HashMap<String, String>> result = stadOperatePayDayService.getStadCompanyWithOrder();
        return CommonResult.success(result);

    }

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
}
