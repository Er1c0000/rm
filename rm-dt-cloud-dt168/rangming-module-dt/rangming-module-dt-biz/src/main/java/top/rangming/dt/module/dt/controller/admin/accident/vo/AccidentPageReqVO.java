package top.rangming.dt.module.dt.controller.admin.accident.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.dt.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - 交通违法和事故分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccidentPageReqVO extends PageParam {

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

    @Schema(description = "月份")
    private Integer month;

}