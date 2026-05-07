package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 非法驾驶员数和车辆数统计新增/修改 Request VO")
@Data
public class StadVehDriverIllegalSumSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31787")
    private Integer id;

    @Schema(description = "按天")
    private Long showDate;

    @Schema(description = "企业id", example = "1353")
    private String companyId;

    @Schema(description = "企业名称", example = "李四")
    private String companyName;

    @Schema(description = "车辆数", example = "24635")
    private Integer vehicleCount;

    @Schema(description = "驾驶员数", example = "18087")
    private Integer driverCount;

}