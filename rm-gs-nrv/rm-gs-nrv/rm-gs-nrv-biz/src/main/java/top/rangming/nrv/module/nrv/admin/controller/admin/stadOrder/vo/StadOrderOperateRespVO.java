package top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 营运订单数据统计分析 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadOrderOperateRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1067")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "统计日期（形式：yyyyMM、yyyyMMdd）")
    @ExcelProperty("统计日期（形式：yyyyMM、yyyyMMdd）")
    private Long showDate;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "公司标识", example = "13962")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "企业是否许可（1、许可；2、未许可）", example = "2")
    @ExcelProperty("企业是否许可（1、许可；2、未许可）")
    private Integer companyAllowType;

    @Schema(description = "订单总数（单）", example = "23159")
    @ExcelProperty("订单总数（单）")
    private Integer orderCount;

    @Schema(description = "营收总额（元）", example = "30812")
    @ExcelProperty("营收总额（元）")
    private Double factPrice;

    @Schema(description = "里程总数（公里）")
    @ExcelProperty("里程总数（公里）")
    private Double driveMile;

    @Schema(description = "载客时间（分）")
    @ExcelProperty("载客时间（分）")
    private Double driveTime;

    @Schema(description = "空驶里程")
    @ExcelProperty("空驶里程")
    private Double waitMile;

    @Schema(description = "许可车辆订单总数", example = "10365")
    @ExcelProperty("许可车辆订单总数")
    private Integer allowVehicleOrderCount;

    @Schema(description = "许可车辆营收总额", example = "8815")
    @ExcelProperty("许可车辆营收总额")
    private Double allowVehicleFactPrice;

    @Schema(description = "许可车辆里程总数")
    @ExcelProperty("许可车辆里程总数")
    private Double allowVehicleDriveMile;

    @Schema(description = "许可车辆载客时间（分）")
    @ExcelProperty("许可车辆载客时间（分）")
    private Double allowVehicleDriveTime;

    @Schema(description = "许可车辆空驶里程")
    @ExcelProperty("许可车辆空驶里程")
    private Double allowVehicleWaitMile;

    @Schema(description = "许可驾驶员订单总数", example = "12430")
    @ExcelProperty("许可驾驶员订单总数")
    private Integer allowDriverOrderCount;

    @Schema(description = "许可驾驶员营收总额", example = "11848")
    @ExcelProperty("许可驾驶员营收总额")
    private Double allowDriverFactPrice;

    @Schema(description = "许可驾驶员里程总数")
    @ExcelProperty("许可驾驶员里程总数")
    private Double allowDriverDriveMile;

    @Schema(description = "许可驾驶员载客时间（分）")
    @ExcelProperty("许可驾驶员载客时间（分）")
    private Double allowDriverDriveTime;

    @Schema(description = "许可驾驶员空驶里程")
    @ExcelProperty("许可驾驶员空驶里程")
    private Double allowDriverWaitMile;

    @Schema(description = "双许可订单总数", example = "11020")
    @ExcelProperty("双许可订单总数")
    private Integer allAllowOrderCount;

    @Schema(description = "双许可营收总额", example = "6526")
    @ExcelProperty("双许可营收总额")
    private Double allAllowFactPrice;

    @Schema(description = "双许可里程总数")
    @ExcelProperty("双许可里程总数")
    private Double allAllowDriveMile;

    @Schema(description = "双许可载客时间（分）")
    @ExcelProperty("双许可载客时间（分）")
    private Double allAllowDriveTime;

    @Schema(description = "双许可（人或车）空驶里程")
    @ExcelProperty("双许可（人或车）空驶里程")
    private Double allAllowWaitMile;

    @Schema(description = "未许可车辆订单总数", example = "2922")
    @ExcelProperty("未许可车辆订单总数")
    private Integer noAllowVehicleOrderCount;

    @Schema(description = "未许可车辆营收总额", example = "8476")
    @ExcelProperty("未许可车辆营收总额")
    private Double noAllowVehicleFactPrice;

    @Schema(description = "未许可车辆里程总数")
    @ExcelProperty("未许可车辆里程总数")
    private Double noAllowVehicleDriveMile;

    @Schema(description = "未许可车辆载客时间（分）")
    @ExcelProperty("未许可车辆载客时间（分）")
    private Double noAllowVehicleDriveTime;

    @Schema(description = "未许可车辆空驶里程")
    @ExcelProperty("未许可车辆空驶里程")
    private Double noAllowVehicleWaitMile;

    @Schema(description = "未许可驾驶员订单总数", example = "12925")
    @ExcelProperty("未许可驾驶员订单总数")
    private Integer noAllowDriverOrderCount;

    @Schema(description = "未许可驾驶员营收总额", example = "30840")
    @ExcelProperty("未许可驾驶员营收总额")
    private Double noAllowDriverFactPrice;

    @Schema(description = "未许可驾驶员里程总数")
    @ExcelProperty("未许可驾驶员里程总数")
    private Double noAllowDriverDriveMile;

    @Schema(description = "未许可驾驶员载客时间（分）")
    @ExcelProperty("未许可驾驶员载客时间（分）")
    private Double noAllowDriverDriveTime;

    @Schema(description = "未许可驾驶员空驶里程")
    @ExcelProperty("未许可驾驶员空驶里程")
    private Double noAllowDriverWaitMile;

    @Schema(description = "双未许可订单总数", example = "8239")
    @ExcelProperty("双未许可订单总数")
    private Integer noAllAllowOrderCount;

    @Schema(description = "双未许可营收总额", example = "26418")
    @ExcelProperty("双未许可营收总额")
    private Double noAllAllowFactPrice;

    @Schema(description = "双未许可里程总数")
    @ExcelProperty("双未许可里程总数")
    private Double noAllAllowDriveMile;

    @Schema(description = "双未许可载客时间（分）")
    @ExcelProperty("双未许可载客时间（分）")
    private Double noAllAllowDriveTime;

    @Schema(description = "双未许可（人或车）空驶里程")
    @ExcelProperty("双未许可（人或车）空驶里程")
    private Double noAllAllowWaitMile;

    @Schema(description = "接单驾驶员数", example = "175")
    @ExcelProperty("接单驾驶员数")
    private Integer driverCount;

    @Schema(description = "接单车辆数", example = "8388")
    @ExcelProperty("接单车辆数")
    private Integer vehicleCount;

    @Schema(description = "接单许可驾驶员数", example = "32645")
    @ExcelProperty("接单许可驾驶员数")
    private Integer allowDriverCount;

    @Schema(description = "接单许可车辆数", example = "30335")
    @ExcelProperty("接单许可车辆数")
    private Integer allowVehicleCount;

    @Schema(description = "数据录入时间")
    @ExcelProperty("数据录入时间")
    private LocalDateTime createTime;

}