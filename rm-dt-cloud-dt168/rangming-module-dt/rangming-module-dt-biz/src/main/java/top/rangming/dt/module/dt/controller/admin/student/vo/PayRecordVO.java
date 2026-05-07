package top.rangming.dt.module.dt.controller.admin.student.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "学生支付记录VO")
public class PayRecordVO {
    @Schema(description = "支付时间")
    private Long paytime;

    @Schema(description = "支付金额")
    private Integer amount;

    @Schema(description = "支付方式")
    private String paytype;

    @Schema(description = "付款人姓名")
    private String payforUsername;

    @Schema(description = "付款人身份证号")
    private String payforIdcard;
}