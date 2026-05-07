package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 车辆月营收情况统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadVehicleMonthRevenuePageReqVO extends PageParam {

    @Schema(description = "统计日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", example = "29618")
    private String companyId;

    @Schema(description = "车牌号")
    private String vehicleNo;

    @Schema(description = "车辆是否许可")
    private Integer isAllowVehicle;

    @Schema(description = "月接单数", example = "14446")
    private Integer orderCount;

    @Schema(description = "月载客里程")
    private Double driveMile;

    @Schema(description = "月载客时间（分钟）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] driveTime;

    @Schema(description = "月营收金额", example = "17521")
    private Double factPrice;

    @Schema(description = "数据录入时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}