package top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 平台车辆品牌统计分析月分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadBaseVehicleBrandInfoPageReqVO extends PageParam {

    @Schema(description = "统计时间月")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "许可类型（2、所有车辆，4、许可车辆，7、未许可车辆）", example = "1")
    private Integer type;

    @Schema(description = "所属公司", example = "2232")
    private String companyId;

    @Schema(description = "车辆品牌名称", example = "王五")
    private String brandName;

    @Schema(description = "车辆品牌数量", example = "18225")
    private Integer brandCount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}