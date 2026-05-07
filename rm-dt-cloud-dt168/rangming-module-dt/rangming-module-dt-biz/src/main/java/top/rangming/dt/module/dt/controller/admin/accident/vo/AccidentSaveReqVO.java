package top.rangming.dt.module.dt.controller.admin.accident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 交通违法和事故新增/修改 Request VO")
@Data
public class AccidentSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13011")
    private Integer id;

    @Schema(description = "学校简称", example = "芋艿")
    private String schoolShortName;

    @Schema(description = "三年总人数")
    private Integer numOfPeople;

    @Schema(description = "三年违法人数")
    private Integer numOfViolation;

    @Schema(description = "三年事故人数")
    private Integer numOfAccident;

    @Schema(description = "违法率")
    private String rateOfViolation;

    @Schema(description = "事故率")
    private String rateOfAccident;

    @Schema(description = "月份", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "月份不能为空")
    private Integer month;

}