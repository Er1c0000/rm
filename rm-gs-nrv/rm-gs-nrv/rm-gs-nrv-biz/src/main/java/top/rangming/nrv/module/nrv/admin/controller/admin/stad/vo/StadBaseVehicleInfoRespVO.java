// StadBaseVehicleInfoRespVO.java
package top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Schema(description = "管理后台 - 平台车辆统计分析 Response VO")
@Data
public class StadBaseVehicleInfoRespVO {
    private FuelData fuel;
    private BrandData brand;
    private AgeData age;

    @Data
    public static class FuelData {
        private List<Integer> fuelList;      // 燃油车数量（近6个月）
        private List<Integer> energyList;    // 新能源车数量（近6个月）
        private List<String> xData;          // 月份数据（近6个月）
    }

    @Data
    public static class BrandData {
        private List<Integer> data;          // 品牌数量
        private List<String> xData;          // 品牌名称
    }

    @Data
    public static class AgeData {
        private List<Integer> data;          // 车龄数量
        private List<String> xData;          // 车龄分类
    }
}
