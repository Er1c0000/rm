package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.nrv.framework.common.pojo.PageParam;

import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 车辆信息有无统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VehicleCompareNoPageReqVO extends PageParam {

    @Schema(description = "车牌号")
    private String vehicleNo;

    @Schema(description = "比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））")
    private Integer resultCode;

    @Schema(description = "是否有资格证")
    private Boolean hasQualification;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
//    private LocalDateTime[] createTime;
    private String createTime;

    // 起始时间和结束时间可以通过字符串解析为 LocalDateTime 数组
    private LocalDateTime[] betweenTime;

}