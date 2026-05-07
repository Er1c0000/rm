package top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 城市支付订单月数据统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadOperatePayMonthPageReqVO extends PageParam {

    @Schema(description = "展示日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "公司id", example = "1785")
    private String companyId;

    @Schema(description = "公司名称简称", example = "李四")
    private String companyName;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "企业是否许可 1为许可，2为不许可")
    private Integer isAllowCompany;

    @Schema(description = "接单车辆总数", example = "15814")
    private Integer allSumVehicleCount;

    @Schema(description = "许可接单车辆总数", example = "31779")
    private Integer allowVehicleCount;

    @Schema(description = "未许可接单车辆总数", example = "1268")
    private Integer noAllowVehicleCount;

    @Schema(description = "接单驾驶员总数", example = "21415")
    private Integer allSumDriverCount;

    @Schema(description = "许可接单驾驶员总数", example = "14816")
    private Integer allowDriverCount;

    @Schema(description = "未许可接单驾驶员总数", example = "24059")
    private Integer noAllowDriverCount;

    @Schema(description = "订单总数", example = "22671")
    private Integer allOrderCount;

    @Schema(description = "双许可订单总数", example = "17671")
    private Integer allowAllOrderCount;

    @Schema(description = "双未许可订单总数", example = "7863")
    private Integer allNoAllowOrderCount;

    @Schema(description = "许可车辆订单总数", example = "21200")
    private Integer allowDriverOrderCount;

    @Schema(description = "许可驾驶员订单总数", example = "2656")
    private Integer allowVehicleOrderCount;

    @Schema(description = "营收总额", example = "18667")
    private Double allFactPrice;

    @Schema(description = "空驶里程总数")
    private Double allWaitMile;

    @Schema(description = "载客里程总数")
    private Double allDriveMile;

    @Schema(description = "载客时间总数")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Double[] allDriveTime;

    @Schema(description = "部平台传输车辆总数", example = "1095")
    private Integer allBaseVehicleCount;

    @Schema(description = "取消的订单总数", example = "28985")
    private Integer allCancelOrderCount;

    @Schema(description = "当天出车车辆总数", example = "29602")
    private Integer allDayVehicleCount;

    @Schema(description = "许可车辆营收金额", example = "4702")
    private Double allowVehicleFactPrice;

    @Schema(description = "未许可车辆营收金额", example = "17048")
    private Double noAllowVehicleFactPrice;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}