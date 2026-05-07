package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 车辆信息比对结果分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VehicleCompareResultPageReqVO extends PageParam {

    @Schema(description = "车辆号牌")
    private String vehicleNo;

    @Schema(description = "出发 id", example = "12821")
    private Long departId;

    @Schema(description = "订单标识", example = "10529")
    private String orderId;

    @Schema(description = "比对结果（0 一致，1 不一致，2 基础数据缺失，3 ADL数据缺失）")
    private Integer resultCode;

    @Schema(description = "差异详情，存字段和值，方便前端展示")
    private String diffDetail;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    private Integer area;

}