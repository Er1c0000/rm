package top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@Schema(description = "管理后台 - 通过率查询请求参数")
public class PassRateReqVO {

    @Schema(description = "驾校ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "驾校ID不能为空")
    private Integer schoolId;

    @Schema(description = "月份数组", example = "[\"2025年4月\", \"2024年5月\"]", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "月份数组不能为空")
    private List<String> months;
}
