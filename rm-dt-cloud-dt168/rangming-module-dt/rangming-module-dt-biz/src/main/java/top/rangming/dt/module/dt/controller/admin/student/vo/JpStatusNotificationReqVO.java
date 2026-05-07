package top.rangming.dt.module.dt.controller.admin.student.vo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * JP系统状态推送请求参数
 */
@Data
public class JpStatusNotificationReqVO {

    @Schema(description = "学员报名订单号（对应dt_student表的enroll_id）",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "BM2024090001")
    @NotNull(message = "enrollId（报名订单号）不能为空")
    private String enrollId; // 对应表中enroll_id字段

    @Schema(description = "通知类型：1-报名状态，2-结算状态",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1")
    @NotNull(message = "type（通知类型）不能为空")
    private Integer type;

    @Schema(description = "JP报名状态（type=1时必填）", example = "3")
    private Integer jpEnrollStatus;

    @Schema(description = "JP结算状态（type=2时必填）", example = "2")
    private Integer jpSettlementStatus;
}