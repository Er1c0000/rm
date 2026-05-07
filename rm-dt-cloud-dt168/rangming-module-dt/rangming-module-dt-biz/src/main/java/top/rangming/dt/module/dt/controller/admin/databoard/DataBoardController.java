package top.rangming.dt.module.dt.controller.admin.databoard;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.module.dt.controller.admin.databoard.dto.BoardRequestDTO;
import top.rangming.dt.module.dt.controller.admin.databoard.dto.DataBoardDTO;
import top.rangming.dt.module.dt.controller.admin.databoard.vo.DataBoardVO;
import top.rangming.dt.module.dt.service.databoard.IIdToCrad;
import top.rangming.dt.module.dt.util.Invoker;

import javax.annotation.security.PermitAll;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import static top.rangming.dt.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 数据看板")
@RestController
@RequestMapping("/dt168/databoard")
@Validated
@Slf4j
public class DataBoardController {

    @Autowired
    private IIdToCrad iIdToCrad;

    // 修改为包含时分秒的格式化器
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @PostMapping("/selectByTime")
    @ResponseBody
    @PermitAll
    //0的话就是使用自定义时间，需要传入起止时间。today=1, yesterday=2, thisWeek=3, lastWeek=4,thisMonth=5,lastMonth=6,thisYear=7,lastYear=8,累计=9
    public CommonResult<DataBoardVO> selectByTime(@RequestBody BoardRequestDTO boardRequestDTO) throws Exception {
        String startTime;
        String endTime;
        LocalDate today = LocalDate.now();

        switch (boardRequestDTO.getFlag()) {
            case 0: // 自定义时间：直接使用传入的起止时间（假设前端会传入包含时分秒的字符串）
                startTime = boardRequestDTO.getStart();
                endTime = boardRequestDTO.getEnd();
                break;
            case 1: // 今日：从00:00:00到23:59:59
                LocalDateTime todayStart = today.atStartOfDay(); // 00:00:00
                LocalDateTime todayEnd = today.atTime(23, 59, 59); // 23:59:59
                startTime = todayStart.format(DATETIME_FORMATTER);
                endTime = todayEnd.format(DATETIME_FORMATTER);
                break;
            case 2: // 昨日：从00:00:00到23:59:59
                LocalDate yesterday = today.minusDays(1);
                LocalDateTime yesterdayStart = yesterday.atStartOfDay();
                LocalDateTime yesterdayEnd = yesterday.atTime(23, 59, 59);
                startTime = yesterdayStart.format(DATETIME_FORMATTER);
                endTime = yesterdayEnd.format(DATETIME_FORMATTER);
                break;
            case 3: // 本周（周一00:00:00至今日23:59:59）
                LocalDateTime weekStart = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                        .atStartOfDay();
                LocalDateTime weekEnd = today.atTime(23, 59, 59);
                startTime = weekStart.format(DATETIME_FORMATTER);
                endTime = weekEnd.format(DATETIME_FORMATTER);
                break;
            case 4: // 上周（上周一00:00:00至上周日23:59:59）
                LocalDate lastMonday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).minusWeeks(1);
                LocalDate lastSunday = lastMonday.plusDays(6);
                LocalDateTime lastWeekStart = lastMonday.atStartOfDay();
                LocalDateTime lastWeekEnd = lastSunday.atTime(23, 59, 59);
                startTime = lastWeekStart.format(DATETIME_FORMATTER);
                endTime = lastWeekEnd.format(DATETIME_FORMATTER);
                break;
            case 5: // 本月（1号00:00:00至今日23:59:59）
                LocalDateTime monthStart = today.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
                LocalDateTime monthEnd = today.atTime(23, 59, 59);
                startTime = monthStart.format(DATETIME_FORMATTER);
                endTime = monthEnd.format(DATETIME_FORMATTER);
                break;
            case 6: // 上月（1号00:00:00至月末23:59:59）
                LocalDate lastMonth = today.minusMonths(1);
                LocalDateTime lastMonthStart = lastMonth.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
                LocalDateTime lastMonthEnd = lastMonth.with(TemporalAdjusters.lastDayOfMonth()).atTime(23, 59, 59);
                startTime = lastMonthStart.format(DATETIME_FORMATTER);
                endTime = lastMonthEnd.format(DATETIME_FORMATTER);
                break;
            case 7: // 本年（1月1号00:00:00至今日23:59:59）
                LocalDateTime yearStart = today.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay();
                LocalDateTime yearEnd = today.atTime(23, 59, 59);
                startTime = yearStart.format(DATETIME_FORMATTER);
                endTime = yearEnd.format(DATETIME_FORMATTER);
                break;
            case 8: // 去年（1月1号00:00:00至12月31号23:59:59）
                LocalDate lastYear = today.minusYears(1);
                LocalDateTime lastYearStart = lastYear.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay();
                LocalDateTime lastYearEnd = lastYear.with(TemporalAdjusters.lastDayOfYear()).atTime(23, 59, 59);
                startTime = lastYearStart.format(DATETIME_FORMATTER);
                endTime = lastYearEnd.format(DATETIME_FORMATTER);
                break;
            case 9: // 累计（全部时间：起始日为系统最早时间，结束日为今日23:59:59）
                startTime = "2000-01-01 00:00:00"; // 补充时分秒
                endTime = today.atTime(23, 59, 59).format(DATETIME_FORMATTER);
                break;
            default:
                throw new IllegalArgumentException("无效的flag值：" + boardRequestDTO.getFlag() + "，允许值为0-9");
        }
        List<Long> esEnterpriseIdList=iIdToCrad.getEsEnterpriseIdList(boardRequestDTO.getIds(),  boardRequestDTO.getDistrict());
        DataBoardDTO dataBoardDTO = new DataBoardDTO();
        dataBoardDTO.setStartTime(startTime);
        dataBoardDTO.setEndTime(endTime);
        dataBoardDTO.setEsEnterpriseId(esEnterpriseIdList);
        DataBoardVO dataBoardVO = Invoker.invokeDataBoard(dataBoardDTO);
        return success(dataBoardVO);
    }

}