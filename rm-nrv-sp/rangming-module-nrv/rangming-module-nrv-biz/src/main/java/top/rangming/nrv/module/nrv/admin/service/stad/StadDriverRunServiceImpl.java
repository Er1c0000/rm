package top.rangming.nrv.module.nrv.admin.service.stad;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDriverRunRespVO;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadDriverRunMonthMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadDriverRunDayMapper;

import java.text.SimpleDateFormat;
import java.util.*;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 驾驶员日营运情况统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadDriverRunServiceImpl implements StadDriverRunService {
    @Resource
    private StadDriverRunDayMapper stadDriverRunDayMapper;
    @Resource
    private StadDriverRunMonthMapper StadDriverRunMonthMapper;

    @Override
    public StadDriverRunRespVO getStadDriverDayRevenue(
            String distractCodes, String companyId, Integer allowType, Integer dateType) {
        // 根据dateType调用不同的查询方法
        if (dateType == 1) {
            // 按日查询
            return getStadDriverDayRevenueData(distractCodes, companyId, allowType);
        } else if (dateType == 2) {
            // 按月查询
            return getStadDriverMonthRevenueData(distractCodes, companyId, allowType);
        } else {
            // 默认按日查询
            return getStadDriverDayRevenueData(distractCodes, companyId, allowType);
        }
    }

    /**
     * 获取日营收数据
     */
    private StadDriverRunRespVO getStadDriverDayRevenueData(String distractCodes, String companyId, Integer allowType) {
        // 构建查询条件
        List<Map<String, Object>> dataListDay = stadDriverRunDayMapper.selectByDistractCodeAndCompanyIdAndAllowType(distractCodes, companyId, allowType);

        // 处理数据并生成图表数据
        StadDriverRunRespVO respVO = new StadDriverRunRespVO();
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
        List<StadDriverRunRespVO.ChartData> factPriceData = new ArrayList<>();
        StadDriverRunRespVO.ChartData priceData = new StadDriverRunRespVO.ChartData();
        priceData.setName("金额（元）");
        priceData.setType("bar");
        priceData.setData(new ArrayList<>());

        // 创建订单数据
        List<StadDriverRunRespVO.ChartData> orderData = new ArrayList<>();
        StadDriverRunRespVO.ChartData orderDataItem = new StadDriverRunRespVO.ChartData();
        orderDataItem.setName("数量（单）");
        orderDataItem.setType("bar");
        orderDataItem.setData(new ArrayList<>());

        // 创建里程数据
        List<StadDriverRunRespVO.ChartData> driveMileData = new ArrayList<>();
        StadDriverRunRespVO.ChartData mileData = new StadDriverRunRespVO.ChartData();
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
     * 生成近30天的日期序列
     */
    private List<String> generateLast30Days() {
        List<String> dates = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 先设置到29天前
        calendar.add(Calendar.DAY_OF_MONTH, -29);

        // 生成近30天的日期，格式为 yyyyMMdd（与数据库返回的格式一致）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

        for (int i = 0; i < 30; i++) {
            dates.add(sdf.format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH, 1); // 每天加1天
        }

        return dates;
    }



    /**
     * 获取月营收数据
     */
    private StadDriverRunRespVO getStadDriverMonthRevenueData(String distractCodes, String companyId, Integer allowType) {
        // 构建查询条件，调用月度数据查询Mapper
        List<Map<String, Object>> dataListMonth = StadDriverRunMonthMapper.selectByDistractCodeAndCompanyIdAndAllowType(distractCodes, companyId, allowType);

        // 处理数据并生成图表数据
        StadDriverRunRespVO respVO = new StadDriverRunRespVO();
        List<String> xData = new ArrayList<>();

        // 创建月份到数据的映射，便于快速查找
        Map<String, Map<String, Object>> monthDataMap = new HashMap<>();
        for (Map<String, Object> data : dataListMonth) {
            String month = data.get("month") != null ? data.get("month").toString() : "";
            if (!month.isEmpty()) {
                monthDataMap.put(month, data);
            }
        }

        // 生成近12个月的月份序列（可根据需求调整月份数量）
        List<String> last12Months = generateLast12Months();
        xData.addAll(last12Months);
        respVO.setXData(xData);

        // 创建金额数据
        List<StadDriverRunRespVO.ChartData> factPriceData = new ArrayList<>();
        StadDriverRunRespVO.ChartData priceData = new StadDriverRunRespVO.ChartData();
        priceData.setName("金额（元）");
        priceData.setType("bar");
        priceData.setData(new ArrayList<>());

        // 创建订单数据
        List<StadDriverRunRespVO.ChartData> orderData = new ArrayList<>();
        StadDriverRunRespVO.ChartData orderDataItem = new StadDriverRunRespVO.ChartData();
        orderDataItem.setName("数量（单）");
        orderDataItem.setType("bar");
        orderDataItem.setData(new ArrayList<>());

        // 创建里程数据
        List<StadDriverRunRespVO.ChartData> driveMileData = new ArrayList<>();
        StadDriverRunRespVO.ChartData mileData = new StadDriverRunRespVO.ChartData();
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
     * 生成近12个月的月份序列
     */
    private List<String> generateLast12Months() {
        List<String> months = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 先设置到11个月前
        calendar.add(Calendar.MONTH, -11);

        // 生成近12个月的月份，格式为 yyyyMM（与数据库返回的格式一致）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");

        for (int i = 0; i < 12; i++) {
            months.add(sdf.format(calendar.getTime()));
            calendar.add(Calendar.MONTH, 1); // 每月加1个月
        }

        return months;
    }
}