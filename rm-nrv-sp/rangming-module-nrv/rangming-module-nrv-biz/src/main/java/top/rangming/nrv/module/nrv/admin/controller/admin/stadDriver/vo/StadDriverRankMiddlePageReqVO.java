package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 从业人员月排名中间处理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadDriverRankMiddlePageReqVO extends PageParam {

    @Schema(description = "统计日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] payDate;

    @Schema(description = "上车位置行政区划编号")
    private String address;

    @Schema(description = "企业标识", example = "4163")
    private String companyId;

    @Schema(description = "驾驶证号", example = "2797")
    private String licenseId;

    @Schema(description = "驾驶员姓名", example = "张三")
    private String driverName;

    @Schema(description = "单日接单量", example = "32564")
    private Integer orderCount;

    @Schema(description = "单日载客里程")
    private Double driveMile;

    @Schema(description = "单日实收金额", example = "31045")
    private Double factPrice;

    @Schema(description = "处理时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}