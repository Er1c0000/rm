package top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 质量信誉考核新增/修改 Request VO")
@Data
public class QualityEvaluationSaveReqVO {

    @Schema(description = "驾校简称", example = "赵六")
    private String schoolShortName;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16049")
    private Integer id;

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
}