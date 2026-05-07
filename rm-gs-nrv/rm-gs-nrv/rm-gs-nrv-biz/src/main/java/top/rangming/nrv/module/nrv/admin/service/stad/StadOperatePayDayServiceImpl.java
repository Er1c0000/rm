package top.rangming.nrv.module.nrv.admin.service.stad;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadCompanyRunStatisticsRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDailyReportRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadOperatePayDayMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stadOrder.StadOrderOperateMapper;

/**
 * 支付日表以天，域和企业为维度统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
@Slf4j
public class StadOperatePayDayServiceImpl implements StadOperatePayDayService {

    @Resource
    private StadOperatePayDayMapper stadOperatePayDayMapper;
    @Resource
    private StadOrderOperateMapper stadOrderOperateMapper;

    @Override

    public StadCompanyRunStatisticsRespVO getStadOperatePayDayStatistics(String distractCodes, String date) {
        StadCompanyRunStatisticsRespVO result = new StadCompanyRunStatisticsRespVO();

        // 解析日期范围，解析日期范围字符串 "2025-08-24 ~ 2025-09-22"，返回数据库格式的日期范围 [开始日期, 结束日期]，格式为 yyyyMMdd
        List<String> dateRange = parseDateRange(date);
        if (dateRange.isEmpty()) {
            log.info("日期范围为空, 设置默认日期为近一个月");
            dateRange = getLastMonthDateRange();
        }

        // 查询指定地区和日期范围的数据
        List<StadOperatePayDayDO> dataList = stadOperatePayDayMapper.selectByDistrictAndDateRange(distractCodes, dateRange);
        // 按公司分组数据，过滤掉 companyName 为 null 的记录
        Map<String, List<StadOperatePayDayDO>> companyDataMap = dataList.stream()
                .filter(item -> item.getCompanyName() != null) // 过滤掉 companyName 为 null 的记录
                .collect(Collectors.groupingBy(StadOperatePayDayDO::getCompanyName));


        // 构造营收数据
        List<StadCompanyRunStatisticsRespVO.ChartData> factPriceData = new ArrayList<>();
        List<StadCompanyRunStatisticsRespVO.ChartData> avgData = new ArrayList<>();
        List<StadCompanyRunStatisticsRespVO.ChartData> orderData = new ArrayList<>();

        for (Map.Entry<String, List<StadOperatePayDayDO>> entry : companyDataMap.entrySet()) {
            String companyName = entry.getKey();
            List<StadOperatePayDayDO> companyDataList = entry.getValue();

            // 按日期排序
            companyDataList.sort(Comparator.comparing(StadOperatePayDayDO::getShowDate));

            // 构造营收数据
            StadCompanyRunStatisticsRespVO.ChartData factPriceChart = new StadCompanyRunStatisticsRespVO.ChartData();
            factPriceChart.setName(companyName);
            factPriceChart.setType("line");
            List<String> factPriceValues = companyDataList.stream()
                    .map(item -> item.getAllFactPrice() != null ? String.valueOf(item.getAllFactPrice()) : "0")
                    .collect(Collectors.toList());
            factPriceChart.setData(factPriceValues);
            factPriceData.add(factPriceChart);

            // 构造订单数据
            StadCompanyRunStatisticsRespVO.ChartData orderChart = new StadCompanyRunStatisticsRespVO.ChartData();
            orderChart.setName(companyName);
            orderChart.setType("line");
            List<String> orderValues = companyDataList.stream()
                    .map(item -> item.getAllOrderCount() != null ? String.valueOf(item.getAllOrderCount()) : "0")
                    .collect(Collectors.toList());
            orderChart.setData(orderValues);
            orderData.add(orderChart);

            // 构造平均数据（营收总额/订单数）
            StadCompanyRunStatisticsRespVO.ChartData avgChart = new StadCompanyRunStatisticsRespVO.ChartData();
            avgChart.setName(companyName);
            avgChart.setType("line");
            List<String> avgValues = companyDataList.stream()
                    .map(item -> {
                        if (item.getAllOrderCount() != null && item.getAllOrderCount() > 0 && item.getAllFactPrice() != null) {
                            double avg = item.getAllFactPrice() / item.getAllOrderCount();
                            return String.format("%.2f", avg);
                        }
                        return "0";
                    })
                    .collect(Collectors.toList());
            avgChart.setData(avgValues);
            avgData.add(avgChart);
        }

        // 设置x轴数据
        if (!dataList.isEmpty()) {
            List<String> xData = dataList.stream()
                    .map(StadOperatePayDayDO::getShowDate)
                    .distinct()
                    .sorted()
                    .map(this::formatDateForDisplay)
                    .collect(Collectors.toList());
            result.setXData(xData);
        }

        result.setFactPriceData(factPriceData);
        result.setAvgData(avgData);
        result.setOrderData(orderData);

        return result;
    }

    /**
     * 获取有订单企业列表
     */
    @Override
    public List<HashMap<String, String>> getStadCompanyWithOrder() {
        return stadOrderOperateMapper.getCompanyIdWithOrder();
    }

    @Override
    public List<StadDailyReportRespVO> getDailyReport(String distractCodes, String date) {
        return stadOperatePayDayMapper.selectDailyReport(distractCodes, date);
    }

    private List<String> getLastMonthDateRange() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 计算上一个月的日期
        LocalDate lastMonthDate = currentDate.minusMonths(1);
        // 格式化日期为字符串
        String lastMonthStr = lastMonthDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 格式化当前日期为字符串
        String currentMonthStr = currentDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 返回日期范围
        return Arrays.asList(lastMonthStr, currentMonthStr);
    }

    /**
     * 解析日期范围字符串 "2025-08-24 ~ 2025-09-22"
     * 返回数据库格式的日期范围 [开始日期, 结束日期]，格式为 yyyyMMdd
     */
    private List<String> parseDateRange(String dateRangeStr) {
        List<String> dateList = new ArrayList<>();
        if (dateRangeStr == null || dateRangeStr.isEmpty()) {
            return dateList;
        }

        try {
            String[] dates = dateRangeStr.split(" ~ ");
            if (dates.length != 2) {
                return dateList;
            }

            SimpleDateFormat inputSdf = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat dbSdf = new SimpleDateFormat("yyyyMMdd");
            Date startDate = inputSdf.parse(dates[0]);
            Date endDate = inputSdf.parse(dates[1]);
            
            // 转换为数据库格式
            String dbStartDate = dbSdf.format(startDate);
            String dbEndDate = dbSdf.format(endDate);
            
            dateList.add(dbStartDate);
            dateList.add(dbEndDate);
        } catch (Exception e) {
            // 解析失败，返回空列表
        }

        return dateList;
    }

    /**
     * 将数据库中的日期格式（如20250731）转换为显示格式（如2025-07-31）
     */
    private String formatDateForDisplay(Long dbDate) {
        if (dbDate == null) {
            return "";
        }
        
        try {
            String dateStr = String.valueOf(dbDate);
            if (dateStr.length() == 8) {
                // 格式为 yyyyMMdd
                return dateStr.substring(0, 4) + "-" + dateStr.substring(4, 6) + "-" + dateStr.substring(6, 8);
            }
        } catch (Exception e) {
            // 格式不正确，返回原值
        }
        
        return String.valueOf(dbDate);
    }
}
