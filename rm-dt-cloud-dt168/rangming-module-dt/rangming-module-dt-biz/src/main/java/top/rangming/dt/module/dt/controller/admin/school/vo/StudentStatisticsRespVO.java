package top.rangming.dt.module.dt.controller.admin.school.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 学生统计响应VO")
@Data
public class StudentStatisticsRespVO {

    @Schema(description = "性别分布统计")
    private List<SexDistributionVO> sexDistribution;

    @Schema(description = "年龄分布统计")
    private List<AgeDistributionVO> ageDistribution;

    @Schema(description = "报考车型分布统计")
    private List<CarTypeDistributionVO> carTypeDistribution;

}