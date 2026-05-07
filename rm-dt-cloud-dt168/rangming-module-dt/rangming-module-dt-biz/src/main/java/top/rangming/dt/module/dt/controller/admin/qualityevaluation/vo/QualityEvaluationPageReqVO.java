package top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.dt.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - 质量信誉考核分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class QualityEvaluationPageReqVO extends PageParam {

    @Schema(description = "驾校简称", example = "赵六")
    private String schoolShortName;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "考试人数")
    private Integer numOfExaminer;

    @Schema(description = "合格人数")
    private Integer numOfPasser;

    @Schema(description = "合格率")
    private String passRate;

    @Schema(description = "科目类型", example = "1")
    private String type;

    @Schema(description = "驾校id")
    private Integer schoolId;

    // 新增字段：支持批量查询多个驾校ID
    @Schema(description = "驾校id列表")
    private List<Integer> schoolIds;
}