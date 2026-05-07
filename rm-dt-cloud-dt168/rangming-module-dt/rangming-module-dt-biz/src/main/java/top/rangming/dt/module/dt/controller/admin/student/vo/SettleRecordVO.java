package top.rangming.dt.module.dt.controller.admin.student.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "学生结算记录VO")
public class SettleRecordVO {
    @Schema(description = "计划ID")
    private Integer planId;

    @Schema(description = "计划时间")
    private Long planDatetime;

    @Schema(description = "结算时间")
    private Long settleDatetime;

    @Schema(description = "结算金额")
    private Integer amount;

    @Schema(description = "结算账户名")
    private String jsAccname;

    @Schema(description = "结算账号")
    private String jsAccno;
}