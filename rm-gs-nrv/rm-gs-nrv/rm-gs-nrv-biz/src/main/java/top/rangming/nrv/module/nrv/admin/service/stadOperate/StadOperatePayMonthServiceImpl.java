package top.rangming.nrv.module.nrv.admin.service.stadOperate;// ... existing code ...

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadCompanyRunStatisticsRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDailyReportRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stadOperate.StadOperatePayMonthMapper;
import top.rangming.nrv.module.nrv.admin.service.stadOperate.StadOperatePayMonthService;

import javax.annotation.Resource;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 城市支付订单月数据统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadOperatePayMonthServiceImpl implements StadOperatePayMonthService {

    @Resource
    private StadOperatePayMonthMapper stadOperatePayMonthMapper;

    @Override
    public StadCompanyRunStatisticsRespVO getStadOperatePayDayStatistics(String distractCodes, String month) {
        // 参数校验
        if (month == null || !month.matches("\\d{4}-\\d{2}")) {
            throw new IllegalArgumentException("月份格式不正确，请使用'yyyy-MM'格式，如'2025-08'");
        }

        // 解析月份参数
        YearMonth yearMonth = YearMonth.parse(month, DateTimeFormatter.ofPattern("yyyy-MM"));

        // 构建日期范围 - 对于月份查询，我们只需要单个月份字符串
        List<String> dateRange = new ArrayList<>();
        dateRange.add(month);

        // 调用Mapper查询数据
        List<StadOperatePayDayDO> monthDataList = stadOperatePayMonthMapper.selectByDistrictAndDateRange(distractCodes, dateRange);

        // 构建返回结果
        StadCompanyRunStatisticsRespVO result = new StadCompanyRunStatisticsRespVO();

        // 设置x轴数据（月份）
        List<String> xData = new ArrayList<>();
        xData.add(month);
        result.setXData(xData);

        // 按公司名称分组统计数据，处理companyName为null的情况
        Map<String, List<StadOperatePayDayDO>> companyDataMap = monthDataList.stream()
                .collect(Collectors.groupingBy(stadOperatePayDayDO ->
                        stadOperatePayDayDO.getCompanyName() != null ? stadOperatePayDayDO.getCompanyName() : "未知公司"));

        // 构建营收数据
        List<StadCompanyRunStatisticsRespVO.ChartData> factPriceData = new ArrayList<>();
        companyDataMap.forEach((companyName, dataList) -> {
            StadCompanyRunStatisticsRespVO.ChartData chartData = new StadCompanyRunStatisticsRespVO.ChartData();
            chartData.setName(companyName);
            chartData.setType("line");

            List<String> data = new ArrayList<>();
            // 计算该公司该月份的总营收
            double totalRevenue = dataList.stream()
                    .mapToDouble(StadOperatePayDayDO::getAllFactPrice)
                    .sum();
            data.add(String.valueOf(totalRevenue));
            chartData.setData(data);

            factPriceData.add(chartData);
        });
        result.setFactPriceData(factPriceData);

        // 构建订单数据
        List<StadCompanyRunStatisticsRespVO.ChartData> orderData = new ArrayList<>();
        companyDataMap.forEach((companyName, dataList) -> {
            StadCompanyRunStatisticsRespVO.ChartData chartData = new StadCompanyRunStatisticsRespVO.ChartData();
            chartData.setName(companyName);
            chartData.setType("line");

            List<String> data = new ArrayList<>();
            // 计算该公司该月份的总订单数
            int totalOrders = dataList.stream()
                    .mapToInt(StadOperatePayDayDO::getAllOrderCount)
                    .sum();
            data.add(String.valueOf(totalOrders));
            chartData.setData(data);

            orderData.add(chartData);
        });
        result.setOrderData(orderData);

        // 构建平均数据（可以根据实际需求调整，这里以平均订单金额为例）
        List<StadCompanyRunStatisticsRespVO.ChartData> avgData = new ArrayList<>();
        companyDataMap.forEach((companyName, dataList) -> {
            StadCompanyRunStatisticsRespVO.ChartData chartData = new StadCompanyRunStatisticsRespVO.ChartData();
            chartData.setName(companyName);
            chartData.setType("line");

            List<String> data = new ArrayList<>();
            // 计算平均订单金额
            double totalRevenue = dataList.stream().mapToDouble(StadOperatePayDayDO::getAllFactPrice).sum();
            int totalOrders = dataList.stream().mapToInt(StadOperatePayDayDO::getAllOrderCount).sum();
            double avgOrderPrice = totalOrders > 0 ? totalRevenue / totalOrders : 0;
            data.add(String.format("%.2f", avgOrderPrice));
            chartData.setData(data);

            avgData.add(chartData);
        });
        result.setAvgData(avgData);

        return result;
    }

    @Override
    public List<StadDailyReportRespVO> getMonthlyReport(String distractCodes, String date) {
        return stadOperatePayMonthMapper.selectMonthlyReport(distractCodes, date);
    }

    @Override
    public List<StadDailyReportRespVO> getYearlyReport(String distractCodes, String date) {
        return stadOperatePayMonthMapper.selectYearlyReport(distractCodes, date);
    }
}