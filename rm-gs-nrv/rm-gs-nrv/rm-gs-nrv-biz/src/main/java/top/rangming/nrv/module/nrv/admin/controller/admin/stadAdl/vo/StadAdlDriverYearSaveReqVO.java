package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 行政审批驾驶员年龄汇总新增/修改 Request VO")
@Data
public class StadAdlDriverYearSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28003")
    private Integer id;

    @Schema(description = "按天")
    private Long showDate;

    @Schema(description = "18岁以下")
    private Integer age017;

    @Schema(description = "18到28岁")
    private Integer age1828;

    @Schema(description = "29到38岁")
    private Integer age2938;

    @Schema(description = "39到48岁")
    private Integer age3948;

    @Schema(description = "49到58岁")
    private Integer age4958;

    @Schema(description = "59岁以上")
    private Integer age59;

}