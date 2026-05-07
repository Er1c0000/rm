package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 行政审批驾驶员年龄汇总分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadAdlDriverYearPageReqVO extends PageParam {

    @Schema(description = "按天")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "18岁以下")
    private Integer age017;

    @Schema(description = "18到28岁")
    private Integer age1828;

    @Schema(description = "29到38岁")
    private Integer age2938;

    @Schema(description = "39到48岁")
    private Integer age3948;

    @Schema(description = "49到58岁")
    private Integer age4958;

    @Schema(description = "59岁以上")
    private Integer age59;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}