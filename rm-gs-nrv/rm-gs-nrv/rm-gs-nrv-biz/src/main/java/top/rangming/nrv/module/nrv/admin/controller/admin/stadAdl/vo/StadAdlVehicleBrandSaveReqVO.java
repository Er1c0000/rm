package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 新增审批车辆品牌数量新增/修改 Request VO")
@Data
public class StadAdlVehicleBrandSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11357")
    private Integer id;

    @Schema(description = "按天")
    private Long showDate;

    @Schema(description = "品牌名称")
    private String brand;

    @Schema(description = "品牌数量", example = "31933")
    private Integer brandCount;

}