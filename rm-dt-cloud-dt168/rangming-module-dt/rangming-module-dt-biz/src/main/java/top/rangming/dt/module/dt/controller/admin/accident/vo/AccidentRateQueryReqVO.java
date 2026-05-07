package top.rangming.dt.module.dt.controller.admin.accident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - 驾校违法率和事故率查询 Request VO")
@Data
public class AccidentRateQueryReqVO {
    @Schema(description = "驾校ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "驾校ID不能为空")
    private Integer schoolId;

    @Schema(description = "月份列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "月份列表不能为空")
    private List<String> months;
}