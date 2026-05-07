package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 驾驶员日营运情况统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadDriverRunDayPageReqVO extends PageParam {

    @Schema(description = "统计日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", example = "24124")
    private String companyId;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    private String driverName;

    @Schema(description = "机动车驾驶证号", example = "29836")
    private String licenseId;

    @Schema(description = "驾驶员是否许可")
    private Integer isAllowPerson;

    @Schema(description = "日接单数", example = "2410")
    private Integer orderCount;

    @Schema(description = "日载客里程（公里）")
    private Double driveMile;

    @Schema(description = "日载客时间（分钟）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] driveTime;

    @Schema(description = "日营收金额（元）", example = "4188")
    private Double factPrice;

    @Schema(description = "驾驶员参营时长（分钟）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] onLineTime;

    @Schema(description = "数据录入时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}