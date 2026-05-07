package top.rangming.dt.module.dt.controller.admin.school.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 管理后台 - 报考车型分布VO
 */
@Data
@Schema(description = "报考车型分布VO")
public class CarTypeDistributionVO {

    @Schema(description = "车型代码", example = "C1")
    private String trainType;

    @Schema(description = "车型名称", example = "小型汽车手动挡")
    private String trainTypeName;

    @Schema(description = "报考人数", example = "200")
    private Long count;

    @Schema(description = "占比（%）", example = "45.5")
    private Double percentage;
}