package top.rangming.nrv.module.nrv.admin.service.stad;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.text.SimpleDateFormat;
import java.util.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDriverRunRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadVehicleRunRespVO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadVehicleRunDayMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadVehicleRunMonthMapper;

/**
 * 车辆日营收情况统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadVehicleRunServiceImpl implements StadVehicleRunService {

    @Resource
    private StadVehicleRunDayMapper stadVehicleRunDayMapper;
    @Resource
    private StadVehicleRunMonthMapper stadVehicleRunMonthMapper;

    @Override
    public StadVehicleRunRespVO getStadVehicleDayRevenue(
            String distractCodes, String companyId, Integer allowType, Integer dateType) {
        // 根据dateType调用不同的查询方法
        if (dateType == 1) {
            // 按日查询
            return getStadVehicleDayRevenueData(distractCodes, companyId, allowType);
        } else if (dateType == 2) {
            // 按月查询
            return getStadVehicleMonthRevenueData(distractCodes, companyId, allowType);
        } else {
            // 默认按日查询
            return getStadVehicleDayRevenueData(distractCodes, companyId, allowType);
        }
    }

    /**
     * 获取日营收数据
     */
    private StadVehicleRunRespVO getStadVehicleDayRevenueData(String distractCodes, String companyId, Integer allowType) {
        // 生成当前月份和上个月份的表名
        String currentMonthTable = generateCurrentMonthTableName();
        String previousMonthTable = generatePreviousMonthTableName();

        // 构建查询条件，使用新的查询方法查询两张表
        List<Map<String, Object>> dataListDay = stadVehicleRunDayMapper.selectByDistractCodeAndCompanyIdAndAllowType(
                distractCodes, companyId, allowType, currentMonthTable, previousMonthTable);

        // 处理数据并生成图表数据
        StadVehicleRunRespVO respVO = new StadVehicleRunRespVO();
        List<String> xData = new ArrayList<>();

        // 创建日期到数据的映射，便于快速查找
        Map<String, Map<String, Object>> dateDataMap = new HashMap<>();
        for (Map<String, Object> data : dataListDay) {
            String date = data.get("date") != null ? data.get("date").toString() : "";
            if (!date.isEmpty()) {
                dateDataMap.put(date, data);
            }
        }

        // 生成近30天的日期序列
        List<String> last30Days = generateLast30Days();
        xData.addAll(last30Days);
        respVO.setXData(xData);

        // 创建金额数据
        List<StadVehicleRunRespVO.ChartData> factPriceData = new ArrayList<>();
        StadVehicleRunRespVO.ChartData priceData = new StadVehicleRunRespVO.ChartData();
        priceData.setName("金额（元）");
        priceData.setType("bar");
        priceData.setData(new ArrayList<>());

        // 创建订单数据
        List<StadVehicleRunRespVO.ChartData> orderData = new ArrayList<>();
        StadVehicleRunRespVO.ChartData orderDataItem = new StadVehicleRunRespVO.ChartData();
        orderDataItem.setName("数量（单）");
        orderDataItem.setType("bar");
        orderDataItem.setData(new ArrayList<>());

        // 创建里程数据
        List<StadVehicleRunRespVO.ChartData> driveMileData = new ArrayList<>();
        StadVehicleRunRespVO.ChartData mileData = new StadVehicleRunRespVO.ChartData();
        mileData.setName("里程（公里）");
        mileData.setType("bar");
        mileData.setData(new ArrayList<>());

        // 填充数据，确保每天都有值
        for (String date : last30Days) {
            Map<String, Object> data = dateDataMap.get(date);

            // 填充金额数据
            if (data != null && data.get("avg_fact_price") != null) {
                priceData.getData().add(data.get("avg_fact_price").toString());
            } else {
                priceData.getData().add("0");
            }

            // 填充订单数据
            if (data != null && data.get("avg_order_count") != null) {
                orderDataItem.getData().add(data.get("avg_order_count").toString());
            } else {
                orderDataItem.getData().add("0");
            }

            // 填充里程数据
            if (data != null && data.get("avg_fact_mile") != null) {
                mileData.getData().add(data.get("avg_fact_mile").toString());
            } else {
                mileData.getData().add("0");
            }
        }

        respVO.setFactPriceData(Collections.singletonList(priceData));
        respVO.setOrderData(Collections.singletonList(orderDataItem));
        respVO.setDriveMileData(Collections.singletonList(mileData));

        return respVO;
    }

    /**
     * 生成当前月份的表名
     */
    private String generateCurrentMonthTableName() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1; // 月份从0开始，所以+1

        // 格式化为 yyyyMM
        return String.format("operate_pay_%04d%02d", year, month);
    }

    /**
     * 生成上个月份的表名
     */
    private String generatePreviousMonthTableName() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MONTH, -1); // 减去一个月
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1; // 月份从0开始，所以+1

        // 格式化为 yyyyMM
        return String.format("operate_pay_%04d%02d", year, month);
    }



    /**
     * 获取月营收数据
     */
    private StadVehicleRunRespVO getStadVehicleMonthRevenueData(String distractCodes, String companyId, Integer allowType) {
        // 生成近12个月的表名
        List<String> last12MonthTables = generateLast12MonthTables();

        // 创建月份到数据的映射，便于快速查找
        Map<String, Map<String, Object>> monthDataMap = new HashMap<>();

        // 循环查询每个月份的数据
        for (String tableName : last12MonthTables) {
            try {
                List<Map<String, Object>> dataListMonth = stadVehicleRunMonthMapper.selectByDistractCodeAndCompanyIdAndAllowType(
                        distractCodes, companyId, allowType, tableName);

                // 将查询结果添加到映射中
                for (Map<String, Object> data : dataListMonth) {
                    String month = data.get("month") != null ? data.get("month").toString() : "";
                    if (!month.isEmpty()) {
                        monthDataMap.put(month, data);
                    }
                }
            } catch (Exception e) {
                // 如果查询某个表失败（可能是表不存在），跳过该表
                continue;
            }
        }

        // 处理数据并生成图表数据
        StadVehicleRunRespVO respVO = new StadVehicleRunRespVO();
        List<String> xData = new ArrayList<>();

        // 生成近12个月的月份序列
        List<String> last12Months = generateLast12Months();
        xData.addAll(last12Months);
        respVO.setXData(xData);

        // 创建金额数据
        List<StadVehicleRunRespVO.ChartData> factPriceData = new ArrayList<>();
        StadVehicleRunRespVO.ChartData priceData = new StadVehicleRunRespVO.ChartData();
        priceData.setName("金额（元）");
        priceData.setType("bar");
        priceData.setData(new ArrayList<>());

        // 创建订单数据
        List<StadVehicleRunRespVO.ChartData> orderData = new ArrayList<>();
        StadVehicleRunRespVO.ChartData orderDataItem = new StadVehicleRunRespVO.ChartData();
        orderDataItem.setName("数量（单）");
        orderDataItem.setType("bar");
        orderDataItem.setData(new ArrayList<>());

        // 创建里程数据
        List<StadVehicleRunRespVO.ChartData> driveMileData = new ArrayList<>();
        StadVehicleRunRespVO.ChartData mileData = new StadVehicleRunRespVO.ChartData();
        mileData.setName("里程（公里）");
        mileData.setType("bar");
        mileData.setData(new ArrayList<>());

        // 填充数据，确保每个月都有值
        for (String month : last12Months) {
            Map<String, Object> data = monthDataMap.get(month);

            // 填充金额数据
            if (data != null && data.get("avg_fact_price") != null) {
                priceData.getData().add(data.get("avg_fact_price").toString());
            } else {
                priceData.getData().add("0");
            }

            // 填充订单数据
            if (data != null && data.get("avg_order_count") != null) {
                orderDataItem.getData().add(data.get("avg_order_count").toString());
            } else {
                orderDataItem.getData().add("0");
            }

            // 填充里程数据
            if (data != null && data.get("avg_fact_mile") != null) {
                mileData.getData().add(data.get("avg_fact_mile").toString());
            } else {
                mileData.getData().add("0");
            }
        }

        respVO.setFactPriceData(Collections.singletonList(priceData));
        respVO.setOrderData(Collections.singletonList(orderDataItem));
        respVO.setDriveMileData(Collections.singletonList(mileData));

        return respVO;
    }

    /**
     * 生成近12个月的表名
     */
    private List<String> generateLast12MonthTables() {
        List<String> tableNames = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 生成近12个月的表名，格式为 operate_pay_yyyyMM
        for (int i = 11; i >= 0; i--) {
            Calendar cal = (Calendar) calendar.clone();
            cal.add(Calendar.MONTH, -i);
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH) + 1; // 月份从0开始，所以+1
            tableNames.add(String.format("operate_pay_%04d%02d", year, month));
        }

        return tableNames;
    }

    /**
     * 生成近30天的日期序列
     */
    private List<String> generateLast30Days() {
        List<String> dates = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 先设置到29天前
        calendar.add(Calendar.DAY_OF_MONTH, -30);

        // 生成近30天的日期，格式为 yyyyMMdd（与数据库返回的格式一致）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

        for (int i = 0; i < 30; i++) {
            dates.add(sdf.format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH, 1); // 每天加1天
        }

        return dates;
    }

    /**
     * 生成近12个月的月份序列
     */
    private List<String> generateLast12Months() {
        List<String> months = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 先设置到11个月前
        calendar.add(Calendar.MONTH, -12);

        // 生成近12个月的月份，格式为 yyyyMM（与数据库返回的格式一致）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");

        for (int i = 0; i < 12; i++) {
            months.add(sdf.format(calendar.getTime()));
            calendar.add(Calendar.MONTH, 1); // 每月加1个月
        }

        return months;
    }


}