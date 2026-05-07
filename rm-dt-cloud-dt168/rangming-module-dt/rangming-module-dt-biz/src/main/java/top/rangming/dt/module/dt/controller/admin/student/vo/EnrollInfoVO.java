package top.rangming.dt.module.dt.controller.admin.student.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.List;

@Data
@Schema(description = "学生报名信息VO")
public class EnrollInfoVO {
    @Schema(description = "报名状态")
    private Integer status;

    @Schema(description = "报名ID")
    private String sid; // 对应示例中的enrollId

    @Schema(description = "报名金额")
    private Integer amount;

    @Schema(description = "报名详情列表")
    private List<EnrollDetailVO> details; // 嵌套详情列表
}
