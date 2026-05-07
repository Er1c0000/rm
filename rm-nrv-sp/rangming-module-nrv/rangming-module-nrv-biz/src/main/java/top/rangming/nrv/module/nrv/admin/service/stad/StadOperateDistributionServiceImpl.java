package top.rangming.nrv.module.nrv.admin.service.stad;

import org.springframework.stereotype.Service;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOperateDistributionRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadAverageOperateDayDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadAverageOperateDayMapper;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class StadOperateDistributionServiceImpl implements StadOperateDistributionService {

    @Resource
    private StadAverageOperateDayMapper stadAverageOperateDayMapper;

    @Override
    public List<StadOperateDistributionRespVO> getOperateDistributionData(String address, String companyId, Integer type) {
        List<StadOperateDistributionRespVO> result = new ArrayList<>();

        // 查询数据库数据
        List<StadAverageOperateDayDO> dataList = stadAverageOperateDayMapper.getOperateDistribution(address, companyId, type);

        // 添加空值检查
        if (dataList == null) {
            dataList = new ArrayList<>();
        }

        // 填充缺失日期的数据
        List<StadAverageOperateDayDO> completeDataList = fillMissingDates(dataList);

        // 处理按日期分组的数据
        if (!completeDataList.isEmpty()) {
            // 1. 驾驶员日均营运金额区间分布
            StadOperateDistributionRespVO incomeVO = createIncomeDistributionVO(completeDataList);
            result.add(incomeVO);

            // 2. 驾驶员日均载客次数区间分布
            StadOperateDistributionRespVO orderVO = createOrderDistributionVO(completeDataList);
            result.add(orderVO);

            // 3. 车辆日均载客里程区间分布
            StadOperateDistributionRespVO mileageVO = createMileageDistributionVO(completeDataList);
            result.add(mileageVO);
        }

        return result;
    }

    /**
     * 填充缺失日期的数据，为缺失的日期设置0值
     */
    private List<StadAverageOperateDayDO> fillMissingDates(List<StadAverageOperateDayDO> dataList) {
        // 生成最近30天的日期列表
        List<LocalDate> dateRange = generateLast30DaysAsLocalDate();

        // 将数据库查询结果转换为Map，以日期为key
        Map<Long, StadAverageOperateDayDO> dataMap = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

        for (StadAverageOperateDayDO data : dataList) {
            dataMap.put(data.getShowDate(), data);
        }

        // 为每个日期创建数据，如果数据库中没有则创建默认值为0的记录
        List<StadAverageOperateDayDO> completeDataList = new ArrayList<>();
        for (LocalDate date : dateRange) {
            // 将LocalDate转换为Long格式（yyyyMMdd）
            Long dateKey = Long.parseLong(date.format(formatter));
            StadAverageOperateDayDO data = dataMap.get(dateKey);
            if (data == null) {
                // 创建空数据记录
                data = createEmptyDataRecord(dateKey);
            }
            completeDataList.add(data);
        }

        return completeDataList;
    }

    /**
     * 创建空的数据记录（所有数值字段为0）
     */
    private StadAverageOperateDayDO createEmptyDataRecord(Long showDate) {
        StadAverageOperateDayDO data = new StadAverageOperateDayDO();
        data.setShowDate(showDate);

        // 设置所有数值字段为0
        data.setMoney0100(0);
        data.setMoney100200(0);
        data.setMoney200300(0);
        data.setMoney300400(0);
        data.setMoney400500(0);
        data.setMoney500(0);

        data.setOrder05(0);
        data.setOrder510(0);
        data.setOrder1015(0);
        data.setOrder1520(0);
        data.setOrder20(0);

        data.setMile050(0);
        data.setMile50100(0);
        data.setMile100150(0);
        data.setMile150200(0);
        data.setMile200(0);

        return data;
    }

    private StadOperateDistributionRespVO createIncomeDistributionVO(List<StadAverageOperateDayDO> dataList) {
        StadOperateDistributionRespVO vo = new StadOperateDistributionRespVO();
        vo.setXName("收入区间");
        vo.setYName("驾驶员数（人）");

        // 生成日期范围
        List<String> dateRange = generateLast30Days();
        vo.setXDatas(formatDateRange(dateRange));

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

            // 构造每个日期对应的数据列表
            List<String> values = new ArrayList<>();
            for (StadAverageOperateDayDO data : dataList) {
                switch (i) {
                    case 0:
                        values.add(String.valueOf(data.getMoney0100() != null ? data.getMoney0100() : 0));
                        break;
                    case 1:
                        values.add(String.valueOf(data.getMoney100200() != null ? data.getMoney100200() : 0));
                        break;
                    case 2:
                        values.add(String.valueOf(data.getMoney200300() != null ? data.getMoney200300() : 0));
                        break;
                    case 3:
                        values.add(String.valueOf(data.getMoney300400() != null ? data.getMoney300400() : 0));
                        break;
                    case 4:
                        values.add(String.valueOf(data.getMoney400500() != null ? data.getMoney400500() : 0));
                        break;
                    case 5:
                        values.add(String.valueOf(data.getMoney500() != null ? data.getMoney500() : 0));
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

    private StadOperateDistributionRespVO createOrderDistributionVO(List<StadAverageOperateDayDO> dataList) {
        StadOperateDistributionRespVO vo = new StadOperateDistributionRespVO();
        vo.setXName("订单数区间");
        vo.setYName("驾驶员数（人）");

        // 订单量区间作为图例数据
        List<String> orderRanges = Arrays.asList("0-5单", "5-10单", "10-15单", "15-20单", "20单以上");
        vo.setLDatas(orderRanges);

        // x轴数据 - 使用固定日期范围（近30天）
        List<String> dateRange = generateLast30Days();
        vo.setXDatas(formatDateRange(dateRange));

        // 构造y轴数据
        List<StadOperateDistributionRespVO.YData> yDatas = new ArrayList<>();

        // 为每个订单量区间创建数据系列
        for (int i = 0; i < orderRanges.size(); i++) {
            StadOperateDistributionRespVO.YData yData = new StadOperateDistributionRespVO.YData();
            yData.setType("line");
            yData.setName(orderRanges.get(i));

            // 构造每个日期对应的数据列表
            List<String> values = new ArrayList<>();
            for (StadAverageOperateDayDO data : dataList) {
                switch (i) {
                    case 0:
                        values.add(String.valueOf(data.getOrder05() != null ? data.getOrder05() : 0));
                        break;
                    case 1:
                        values.add(String.valueOf(data.getOrder510() != null ? data.getOrder510() : 0));
                        break;
                    case 2:
                        values.add(String.valueOf(data.getOrder1015() != null ? data.getOrder1015() : 0));
                        break;
                    case 3:
                        values.add(String.valueOf(data.getOrder1520() != null ? data.getOrder1520() : 0));
                        break;
                    case 4:
                        values.add(String.valueOf(data.getOrder20() != null ? data.getOrder20() : 0));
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

    private StadOperateDistributionRespVO createMileageDistributionVO(List<StadAverageOperateDayDO> dataList) {
        StadOperateDistributionRespVO vo = new StadOperateDistributionRespVO();
        vo.setXName("里程区间");
        vo.setYName("车辆数（辆）");

        // 里程区间作为图例数据
        List<String> mileageRanges = Arrays.asList("0-50公里", "50-100公里", "100-150公里", "150-200公里", "200公里以上");
        vo.setLDatas(mileageRanges);

        // x轴数据 - 使用固定日期范围（近30天）
        List<String> dateRange = generateLast30Days();
        vo.setXDatas(formatDateRange(dateRange));

        // 构造y轴数据
        List<StadOperateDistributionRespVO.YData> yDatas = new ArrayList<>();

        // 为每个里程区间创建数据系列
        for (int i = 0; i < mileageRanges.size(); i++) {
            StadOperateDistributionRespVO.YData yData = new StadOperateDistributionRespVO.YData();
            yData.setType("line");
            yData.setName(mileageRanges.get(i));

            // 构造每个日期对应的数据列表
            List<String> values = new ArrayList<>();
            for (StadAverageOperateDayDO data : dataList) {
                switch (i) {
                    case 0:
                        values.add(String.valueOf(data.getMile050() != null ? data.getMile050() : 0));
                        break;
                    case 1:
                        values.add(String.valueOf(data.getMile50100() != null ? data.getMile50100() : 0));
                        break;
                    case 2:
                        values.add(String.valueOf(data.getMile100150() != null ? data.getMile100150() : 0));
                        break;
                    case 3:
                        values.add(String.valueOf(data.getMile150200() != null ? data.getMile150200() : 0));
                        break;
                    case 4:
                        values.add(String.valueOf(data.getMile200() != null ? data.getMile200() : 0));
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

    // 格式化日期范围为 MM-dd 格式
    private List<String> formatDateRange(List<String> dateRange) {
        List<String> formattedDates = new ArrayList<>();
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MM-dd");

        for (String dateStr : dateRange) {
            LocalDate date = LocalDate.parse(dateStr, inputFormatter);
            formattedDates.add(date.format(outputFormatter));
        }
        return formattedDates;
    }

    // 生成最近30天日期
    private List<String> generateLast30Days() {
        List<String> dates = new ArrayList<>();
        LocalDate currentDate = LocalDate.now();
        for (int i = 29; i >= 0; i--) {
            dates.add(currentDate.minusDays(i).toString());
        }
        return dates;
    }

    // 生成最近30天日期（返回LocalDate类型）
    private List<LocalDate> generateLast30DaysAsLocalDate() {
        List<LocalDate> dates = new ArrayList<>();
        LocalDate currentDate = LocalDate.now();
        for (int i = 29; i >= 0; i--) {
            dates.add(currentDate.minusDays(i));
        }
        return dates;
    }
}