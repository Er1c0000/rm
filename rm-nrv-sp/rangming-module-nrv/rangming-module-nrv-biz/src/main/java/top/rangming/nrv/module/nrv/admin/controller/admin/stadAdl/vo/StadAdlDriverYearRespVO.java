package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 行政审批驾驶员年龄汇总 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadAdlDriverYearRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28003")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "按天")
    @ExcelProperty("按天")
    private Long showDate;

    @Schema(description = "18岁以下")
    @ExcelProperty("18岁以下")
    private Integer age017;

    @Schema(description = "18到28岁")
    @ExcelProperty("18到28岁")
    private Integer age1828;

    @Schema(description = "29到38岁")
    @ExcelProperty("29到38岁")
    private Integer age2938;

    @Schema(description = "39到48岁")
    @ExcelProperty("39到48岁")
    private Integer age3948;

    @Schema(description = "49到58岁")
    @ExcelProperty("49到58岁")
    private Integer age4958;

    @Schema(description = "59岁以上")
    @ExcelProperty("59岁以上")
    private Integer age59;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}