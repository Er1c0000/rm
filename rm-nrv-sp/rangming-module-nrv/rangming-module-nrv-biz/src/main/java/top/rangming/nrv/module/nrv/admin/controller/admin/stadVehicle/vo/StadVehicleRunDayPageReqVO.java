package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 车辆日营运情况统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadVehicleRunDayPageReqVO extends PageParam {

    @Schema(description = "统计日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", example = "12515")
    private String companyId;

    @Schema(description = "车牌号")
    private String vehicleNo;

    @Schema(description = "车辆是否许可")
    private Integer isAllowVehicle;

    @Schema(description = "日接单数", example = "2376")
    private Integer orderCount;

    @Schema(description = "日载客里程（公里）")
    private Double driveMile;

    @Schema(description = "日载客时间（分钟）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] driveTime;

    @Schema(description = "日营收金额（元）", example = "6427")
    private Double factPrice;

    @Schema(description = "车辆在线时长（分钟）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] onLineTime;

    @Schema(description = "数据录入时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}