package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 乘客服务满意度统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadRatedPassengerSumPageReqVO extends PageParam {

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", example = "17616")
    private String companyId;

    @Schema(description = "统计日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "不满意(服务满意度0分)")
    private Integer serviceScore0;

    @Schema(description = "满意(服务满意度1-3分)")
    private Integer serviceScore1;

    @Schema(description = "非常满意(服务满意度4-5分)")
    private Integer serviceScore2;

    @Schema(description = "不满意(驾驶员满意度0分)")
    private Integer driverScore0;

    @Schema(description = "满意(驾驶员满意度1-3分)")
    private Integer driverScore1;

    @Schema(description = "非常满意(驾驶员满意度4-5分)")
    private Integer driverScore2;

    @Schema(description = "不满意(车辆满意度0分)")
    private Integer vehicleScore0;

    @Schema(description = "满意(车辆满意度1-3分)")
    private Integer vehicleScore1;

    @Schema(description = "非常满意(车辆满意度4-5分)")
    private Integer vehicleScore2;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}