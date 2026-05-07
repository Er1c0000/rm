package top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.nrv.framework.common.pojo.PageParam;

import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class OperatePayPageReqVO extends PageParam {

    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

    /**
     * 订单号
     */
    private String orderId;

    /**
     * 驾驶证号
     */
    private String licenseId;

    /**
     * 车牌号
     */
    private String vehicleNo;

    /**
     * 上车行政区划编号
     */
    private Integer onArea;

    /**
     * 预计上车时间/开始时间
     */
    private LocalDateTime startTime;

    /**
     * 预计上车时间/结束时间
     */
    private LocalDateTime endTime;

    /**
     * 支付状态（0：未结算，1：已结算，2：未知）
     */
    private String payState;

    /**
     * 车型（预定车型或实际车型）
     */
    private String model;

    /**
     * 出发地关键词
     */
    private String depArea;

    /**
     * 目的地关键词
     */
    private String destArea;

    /**
     * 支付时间
     */
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] payTime;

    /**
     * 是否是正在进行的订单
     */
    private String current;

    /**
     * 驾驶员姓名
     */
    private String driverName;
}
