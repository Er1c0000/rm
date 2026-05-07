package top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 经营支付新增/修改 Request VO")
@Data
public class OperatePaySaveReqVO {

    @Schema(description = "支付id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1306")
    private Long id;

    @Schema(description = "公司标识", example = "403")
    private String companyId;

    @Schema(description = "订单编号", example = "5562")
    private String orderId;

    @Schema(description = "上车位置行政区划编号")
    private Integer onArea;

    @Schema(description = "机动车驾驶员姓名", example = "芋艿")
    private String driverName;

    @Schema(description = "机动车驾驶证号", example = "26912")
    private String licenseId;

    @Schema(description = "运价类型编码", example = "2")
    private String fareType;

    @Schema(description = "车辆号牌")
    private String vehicleNo;

    @Schema(description = "预计上车时间")
    private Long bookDepTime;

    @Schema(description = "等待时间")
    private Integer waitTime;

    @Schema(description = "车辆出发经度")
    private Long depLongitude;

    @Schema(description = "车辆出发纬度")
    private Long depLatitude;

    @Schema(description = "上车地点")
    private String depArea;

    @Schema(description = "上车时间")
    private Long depTime;

    @Schema(description = "车辆到达经度")
    private Long destLongitude;

    @Schema(description = "车辆到达纬度")
    private Long destLatitude;

    @Schema(description = "下车地点")
    private String destArea;

    @Schema(description = "下车时间")
    private Long destTime;

    @Schema(description = "预定车型")
    private String bookModel;

    @Schema(description = "实际使用车型")
    private String model;

    @Schema(description = "载客里程")
    private Double driveMile;

    @Schema(description = "载客时间（单位：秒）")
    private Integer driveTime;

    @Schema(description = "空驶里程（单位：km）")
    private Double waitMile;

    @Schema(description = "实收金额（单位：元）", example = "23469")
    private Double factPrice;

    @Schema(description = "应收金额（单位：元）", example = "13786")
    private BigDecimal price;

    @Schema(description = "现金支付金额（单位：元）", example = "9386")
    private BigDecimal cashPrice;

    @Schema(description = "电子支付机构", example = "赵六")
    private String lineName;

    @Schema(description = "电子支付金额（单位：元）", example = "24027")
    private BigDecimal linePrice;

    @Schema(description = "POS机支付机构", example = "李四")
    private String posName;

    @Schema(description = "POS机支付金额（单位：元）", example = "9954")
    private BigDecimal posPrice;

    @Schema(description = "优惠金额（单位：元）", example = "14131")
    private BigDecimal benfitPrice;

    @Schema(description = "预约服务费（单位：元）")
    private BigDecimal bookTip;

    @Schema(description = "附加费（单位：元）")
    private BigDecimal passengerTip;

    @Schema(description = "高峰时段时间加价金额（单位：元）", example = "1648")
    private BigDecimal peakUpPrice;

    @Schema(description = "夜间时段里程加价金额（单位：元）", example = "4262")
    private BigDecimal nightUpPrice;

    @Schema(description = "远途加价金额（单位：元）", example = "790")
    private BigDecimal farUpPrice;

    @Schema(description = "其他加价金额（单位：元）", example = "10746")
    private BigDecimal otherUpPrice;

    @Schema(description = "结算状态数据取值有效范围（0：未结算1：已结算2：未知）")
    private String payState;

    @Schema(description = "乘客结算时间")
    private Long payTime;

    @Schema(description = "订单完成时间")
    private Long orderMatchTime;

    @Schema(description = "发票状态数据取值有效范围（0：未开票1：已开票2：未知）", example = "1")
    private String invoiceStatus;

    @Schema(description = "保留字段")
    private String reserved;

    @Schema(description = "数据插入时间")
    private LocalDateTime insertTime;

}