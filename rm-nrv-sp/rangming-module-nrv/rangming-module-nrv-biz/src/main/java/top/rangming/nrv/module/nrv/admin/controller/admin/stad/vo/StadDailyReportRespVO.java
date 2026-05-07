package top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 平台统计日报Response VO")
@Data
public class StadDailyReportRespVO {

    @Schema(description = "接单平台")
    private String companyName;

    @Schema(description = "是否许可")
    private Boolean isAllowCompany;

    @Schema(description = "接单车辆总数")
    private Integer allSumVehicleCount;

    @Schema(description = "合规接单车辆数")
    private Integer allowVehicleCount;

    @Schema(description = "合规接单车辆数占比")
    private BigDecimal allowVehicleRate;

    @Schema(description = "接单驾驶员人数")
    private Integer allSumDriverCount;

    @Schema(description = "合规接单驾驶员数")
    private Integer allowDriverCount;

    @Schema(description = "合规接单驾驶员数占比")
    private BigDecimal allowDriverRate;

    @Schema(description = "总订单量")
    private Integer allOrderCount;

    @Schema(description = "单车日平均单量")
    private Integer averageVehicleOrderCount;

    @Schema(description = "人车合规接单订单数")
    private Integer allowAllOrderCount;

    @Schema(description = "合规驾驶员订单量占比")
    private BigDecimal allowDriverOrderRate;

    @Schema(description = "合规车辆订单量占比")
    private BigDecimal allowVehicleOrderRate;

    @Schema(description = "人车合规订单量占比")
    private BigDecimal allowAllRate;

    @Schema(description = "营收总金额")
    private BigDecimal allFactPrice;

    @Schema(description = "平均每单营收金额")
    private BigDecimal avgRevenuePerOrder;

    @Schema(description = "单车平均日应收金额")
    private BigDecimal avgRevenuePerVehicle;

    @Schema(description = "合规车辆营收金额")
    private BigDecimal allowVehicleFactPrice;

    @Schema(description = "未合规车辆营收金额")
    private BigDecimal noAllowVehicleFactPrice;
}
