package top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 平台驾驶员统计分析月分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadBaseDriverInfoPageReqVO extends PageParam {

    @Schema(description = "统计时间月")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "许可类型（3、所有驾驶员，5、许可驾驶员，8，未许可驾驶员）", example = "1")
    private Integer type;

    @Schema(description = "所属公司", example = "24964")
    private String companyId;

    @Schema(description = "年龄大于等于18小于等于24数量", example = "29423")
    private Integer age1824Count;

    @Schema(description = "年龄大于等于25小于等于34数量", example = "27995")
    private Integer age2534Count;

    @Schema(description = "年龄大于等于35小于等于44数量", example = "9500")
    private Integer age3544Count;

    @Schema(description = "年龄大于等于45小于等于54数量", example = "31115")
    private Integer age4554Count;

    @Schema(description = "年龄大于等于55数量", example = "21689")
    private Integer age55Count;

    @Schema(description = "巡游车数量", example = "28624")
    private Integer taxiCount;

    @Schema(description = "非巡游车数量", example = "20152")
    private Integer noTaxiCount;

    @Schema(description = "男性数量", example = "32429")
    private Integer sexManCount;

    @Schema(description = "女性数量", example = "13773")
    private Integer sexWomanCount;

    @Schema(description = "驾驶员数量", example = "8914")
    private Integer driverCount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}