package top.rangming.nrv.module.nrv.admin.service.stad;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadBaseDriverInfoRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadBaseDriverInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadBaseDriverInfoMapper;

import java.text.SimpleDateFormat;
import java.util.*;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 平台驾驶员统计分析月 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadBaseDriverInfoServiceImpl implements StadBaseDriverInfoService {

    @Resource
    private StadBaseDriverInfoMapper stadBaseDriverInfoMapper;

    @Override
    public StadBaseDriverInfoRespVO getDriverStatistics(Integer type, String address) {
        // 查询数据（根据实际业务逻辑调整）
        List<StadBaseDriverInfoDO> dataList = stadBaseDriverInfoMapper.selectByTypeAndAddress(type, address);

        StadBaseDriverInfoRespVO result = new StadBaseDriverInfoRespVO();

        // 构造 driver 数据 - 展示近半年每月的总人数
        StadBaseDriverInfoRespVO.DriverData driverData = new StadBaseDriverInfoRespVO.DriverData();
        List<Integer> driverCountList = new ArrayList<>();
        List<String> xDataList = new ArrayList<>();

        // 获取当前日期和近半年的月份
        Calendar calendar = Calendar.getInstance();
        int currentYear = calendar.get(Calendar.YEAR);
        int currentMonth = calendar.get(Calendar.MONTH) + 1; // 月份从0开始，所以+1

        // 创建近半年的月份列表
        for (int i = 5; i >= 0; i--) {
            int year = currentYear;
            int month = currentMonth - i;

            if (month <= 0) {
                month += 12;
                year--;
            }

            xDataList.add(year + "-" + (month < 10 ? "0" + month : month));
        }

        // 将查询结果按月份分组
        Map<String, Integer> monthlyCounts = new HashMap<>();
        for (StadBaseDriverInfoDO item : dataList) {
            String monthKey = formatShowDate(item.getShowDate());
            monthlyCounts.put(monthKey, item.getDriverCount());
        }

        // 填充近半年的数据，如果没有数据则为0
        for (String month : xDataList) {
            driverCountList.add(monthlyCounts.getOrDefault(month, 0));
        }

        driverData.setData(driverCountList);
        driverData.setXData(xDataList);
        result.setDriver(driverData);

        // 获取最新数据项（如果存在）
        StadBaseDriverInfoDO latest = dataList.isEmpty() ? null : dataList.get(dataList.size() - 1);

        // 构造 sex 数据 - 当无数据时默认为0
        List<StadBaseDriverInfoRespVO.NameValue> sexList = new ArrayList<>();
        sexList.add(new StadBaseDriverInfoRespVO.NameValue("男",
                String.valueOf(latest != null ? latest.getSexManCount() : 0)));
        sexList.add(new StadBaseDriverInfoRespVO.NameValue("女",
                String.valueOf(latest != null ? latest.getSexWomanCount() : 0)));
        result.setSex(sexList);

        // 构造 taxi 数据 - 当无数据时默认为0
        List<StadBaseDriverInfoRespVO.NameValue> taxiList = new ArrayList<>();
        taxiList.add(new StadBaseDriverInfoRespVO.NameValue("普通从业人员",
                String.valueOf(latest != null ? latest.getNoTaxiCount() : 0)));
        taxiList.add(new StadBaseDriverInfoRespVO.NameValue("原巡游出租车驾驶员",
                String.valueOf(latest != null ? latest.getTaxiCount() : 0)));
        result.setTaxi(taxiList);

        // 构造 age 数据 - 当无数据时各年龄段默认为0
        StadBaseDriverInfoRespVO.AgeData ageData = new StadBaseDriverInfoRespVO.AgeData();
        StadBaseDriverInfoRespVO.AgeDetail ageDetail = new StadBaseDriverInfoRespVO.AgeDetail();

        List<Integer> ageValues = new ArrayList<>();
        if (latest != null) {
            ageValues.add(latest.getAge1824Count());
            ageValues.add(latest.getAge2534Count());
            ageValues.add(latest.getAge3544Count());
            ageValues.add(latest.getAge4554Count());
            ageValues.add(latest.getAge55Count());
        } else {
            // 当无数据时，各年龄段默认为0
            for (int i = 0; i < 5; i++) {
                ageValues.add(0);
            }
        }

        ageDetail.setValue(ageValues);
        ageData.setData(Collections.singletonList(ageDetail));

        // 计算最大值
        Integer maxCount = ageValues.stream().max(Integer::compareTo).orElse(0);
        ageData.setMaxCount(maxCount);

        result.setAge(ageData);

        return result;
    }

    /**
     * 格式化显示日期
     * @param showDate 日期（假设是 YYYYMM 格式的数字，如 202509）
     * @return 格式化后的日期字符串，如 "2025-09"
     */
    private String formatShowDate(Long showDate) {
        if (showDate == null) {
            return "";
        }

        try {
            String dateStr = String.valueOf(showDate);
            if (dateStr.length() == 6) {
                // 假设格式是 YYYYMM
                return dateStr.substring(0, 4) + "-" + dateStr.substring(4, 6);
            } else if (dateStr.length() == 8) {
                // 假设格式是 YYYYMMDD
                return dateStr.substring(0, 4) + "-" + dateStr.substring(4, 6);
            } else {
                // 如果是时间戳格式
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
                return sdf.format(new Date(showDate));
            }
        } catch (Exception e) {
            return String.valueOf(showDate);
        }
    }
}
