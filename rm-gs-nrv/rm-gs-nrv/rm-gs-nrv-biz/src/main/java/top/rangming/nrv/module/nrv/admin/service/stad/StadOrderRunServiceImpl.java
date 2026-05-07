package top.rangming.nrv.module.nrv.admin.service.stad;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.text.SimpleDateFormat;
import java.util.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOrderRunRespVO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadOrderRunDayMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadOrderRunMonthMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadOperatePayDayOrder24hMapper;

/**
 * 订单运营情况统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadOrderRunServiceImpl implements StadOrderRunService {

    @Resource
    private StadOrderRunDayMapper stadOrderRunDayMapper;
    @Resource
    private StadOrderRunMonthMapper stadOrderRunMonthMapper;
    @Resource
    private StadOperatePayDayOrder24hMapper stadOrparatePayDayOrderMapper;

    @Override
    public StadOrderRunRespVO getStadOrderRunData(
            String distractCodes, String companyId, Integer allowType, Integer dateType) {
        // 根据dateType调用不同的查询方法
        if (dateType == 1) {
            // 按日查询
            return getStadOrderDayRunData(distractCodes, companyId, allowType);
        } else if (dateType == 2) {
            // 按月查询
            return getStadOrderMonthRunData(distractCodes, companyId, allowType);
        } else {
            // 默认按日查询
            return getStadOrderDayRunData(distractCodes, companyId, allowType);
        }
    }

    /**
     * 获取日订单排名
     */
    @Override
    public List<Map<String, Object>> getStadOrderRunRank() {
        return stadOrderRunDayMapper.dayOrderRank();
    }

    @Override
    public Map<String, Object> getStadOrderLastDay() {
        List<Map<String, Object>> rawDataList = stadOrparatePayDayOrderMapper.OrderLastDay();

        // 1. 创建一个有序的Map，并用0初始化所有24小时
        Map<String, Object> sortedResult = new LinkedHashMap<>();
        for (int i = 0; i < 24; i++) {
            sortedResult.put(String.format("%02d时", i), 0);
        }

        // 如果数据库没有返回数据，直接返回初始化后的Map
        if (rawDataList == null || rawDataList.isEmpty()) {
            return sortedResult;
        }

        // 2. 遍历数据库返回的每一行数据
        for (Map<String, Object> row : rawDataList) {
            // 数据库返回的列名可能是 hour_time 或其他，请根据实际情况调整
            Object hourTimeObj = row.get("hour_time"); // 例如: "2025-09-16 08"
            Object orderCount = row.get("order_count");

            if (hourTimeObj instanceof String && orderCount != null) {
                String hourTime = (String) hourTimeObj;
                // 3. 从 "2025-09-16 08" 中提取小时部分 "08"
                if (hourTime.length() > 2) {
                    String hourStr = hourTime.substring(hourTime.length() - 2); // 获取最后两位作为小时
                    String mapKey = hourStr + "时"; // 组装成 "08时"

                    // 4. 将实际的订单数更新到Map中
                    sortedResult.put(mapKey, orderCount);
                }
            }
        }

        return sortedResult;
    }

    /**
     * 获取分时月订单
     */
    @Override
    public Map<String, Object> getStadOrderLastMonth() {
        List<Map<String, Object>> rawDataList = stadOrparatePayDayOrderMapper.OrderLastMonth();
        // 如果没有数据，返回空结果
        if (rawDataList.isEmpty()) {
            return new LinkedHashMap<>(); // 使用LinkedHashMap保持插入顺序
        }

        // 获取第一行数据（也是唯一一行）
        Map<String, Object> rawData = rawDataList.get(0);

        // 创建有序的Map，按小时顺序排列
        Map<String, Object> sortedResult = new LinkedHashMap<>();

        // 按小时顺序添加数据
        String[] hours = {"00时", "01时", "02时", "03时", "04时", "05时", "06时", "07时", "08时", "09时",
                "10时", "11时", "12时", "13时", "14时", "15时", "16时", "17时", "18时", "19时",
                "20时", "21时", "22时", "23时"};

        for (String hour : hours) {
            Object value = rawData.get(hour);
            sortedResult.put(hour, value != null ? value : 0);
        }

        return sortedResult;



//        Map<String, Object> rawData = stadOrderRunDayMapper.OrderLastMonth();
//
//        // 创建新的Map用于存储转换后的数据
//        Map<String, Object> result = new LinkedHashMap<>();
//
//        // 按照Long类型处理键并排序
//        List<Long> sortedDates = new ArrayList<>();
//        for (Object key : rawData.keySet()) {
//            if (key instanceof Long) {
//                sortedDates.add((Long) key);
//            } else if (key instanceof Number) {
//                sortedDates.add(((Number) key).longValue());
//            }
//        }
//        Collections.sort(sortedDates);
//
//        // 提取数据并转换为键值对形式
//        for (Long dateKey : sortedDates) {
//            Object dateDataObj = rawData.get(dateKey);
//
//            // 安全地处理嵌套的Map数据
//            if (dateDataObj instanceof Map) {
//                Map<String, Object> dateData = (Map<String, Object>) dateDataObj;
//                Object orderCount = dateData.get("orderCount");
//
//                // 将日期作为键（转换为字符串），orderCount作为值
//                result.put(String.valueOf(dateKey), orderCount != null ? orderCount : 0);
//            }
//        }
//
//        return result;
    }

    @Override
    public Map<String, Object> getStadOrderLastWeek() {
        List<Map<String, Object>> rawDataList = stadOrparatePayDayOrderMapper.OrderLastWeek();
        // 如果没有数据，返回空结果
        if (rawDataList == null || rawDataList.isEmpty()) {
            return new LinkedHashMap<>(); // 使用LinkedHashMap保持插入顺序
        }

        // 获取第一行数据（也是唯一一行）
        Map<String, Object> rawData = rawDataList.get(0);

        // 检查rawData是否为null
        if (rawData == null) {
            return new LinkedHashMap<>(); // 返回空的LinkedHashMap
        }

        // 创建有序的Map，按小时顺序排列
        Map<String, Object> sortedResult = new LinkedHashMap<>();

        // 按小时顺序添加数据
        String[] hours = {"00时", "01时", "02时", "03时", "04时", "05时", "06时", "07时", "08时", "09时",
                "10时", "11时", "12时", "13时", "14时", "15时", "16时", "17时", "18时", "19时",
                "20时", "21时", "22时", "23时"};

        for (String hour : hours) {
            Object value = rawData.get(hour);
            sortedResult.put(hour, value != null ? value : 0);
        }

        return sortedResult;
    }







    /**
     * 获取日订单运营数据（包含金额、里程、时间）
     */
    private StadOrderRunRespVO getStadOrderDayRunData(String distractCodes, String companyId, Integer allowType) {
        // 构建查询条件，查询日数据
        List<Map<String, Object>> dataListDay = stadOrderRunDayMapper.selectByDistractCodeAndCompanyIdAndAllowType(distractCodes, companyId, allowType);

        // 处理数据并生成图表数据
        StadOrderRunRespVO respVO = new StadOrderRunRespVO();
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

        // 1. 金额数据
        List<StadOrderRunRespVO.ChartData> factPriceData = new ArrayList<>();
        StadOrderRunRespVO.ChartData priceData = new StadOrderRunRespVO.ChartData();
        priceData.setName("金额（元）");
        priceData.setType("bar");
        priceData.setData(new ArrayList<>());

        // 2. 里程数据
        List<StadOrderRunRespVO.ChartData> driveMileData = new ArrayList<>();
        StadOrderRunRespVO.ChartData mileData = new StadOrderRunRespVO.ChartData();
        mileData.setName("里程（公里）");
        mileData.setType("bar");
        mileData.setData(new ArrayList<>());

        // 3. 时间数据
        List<StadOrderRunRespVO.ChartData> timeDataList = new ArrayList<>();
        StadOrderRunRespVO.ChartData timeData = new StadOrderRunRespVO.ChartData();
        timeData.setName("时间（分钟）");
        timeData.setType("bar");
        timeData.setData(new ArrayList<>());

        // 填充数据，确保每天都有值
        for (String date : last30Days) {
            Map<String, Object> data = dateDataMap.get(date);

            // 填充金额数据
            if (data != null && data.get("avg_fact_price") != null) {
                priceData.getData().add(data.get("avg_fact_price").toString());
            } else {
                priceData.getData().add("0");
            }

            // 填充里程数据
            if (data != null && data.get("avg_fact_mile") != null) {
                mileData.getData().add(data.get("avg_fact_mile").toString());
            } else {
                mileData.getData().add("0");
            }

            // 填充时间数据
            if (data != null && data.get("avg_drive_time") != null) {
                timeData.getData().add(data.get("avg_drive_time").toString());
            } else {
                timeData.getData().add("0");
            }
        }

        respVO.setFactPriceData(Collections.singletonList(priceData));
        respVO.setDriveMileData(Collections.singletonList(mileData));
        respVO.setDriveTimeData(Collections.singletonList(timeData));

        return respVO;
    }

    /**
     * 生成近30天的日期序列
     */
    private List<String> generateLast30Days() {
        List<String> dates = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 设置到29天前
        calendar.add(Calendar.DAY_OF_MONTH, -29);

        // 生成近30天的日期，格式为 yyyyMMdd
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

        for (int i = 0; i < 30; i++) {
            dates.add(sdf.format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        return dates;
    }

    /**
     * 获取月订单运营数据（包含金额、里程、时间）
     */
    private StadOrderRunRespVO getStadOrderMonthRunData(String distractCodes, String companyId, Integer allowType) {
        // 构建查询条件，查询月度数据
        List<Map<String, Object>> dataListMonth = stadOrderRunMonthMapper.selectByDistractCodeAndCompanyIdAndAllowType(distractCodes, companyId, allowType);

        // 处理数据并生成图表数据
        StadOrderRunRespVO respVO = new StadOrderRunRespVO();
        List<String> xData = new ArrayList<>();

        // 创建月份到数据的映射，便于快速查找
        Map<String, Map<String, Object>> monthDataMap = new HashMap<>();
        for (Map<String, Object> data : dataListMonth) {
            String month = data.get("month") != null ? data.get("month").toString() : "";
            if (!month.isEmpty()) {
                monthDataMap.put(month, data);
            }
        }

        // 生成近12个月的月份序列
        List<String> last12Months = generateLast12Months();
        xData.addAll(last12Months);
        respVO.setXData(xData);

        // 1. 金额数据
        List<StadOrderRunRespVO.ChartData> factPriceData = new ArrayList<>();
        StadOrderRunRespVO.ChartData priceData = new StadOrderRunRespVO.ChartData();
        priceData.setName("金额（元）");
        priceData.setType("bar");
        priceData.setData(new ArrayList<>());

        // 2. 里程数据
        List<StadOrderRunRespVO.ChartData> driveMileData = new ArrayList<>();
        StadOrderRunRespVO.ChartData mileData = new StadOrderRunRespVO.ChartData();
        mileData.setName("里程（公里）");
        mileData.setType("bar");
        mileData.setData(new ArrayList<>());

        // 3. 时间数据
        List<StadOrderRunRespVO.ChartData> timeDataList = new ArrayList<>();
        StadOrderRunRespVO.ChartData timeData = new StadOrderRunRespVO.ChartData();
        timeData.setName("时间（分钟）");
        timeData.setType("bar");
        timeData.setData(new ArrayList<>());

        // 填充数据，确保每个月都有值
        for (String month : last12Months) {
            Map<String, Object> data = monthDataMap.get(month);

            // 填充金额数据
            if (data != null && data.get("avg_fact_price") != null) {
                priceData.getData().add(data.get("avg_fact_price").toString());
            } else {
                priceData.getData().add("0");
            }

            // 填充里程数据
            if (data != null && data.get("avg_fact_mile") != null) {
                mileData.getData().add(data.get("avg_fact_mile").toString());
            } else {
                mileData.getData().add("0");
            }

            // 填充时间数据
            if (data != null && data.get("avg_drive_time") != null) {
                timeData.getData().add(data.get("avg_drive_time").toString());
            } else {
                timeData.getData().add("0");
            }
        }

        respVO.setFactPriceData(Collections.singletonList(priceData));
        respVO.setDriveMileData(Collections.singletonList(mileData));
        respVO.setDriveTimeData(Collections.singletonList(timeData));

        return respVO;
    }

    /**
     * 生成近12个月的月份序列
     */
    private List<String> generateLast12Months() {
        List<String> months = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 设置到11个月前
        calendar.add(Calendar.MONTH, -12);

        // 生成近12个月的月份，格式为 yyyyMM
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");

        for (int i = 0; i < 12; i++) {
            months.add(sdf.format(calendar.getTime()));
            calendar.add(Calendar.MONTH, 1);
        }

        return months;
    }
}

