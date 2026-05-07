package top.rangming.dt.module.dt.controller.admin.accident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 交通违法和事故 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AccidentRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13011")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "学校简称", example = "芋艿")
    @ExcelProperty("学校简称")
    private String schoolShortName;

    @Schema(description = "三年总人数")
    @ExcelProperty("三年总人数")
    private Integer numOfPeople;

    @Schema(description = "三年违法人数")
    @ExcelProperty("三年违法人数")
    private Integer numOfViolation;

    @Schema(description = "三年事故人数")
    @ExcelProperty("三年事故人数")
    private Integer numOfAccident;

    @Schema(description = "违法率")
    @ExcelProperty("违法率")
    private String rateOfViolation;

    @Schema(description = "事故率")
    @ExcelProperty("事故率")
    private String rateOfAccident;

    @Schema(description = "月份", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("月份")
    private Integer month;

}