package top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 订单和时长维度统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadOrderDistributionPageReqVO extends PageParam {

    @Schema(description = "按天")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "车辆接单0到5单")
    private Integer vehicleOrder05;

    @Schema(description = "车辆接单6到10单")
    private Integer vehicleOrder610;

    @Schema(description = "车辆接单11到15单")
    private Integer vehicleOrder1115;

    @Schema(description = "车辆接单16到20单")
    private Integer vehicleOrder1620;

    @Schema(description = "车辆接单20单以上")
    private Integer vehicleOrder21;

    @Schema(description = "驾驶员接单0到5单")
    private Integer driverOrder05;

    @Schema(description = "驾驶员接单6到10单")
    private Integer driverOrder610;

    @Schema(description = "驾驶员接单11到15单")
    private Integer driverOrder1115;

    @Schema(description = "驾驶员接单15单以上")
    private Integer driverOrder1620;

    @Schema(description = "驾驶员接单20单以上")
    private Integer driverOrder21;

    @Schema(description = "接单车辆总数", example = "30768")
    private Integer vehicleCount;

    @Schema(description = "车辆载客时长0到2小时")
    private Integer vehicleTimeCount02;

    @Schema(description = "车辆载客时长2到4小时")
    private Integer vehicleTimeCount24;

    @Schema(description = "车辆载客时长4到6小时")
    private Integer vehicleTimeCount46;

    @Schema(description = "车辆载客时长6到8小时")
    private Integer vehicleTimeCount68;

    @Schema(description = "车辆载客时长8到10小时")
    private Integer vehicleTimeCount810;

    @Schema(description = "车辆载客时长10小时以上")
    private Integer vehicleTimeCount10;

    @Schema(description = "接单驾驶员总数", example = "19628")
    private Integer driverCount;

    @Schema(description = "驾驶员载客时长0到2小时")
    private Integer driverTimeCount02;

    @Schema(description = "驾驶员载客时长2到4小时")
    private Integer driverTimeCount24;

    @Schema(description = "驾驶员载客时长4到6小时")
    private Integer driverTimeCount46;

    @Schema(description = "驾驶员载客时长6到8小时")
    private Integer driverTimeCount68;

    @Schema(description = "驾驶员载客时长8到10小时")
    private Integer driverTimeCount810;

    @Schema(description = "驾驶员载客时长10小时以上")
    private Integer driverTimeCount10;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}