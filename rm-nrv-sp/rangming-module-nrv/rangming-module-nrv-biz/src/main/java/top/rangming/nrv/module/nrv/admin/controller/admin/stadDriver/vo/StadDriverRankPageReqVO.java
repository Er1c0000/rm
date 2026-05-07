package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 从业人员月排名分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadDriverRankPageReqVO extends PageParam {

    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "企业id", example = "32527")
    private String companyId;

    @Schema(description = "统计名称", example = "张三")
    private String name;

    @Schema(description = "统计数据值")
    private Double orderData;

    @Schema(description = "1.收入 2 接单  3里程", example = "1")
    private Integer type;

    @Schema(description = "类型")
    private String address;

    @Schema(description = "证件id", example = "23646")
    private String licenseId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}