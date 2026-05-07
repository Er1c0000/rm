package top.rangming.dt.module.dt.controller.admin.school.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 管理后台 - 学生年龄分布VO
 */
@Data
@Schema(description = "学生年龄分布VO")
public class AgeDistributionVO {

    @Schema(description = "年龄区间", example = "20-26岁")
    private String ageRange;

    @Schema(description = "人数", example = "90")
    private Long count;

    @Schema(description = "占比（%），保留1位小数", example = "30.0")
    private Double percentage;

}