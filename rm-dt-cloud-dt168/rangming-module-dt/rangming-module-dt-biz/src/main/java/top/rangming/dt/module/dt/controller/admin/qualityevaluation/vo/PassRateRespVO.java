package top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.List;

@Data
@Schema(description = "管理后台 - 通过率查询响应数据")
public class PassRateRespVO {

    @Schema(description = "按类型分组的月份数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<MonthDataVO> monthdata;

    @Data
    @Schema(description = "单种类型的月份数据")
    public static class MonthDataVO {
        @Schema(description = "考试类型（如科二、科三）", example = "科二")
        private String label;

        @Schema(description = "对应月份的通过率数组（与传入的月份顺序一致）", example = "[80, 81, 82]")
        private List<Double> data;
    }
}
