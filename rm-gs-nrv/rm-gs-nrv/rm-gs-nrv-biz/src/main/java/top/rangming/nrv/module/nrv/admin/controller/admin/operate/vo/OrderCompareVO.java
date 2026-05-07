package top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 订单对比返回VO
 */
@Data
@Schema(description = "订单对比信息")
public class OrderCompareVO {

    @Schema(description = "出发时间")
    private String depTime;

    @Schema(description = "订单号")
    private String orderId;

    @Schema(description = "驾驶员资质状态")
    private Boolean driverStatus;

    @Schema(description = "车辆资质状态")
    private Boolean vehicleStatus;

    @Schema(description = "公司ID")
    private String companyId;

    @Schema(description = "当日订单总数（仅按公司查询时有值）")
    private Integer totalCount;

    @Schema(description = "当天的起止时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] orderTime;
}
