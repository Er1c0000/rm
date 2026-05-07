package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 平台许可车辆数汇总新增/修改 Request VO")
@Data
public class StadAdlCompanyVehicleSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8821")
    private Integer id;

    @Schema(description = "按天")
    private Long showDate;

    @Schema(description = "企业标识", example = "29751")
    private String companyId;

    @Schema(description = "企业名称", example = "芋艿")
    private String companyName;

    @Schema(description = "车辆数量", example = "4248")
    private Integer vehicleCount;

}