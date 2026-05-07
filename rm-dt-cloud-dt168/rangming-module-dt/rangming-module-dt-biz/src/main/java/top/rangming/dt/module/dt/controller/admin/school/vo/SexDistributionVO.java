package top.rangming.dt.module.dt.controller.admin.school.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "性别分布子VO")
public class SexDistributionVO {
    @Schema(description = "性别名称", example = "男性")
    private String sexName;

    @Schema(description = "性别编码", example = "1")
    private Integer sexCode;

    @Schema(description = "人数", example = "120")
    private Long count;

    @Schema(description = "占比（%），保留1位小数", example = "66.7")
    private Double percentage;
}