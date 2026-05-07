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
public class StadBaseVehicleInfoPageReqVO extends PageParam {

    @Schema(description = "统计时间月")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "许可类型（2、所有车辆，4、许可车辆，7、未许可车辆）", example = "1")
    private Integer type;

    @Schema(description = "所属公司", example = "12437")
    private String companyId;

    @Schema(description = "A燃料类型车的数量", example = "2743")
    private Integer aCount;

    @Schema(description = "E燃料类型车的数量", example = "15076")
    private Integer eCount;

    @Schema(description = "C燃料类型车的数量", example = "627")
    private Integer cCount;

    @Schema(description = "O燃料类型车的数量", example = "21525")
    private Integer oCount;

    @Schema(description = "其他燃料类型车的数量", example = "26042")
    private Integer qCount;

    @Schema(description = "燃油车", example = "27528")
    private Integer fuelCount;

    @Schema(description = "新能源车", example = "13568")
    private Integer newEnergyCount;

    @Schema(description = "车龄一年以下")
    private Integer age0;

    @Schema(description = "车龄1年到2年")
    private Integer age12;

    @Schema(description = "车龄2年到3年")
    private Integer age23;

    @Schema(description = "车龄3年到4年")
    private Integer age34;

    @Schema(description = "车龄4年以上")
    private Integer age4;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}