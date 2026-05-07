package top.rangming.dt.module.dt.controller.admin.accident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Builder;
import java.util.List;

/**
 * 管理后台 - 驾校违法率和事故率统计结果响应 VO
 */
@Schema(description = "管理后台 - 违法率和事故率统计结果")
@Data
public class AccidentRateStatRespVO {

    @Schema(description = "违法率数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private RateData violateRate;

    @Schema(description = "事故率数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private RateData accidentRate;

    /**
     * 单个指标的数据结构（包含标签和数值数组）
     */
    @Schema(description = "单个指标的统计数据")
    @Data
    @Builder
    public static class RateData {

        @Schema(description = "数据标签（如'违法率'、'事故率'）", requiredMode = Schema.RequiredMode.REQUIRED, example = "违法率")
        private String label;

        @Schema(description = "数值数组，与请求的月份顺序一一对应", requiredMode = Schema.RequiredMode.REQUIRED)
        private List<Double> data;
    }
}
