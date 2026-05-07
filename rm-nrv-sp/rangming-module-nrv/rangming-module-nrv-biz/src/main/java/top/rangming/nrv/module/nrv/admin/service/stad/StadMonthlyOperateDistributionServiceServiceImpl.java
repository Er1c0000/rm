package top.rangming.nrv.module.nrv.admin.service.stad;

import org.springframework.stereotype.Service;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOperateDistributionRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadMonthlyOperateDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadAverageOperateDayMapper;

import javax.annotation.Resource;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class StadMonthlyOperateDistributionServiceServiceImpl implements StadMonthlyOperateDistributionService {

    @Resource
    private StadAverageOperateDayMapper stadAverageOperateDayMapper;

    @Override
    public List<StadOperateDistributionRespVO> getMonthlyOperateDistributionData(String address, String companyId, Integer type) {
        List<StadOperateDistributionRespVO> result = new ArrayList<>();

        // 查询数据库月度平均数据
        List<StadMonthlyOperateDO> dataList = stadAverageOperateDayMapper.getOperateDistributionByMonth(address, companyId, type);

        // 添加空值检查
        if (dataList == null) {
            dataList = new ArrayList<>();
        }

        // 填充缺失月份的数据
        List<StadMonthlyOperateDO> completeDataList = fillMissingMonths(dataList);

        // 处理按月份分组的数据
        if (!completeDataList.isEmpty()) {
            // 1. 驾驶员月均营运金额区间分布
            StadOperateDistributionRespVO incomeVO = createMonthlyIncomeDistributionVO(completeDataList);
            result.add(incomeVO);

            // 2. 驾驶员月均载客次数区间分布
            StadOperateDistributionRespVO orderVO = createMonthlyOrderDistributionVO(completeDataList);
            result.add(orderVO);

            // 3. 车辆月均载客里程区间分布
            StadOperateDistributionRespVO mileageVO = createMonthlyMileageDistributionVO(completeDataList);
            result.add(mileageVO);
        }

        return result;
    }

    /**
     * 填充缺失月份的数据，为缺失的月份设置0值
     */
    private List<StadMonthlyOperateDO> fillMissingMonths(List<StadMonthlyOperateDO> dataList) {
        // 生成最近12个月的月份列表
        List<YearMonth> monthRange = generateLast12Months();

        // 将数据库查询结果转换为Map，以月份字符串为key
        Map<String, StadMonthlyOperateDO> dataMap = new HashMap<>();
        for (StadMonthlyOperateDO data : dataList) {
            dataMap.put(data.getShowMonth(), data);
        }

        // 为每个月份创建数据，如果数据库中没有则创建默认值为0的记录
        List<StadMonthlyOperateDO> completeDataList = new ArrayList<>();
        for (YearMonth yearMonth : monthRange) {
            String monthKey = yearMonth.format(DateTimeFormatter.ofPattern("yyyy-MM"));
            StadMonthlyOperateDO data = dataMap.get(monthKey);
            if (data == null) {
                // 创建空数据记录
                data = createEmptyMonthlyDataRecord(monthKey);
            }
            completeDataList.add(data);
        }

        return completeDataList;
    }

    /**
     * 创建空的月度数据记录（所有数值字段为0）
     */
    private StadMonthlyOperateDO createEmptyMonthlyDataRecord(String showMonth) {
        StadMonthlyOperateDO data = new StadMonthlyOperateDO();
        data.setShowMonth(showMonth);

        // 设置所有数值字段为0
        data.setMoney0100(0.0);
        data.setMoney100200(0.0);
        data.setMoney200300(0.0);
        data.setMoney300400(0.0);
        data.setMoney400500(0.0);
        data.setMoney500(0.0);

        data.setOrder05(0.0);
        data.setOrder510(0.0);
        data.setOrder1015(0.0);
        data.setOrder1520(0.0);
        data.setOrder20(0.0);

        data.setMile050(0.0);
        data.setMile50100(0.0);
        data.setMile100150(0.0);
        data.setMile150200(0.0);
        data.setMile200(0.0);

        return data;
    }

    private StadOperateDistributionRespVO createMonthlyIncomeDistributionVO(List<StadMonthlyOperateDO> dataList) {
        StadOperateDistributionRespVO vo = new StadOperateDistributionRespVO();
        vo.setXName("收入区间");
        vo.setYName("驾驶员日均数（人）");

        // 生成月份范围
        List<String> monthRange = generateLast12MonthsAsString();
//        vo.setXDatas(formatMonthRange(monthRange));
        vo.setXDatas(monthRange);

        // 收入区间作为图例数据
        List<String> incomeRanges = Arrays.asList("0-100元", "100-200元", "200-300元", "300-400元", "400-500元", "500元以上");
        vo.setLDatas(incomeRanges);

        // 构造y轴数据
        List<StadOperateDistributionRespVO.YData> yDatas = new ArrayList<>();

        // 为每个收入区间创建数据系列
        for (int i = 0; i < incomeRanges.size(); i++) {
            StadOperateDistributionRespVO.YData yData = new StadOperateDistributionRespVO.YData();
            yData.setType("line");
            yData.setName(incomeRanges.get(i));

            // 构造每个月份对应的数据列表
            List<String> values = new ArrayList<>();
            for (StadMonthlyOperateDO data : dataList) {
                switch (i) {
                    case 0:
                        values.add(formatDoubleValue(data.getMoney0100()));
                        break;
                    case 1:
                        values.add(formatDoubleValue(data.getMoney100200()));
                        break;
                    case 2:
                        values.add(formatDoubleValue(data.getMoney200300()));
                        break;
                    case 3:
                        values.add(formatDoubleValue(data.getMoney300400()));
                        break;
                    case 4:
                        values.add(formatDoubleValue(data.getMoney400500()));
                        break;
                    case 5:
                        values.add(formatDoubleValue(data.getMoney500()));
                        break;
                }
            }
            yData.setData(values);

            // 设置标签
            StadOperateDistributionRespVO.Label label = new StadOperateDistributionRespVO.Label();
            label.setShow(true);
            label.setPosition("top");
            yData.setLabel(label);

            yDatas.add(yData);
        }
        vo.setYDatas(yDatas);
        return vo;
    }

    private StadOperateDistributionRespVO createMonthlyOrderDistributionVO(List<StadMonthlyOperateDO> dataList) {
        StadOperateDistributionRespVO vo = new StadOperateDistributionRespVO();
        vo.setXName("订单数区间");
        vo.setYName("驾驶员日均数（人）");

        // 订单量区间作为图例数据
        List<String> orderRanges = Arrays.asList("0-5单", "5-10单", "10-15单", "15-20单", "20单以上");
        vo.setLDatas(orderRanges);

        // x轴数据 - 使用固定月份范围（近12个月）
        List<String> monthRange = generateLast12MonthsAsString();
        vo.setXDatas(formatMonthRange(monthRange));

        // 构造y轴数据
        List<StadOperateDistributionRespVO.YData> yDatas = new ArrayList<>();

        // 为每个订单量区间创建数据系列
        for (int i = 0; i < orderRanges.size(); i++) {
            StadOperateDistributionRespVO.YData yData = new StadOperateDistributionRespVO.YData();
            yData.setType("line");
            yData.setName(orderRanges.get(i));

            // 构造每个月份对应的数据列表
            List<String> values = new ArrayList<>();
            for (StadMonthlyOperateDO data : dataList) {
                switch (i) {
                    case 0:
                        values.add(formatDoubleValue(data.getOrder05()));
                        break;
                    case 1:
                        values.add(formatDoubleValue(data.getOrder510()));
                        break;
                    case 2:
                        values.add(formatDoubleValue(data.getOrder1015()));
                        break;
                    case 3:
                        values.add(formatDoubleValue(data.getOrder1520()));
                        break;
                    case 4:
                        values.add(formatDoubleValue(data.getOrder20()));
                        break;
                }
            }
            yData.setData(values);

            // 设置标签
            StadOperateDistributionRespVO.Label label = new StadOperateDistributionRespVO.Label();
            label.setShow(true);
            label.setPosition("top");
            yData.setLabel(label);

            yDatas.add(yData);
        }
        vo.setYDatas(yDatas);
        return vo;
    }

    private StadOperateDistributionRespVO createMonthlyMileageDistributionVO(List<StadMonthlyOperateDO> dataList) {
        StadOperateDistributionRespVO vo = new StadOperateDistributionRespVO();
        vo.setXName("里程区间");
        vo.setYName("车辆日均数（辆）");

        // 里程区间作为图例数据
        List<String> mileageRanges = Arrays.asList("0-50公里", "50-100公里", "100-150公里", "150-200公里", "200公里以上");
        vo.setLDatas(mileageRanges);

        // x轴数据 - 使用固定月份范围（近12个月）
        List<String> monthRange = generateLast12MonthsAsString();
        vo.setXDatas(formatMonthRange(monthRange));

        // 构造y轴数据
        List<StadOperateDistributionRespVO.YData> yDatas = new ArrayList<>();

        // 为每个里程区间创建数据系列
        for (int i = 0; i < mileageRanges.size(); i++) {
            StadOperateDistributionRespVO.YData yData = new StadOperateDistributionRespVO.YData();
            yData.setType("line");
            yData.setName(mileageRanges.get(i));

            // 构造每个月份对应的数据列表
            List<String> values = new ArrayList<>();
            for (StadMonthlyOperateDO data : dataList) {
                switch (i) {
                    case 0:
                        values.add(formatDoubleValue(data.getMile050()));
                        break;
                    case 1:
                        values.add(formatDoubleValue(data.getMile50100()));
                        break;
                    case 2:
                        values.add(formatDoubleValue(data.getMile100150()));
                        break;
                    case 3:
                        values.add(formatDoubleValue(data.getMile150200()));
                        break;
                    case 4:
                        values.add(formatDoubleValue(data.getMile200()));
                        break;
                }
            }
            yData.setData(values);

            // 设置标签
            StadOperateDistributionRespVO.Label label = new StadOperateDistributionRespVO.Label();
            label.setShow(true);
            label.setPosition("top");
            yData.setLabel(label);

            yDatas.add(yData);
        }
        vo.setYDatas(yDatas);
        return vo;
    }

    /**
     * 格式化Double值，保留2位小数
     */
    private String formatDoubleValue(Double value) {
        if (value == null) {
            return "0.00";
        }
        return String.format("%.2f", value);
    }

    /**
     * 格式化月份范围为 MM月 格式
     */
    private List<String> formatMonthRange(List<String> monthRange) {
        List<String> formattedMonths = new ArrayList<>();
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MM月");

        for (String monthStr : monthRange) {
            YearMonth yearMonth = YearMonth.parse(monthStr, inputFormatter);
            formattedMonths.add(yearMonth.format(outputFormatter));
        }
        return formattedMonths;
    }

    /**
     * 生成最近12个月（YearMonth类型）
     */
    private List<YearMonth> generateLast12Months() {
        List<YearMonth> months = new ArrayList<>();
        YearMonth currentMonth = YearMonth.now();
        for (int i = 11; i >= 0; i--) {
            months.add(currentMonth.minusMonths(i));
        }
        return months;
    }

    /**
     * 生成最近12个月（字符串类型）
     */
    private List<String> generateLast12MonthsAsString() {
        List<String> months = new ArrayList<>();
        YearMonth currentMonth = YearMonth.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");

        for (int i = 11; i >= 0; i--) {
            months.add(currentMonth.minusMonths(i).format(formatter));
        }
        return months;
    }
}