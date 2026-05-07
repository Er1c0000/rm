package top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 订单过程分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@TenantIgnore
public class ProgressPageReqVO extends PageParam {

    @Schema(description = "发起地行政区划代码(order_create)")
    private Integer address;

    @Schema(description = "订单id（order_create）")
    private String orderId;

    @Schema(description = "公司标识（order_create）", example = "987")
    private String companyId;

    @Schema(description = "订单发起时间（order_create）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] orderTime;

    @Schema(description = "预计用车时间（order_create）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] departTime;

    @Schema(description = "预计出发地点详细地址（order_create）")
    private String departure;

    @Schema(description = "预计目的地（order_create）")
    private String destination;

    @Schema(description = "机动车驾驶证号（operate_depart）", example = "2629")
    private String licenseId;

    @Schema(description = "车辆号牌(operate_depart)")
    private String vehicleNo;

    @Schema(description = "上车时间（operate_depart）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] depTime;

    @Schema(description = "下车时间（operate_arrive）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] destTime;

    @Schema(description = "是否订单创建（1是0否）")
    private Integer isOrderCreate;

    @Schema(description = "是否订单匹配（1是0否）")
    private Integer isOrderMatch;

    @Schema(description = "是否订单取消（1是0否）")
    private Integer isOrderCancel;

    @Schema(description = "是否经营出发（1是0否）")
    private Integer isOperateDepart;

    @Schema(description = "是否经营到达（1是0否）")
    private Integer isOperateArrive;

    @Schema(description = "是否经营支付（1是0否）")
    private Integer isOperatePay;

    @Schema(description = "预留字段")
    private String reserved;

    @Schema(description = "预留字段2")
    private String reserved1;

}