package top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 质量信誉考核 Response VO")
@Data
@ExcelIgnoreUnannotated
public class QualityEvaluationRespVO {

    @Schema(description = "驾校简称", example = "赵六")
    @ExcelProperty("驾校简称")
    private String schoolShortName;

    @Schema(description = "月份")
    @ExcelProperty("月份")
    private String month;

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16049")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "考试人数")
    @ExcelProperty("考试人数")
    private Integer numOfExaminer;

    @Schema(description = "合格人数")
    @ExcelProperty("合格人数")
    private Integer numOfPasser;

    @Schema(description = "合格率")
    @ExcelProperty("合格率")
    private String passRate;

    @Schema(description = "科目类型", example = "1")
    @ExcelProperty("科目类型")
    private String type;

    @Schema(description = "驾校id")
    private Integer schoolId;

}