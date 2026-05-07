package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 以企业维度的驾驶员均运营情况月报分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadDriverCompanyOrderSumMonthPageReqVO extends PageParam {

    @Schema(description = "统计时间月")
    private Long showMonth;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "企业标识", example = "26866")
    private String companyId;

    @Schema(description = "驾驶员id", example = "17554")
    private String licenseId;

    @Schema(description = "驾驶员姓名", example = "李四")
    private String driverName;

    @Schema(description = "当月订单总数", example = "8614")
    private Integer allOrderCount;

    @Schema(description = "当月里程总数")
    private Double allDriverMile;

    @Schema(description = "当月营收总数", example = "31036")
    private Double allFactPrice;

    @Schema(description = "接单天数")
    private Integer orderDay;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}