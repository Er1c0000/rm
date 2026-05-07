package top.rangming.dt.module.dt.controller.admin.school.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 驾校综合率统计结果响应")
@Data
public class SchoolRateStatRespVO {

    @Schema(description = "平均通过率(%)", example = "78.59")
    private Double avgPassRate;

    @Schema(description = "平均事故率(%)", example = "0.37")
    private Double avgAccidentRate;

    @Schema(description = "平均违法率(%)", example = "1.23")
    private Double avgViolationRate;
}
