package top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 营运车辆信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AdlVehiclePageReqVO extends PageParam {

    @Schema(description = "车辆号牌")
    private String plateNo;

    @Schema(description = "经营范围")
    private String businessScope;

    @Schema(description = "运输证字号")
    private String transportCertNo;

    @Schema(description = "有效起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;

    @Schema(description = "有效截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;

    @Schema(description = "注册地行政区划代码")
    private Integer regionCode;

    @Schema(description = "状态（0正常 1停用）", example = "1")
    private Integer status;

}