package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 非法驾驶员数和车辆数统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadVehDriverIllegalSumPageReqVO extends PageParam {

    @Schema(description = "按天")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "企业id", example = "1353")
    private String companyId;

    @Schema(description = "企业名称", example = "李四")
    private String companyName;

    @Schema(description = "车辆数", example = "24635")
    private Integer vehicleCount;

    @Schema(description = "驾驶员数", example = "18087")
    private Integer driverCount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}