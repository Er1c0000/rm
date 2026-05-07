package top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 订单和时长维度统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadOrderDistributionRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14752")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "按天")
    @ExcelProperty("按天")
    private Long showDate;

    @Schema(description = "车辆接单0到5单")
    @ExcelProperty("车辆接单0到5单")
    private Integer vehicleOrder05;

    @Schema(description = "车辆接单6到10单")
    @ExcelProperty("车辆接单6到10单")
    private Integer vehicleOrder610;

    @Schema(description = "车辆接单11到15单")
    @ExcelProperty("车辆接单11到15单")
    private Integer vehicleOrder1115;

    @Schema(description = "车辆接单16到20单")
    @ExcelProperty("车辆接单16到20单")
    private Integer vehicleOrder1620;

    @Schema(description = "车辆接单20单以上")
    @ExcelProperty("车辆接单20单以上")
    private Integer vehicleOrder21;

    @Schema(description = "驾驶员接单0到5单")
    @ExcelProperty("驾驶员接单0到5单")
    private Integer driverOrder05;

    @Schema(description = "驾驶员接单6到10单")
    @ExcelProperty("驾驶员接单6到10单")
    private Integer driverOrder610;

    @Schema(description = "驾驶员接单11到15单")
    @ExcelProperty("驾驶员接单11到15单")
    private Integer driverOrder1115;

    @Schema(description = "驾驶员接单15单以上")
    @ExcelProperty("驾驶员接单15单以上")
    private Integer driverOrder1620;

    @Schema(description = "驾驶员接单20单以上")
    @ExcelProperty("驾驶员接单20单以上")
    private Integer driverOrder21;

    @Schema(description = "接单车辆总数", example = "30768")
    @ExcelProperty("接单车辆总数")
    private Integer vehicleCount;

    @Schema(description = "车辆载客时长0到2小时")
    @ExcelProperty("车辆载客时长0到2小时")
    private Integer vehicleTimeCount02;

    @Schema(description = "车辆载客时长2到4小时")
    @ExcelProperty("车辆载客时长2到4小时")
    private Integer vehicleTimeCount24;

    @Schema(description = "车辆载客时长4到6小时")
    @ExcelProperty("车辆载客时长4到6小时")
    private Integer vehicleTimeCount46;

    @Schema(description = "车辆载客时长6到8小时")
    @ExcelProperty("车辆载客时长6到8小时")
    private Integer vehicleTimeCount68;

    @Schema(description = "车辆载客时长8到10小时")
    @ExcelProperty("车辆载客时长8到10小时")
    private Integer vehicleTimeCount810;

    @Schema(description = "车辆载客时长10小时以上")
    @ExcelProperty("车辆载客时长10小时以上")
    private Integer vehicleTimeCount10;

    @Schema(description = "接单驾驶员总数", example = "19628")
    @ExcelProperty("接单驾驶员总数")
    private Integer driverCount;

    @Schema(description = "驾驶员载客时长0到2小时")
    @ExcelProperty("驾驶员载客时长0到2小时")
    private Integer driverTimeCount02;

    @Schema(description = "驾驶员载客时长2到4小时")
    @ExcelProperty("驾驶员载客时长2到4小时")
    private Integer driverTimeCount24;

    @Schema(description = "驾驶员载客时长4到6小时")
    @ExcelProperty("驾驶员载客时长4到6小时")
    private Integer driverTimeCount46;

    @Schema(description = "驾驶员载客时长6到8小时")
    @ExcelProperty("驾驶员载客时长6到8小时")
    private Integer driverTimeCount68;

    @Schema(description = "驾驶员载客时长8到10小时")
    @ExcelProperty("驾驶员载客时长8到10小时")
    private Integer driverTimeCount810;

    @Schema(description = "驾驶员载客时长10小时以上")
    @ExcelProperty("驾驶员载客时长10小时以上")
    private Integer driverTimeCount10;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}