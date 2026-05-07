package top.rangming.nrv.module.nrv.admin.service.stad;

import cn.hutool.json.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadBaseVehicleInfoRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadBaseVehicleInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadBase.StadBaseVehicleBrandInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadBaseVehicleInfoMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadBaseVehicleBrandInfoMapper;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;



@Service
public class StadBaseVehicleInfoServiceImpl implements StadBaseVehicleInfoService {

    @Resource
    private StadBaseVehicleInfoMapper stadBaseVehicleInfoMapper;
    @Resource
    private StadBaseVehicleBrandInfoMapper stadBaseVehicleBrandInfoMapper;

    @Override
    public StadBaseVehicleInfoRespVO getVehicleStatistics(Integer type, String address) {
        // 查询数据
        List<StadBaseVehicleInfoDO> dataList = stadBaseVehicleInfoMapper.selectByTypeAndAddress(type, address);
        List<StadBaseVehicleBrandInfoDO> brandList = stadBaseVehicleBrandInfoMapper.selectByTypeAndAddress(type, address);

        System.out.println("车辆品牌数据\n");
        System.out.println(brandList);

        StadBaseVehicleInfoRespVO result = new StadBaseVehicleInfoRespVO();

// 构造 fuel 数据 - 只区分新能源车和燃油车，近6个月数据
        StadBaseVehicleInfoRespVO.FuelData fuelData = new StadBaseVehicleInfoRespVO.FuelData();
        List<Integer> fuelList = new ArrayList<>();     // 燃油车
        List<Integer> energyList = new ArrayList<>();   // 新能源车
        List<String> xDataList = new ArrayList<>();

// 获取近6个月的月份数据
        Calendar calendar = Calendar.getInstance();
        int currentYear = calendar.get(Calendar.YEAR);
        int currentMonth = calendar.get(Calendar.MONTH) + 1;

        for (int i = 5; i >= 0; i--) {
            int year = currentYear;
            int month = currentMonth - i;
            if (month <= 0) {
                month += 12;
                year--;
            }
            String monthStr = year + "-" + (month < 10 ? "0" + month : month);
            xDataList.add(monthStr);
        }

// 将查询结果按月份分组
        Map<String, StadBaseVehicleInfoDO> monthlyData = new HashMap<>();
        for (StadBaseVehicleInfoDO item : dataList) {
            String monthKey = formatShowDate(item.getShowDate());
            monthlyData.put(monthKey, item);
        }

// 填充近6个月的数据，如果没有数据则为0
        for (String month : xDataList) {
            StadBaseVehicleInfoDO item = monthlyData.getOrDefault(month, new StadBaseVehicleInfoDO());
            fuelList.add(item.getFuelCount() != null ? item.getFuelCount() : 0);
            energyList.add(item.getNewEnergyCount() != null ? item.getNewEnergyCount() : 0);
        }

        fuelData.setFuelList(fuelList);
        fuelData.setEnergyList(energyList);
        fuelData.setXData(xDataList);
        result.setFuel(fuelData);


        // 构造 brand 数据 - 使用品牌表的数据，只展示前10名，其他合并为"其他"
        StadBaseVehicleInfoRespVO.BrandData brandData = new StadBaseVehicleInfoRespVO.BrandData();
        List<Integer> brandValues = new ArrayList<>();
        List<String> brandNames = new ArrayList<>();

        if (brandList == null || brandList.isEmpty()) {
            // 没有品牌数据时，添加“无品牌”项
            brandValues.add(0);
            brandNames.add("无品牌");
        } else {
            processBrandData(brandList, brandValues, brandNames);
        }

        brandData.setData(brandValues);
        brandData.setXData(brandNames);
        result.setBrand(brandData);

// 构造 age 数据 - 使用最新一条车辆基础数据
        StadBaseVehicleInfoRespVO.AgeData ageData = new StadBaseVehicleInfoRespVO.AgeData();
        List<Integer> ageValues = new ArrayList<>();
        List<String> ageNames = new ArrayList<>();

// 默认初始化所有分类
        ageNames.add("1年以下");
        ageNames.add("1-2年");
        ageNames.add("2-3年");
        ageNames.add("3-4年");
        ageNames.add("4年以上");

// 如果有数据，则使用最新一条；否则全部设为0
        if (!dataList.isEmpty()) {
            StadBaseVehicleInfoDO latest = dataList.get(dataList.size() - 1);
            ageValues.add(latest.getAge0() != null ? latest.getAge0() : 0);
            ageValues.add(latest.getAge12() != null ? latest.getAge12() : 0);
            ageValues.add(latest.getAge23() != null ? latest.getAge23() : 0);
            ageValues.add(latest.getAge34() != null ? latest.getAge34() : 0);
            ageValues.add(latest.getAge4() != null ? latest.getAge4() : 0);
        } else {
            // 没有数据时，全部设为0
            ageValues.add(0);
            ageValues.add(0);
            ageValues.add(0);
            ageValues.add(0);
            ageValues.add(0);
        }

        ageData.setData(ageValues);
        ageData.setXData(ageNames);
        result.setAge(ageData);


        return result;
    }

    /**
     * 处理品牌数据：排序并合并为前10名+其他
     */
    private void processBrandData(List<StadBaseVehicleBrandInfoDO> brandList,
                                  List<Integer> brandValues,
                                  List<String> brandNames) {
        if (brandList == null || brandList.isEmpty()) {
            return;
        }

        // 创建品牌信息列表用于排序
        List<BrandInfo> brandInfoList = new ArrayList<>();
        for (StadBaseVehicleBrandInfoDO brand : brandList) {
            String brandName = brand.getBrandName() != null ? brand.getBrandName() : "未知";
            Integer brandCount = brand.getBrandCount() != null ? brand.getBrandCount() : 0;
            brandInfoList.add(new BrandInfo(brandName, brandCount));
        }

        // 按数量从大到小排序
        brandInfoList.sort((a, b) -> b.getCount().compareTo(a.getCount()));

        // 取前10名
        int topCount = Math.min(10, brandInfoList.size());
        int otherCount = 0;

        // 添加前10名
        for (int i = 0; i < topCount; i++) {
            BrandInfo brandInfo = brandInfoList.get(i);
            brandValues.add(brandInfo.getCount());
            brandNames.add(brandInfo.getName());
        }

        // 计算其他品牌的总和
        for (int i = topCount; i < brandInfoList.size(); i++) {
            otherCount += brandInfoList.get(i).getCount();
        }

        // 如果有其他品牌，添加"其他"项
        if (otherCount > 0) {
            brandValues.add(otherCount);
            brandNames.add("其他");
        }
    }

    /**
     * 品牌信息内部类
     */
    @Data
    @AllArgsConstructor
    private static class BrandInfo {
        private String name;
        private Integer count;
    }

    /**
     * 格式化显示日期
     */
    private String formatShowDate(Long showDate) {
        if (showDate == null) {
            return "";
        }

        try {
            String dateStr = String.valueOf(showDate);
            if (dateStr.length() == 6) {
                return dateStr.substring(0, 4) + "-" + dateStr.substring(4, 6);
            } else if (dateStr.length() == 8) {
                return dateStr.substring(0, 4) + "-" + dateStr.substring(4, 6);
            } else {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
                return sdf.format(new Date(showDate));
            }
        } catch (Exception e) {
            return String.valueOf(showDate);
        }
    }
}



