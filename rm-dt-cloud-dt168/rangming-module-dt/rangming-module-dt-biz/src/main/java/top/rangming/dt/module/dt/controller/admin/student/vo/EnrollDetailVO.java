package top.rangming.dt.module.dt.controller.admin.student.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "报名详情VO")
public class EnrollDetailVO {
    @Schema(description = "详情ID")
    private Integer enrollDetailId;

    @Schema(description = "金额")
    private Integer amount;

    @Schema(description = "课程名称")
    private String coursenameDetail;

    @Schema(description = "支付时间")
    private Long paytime;

    @Schema(description = "车型")
    private String carType;
}
