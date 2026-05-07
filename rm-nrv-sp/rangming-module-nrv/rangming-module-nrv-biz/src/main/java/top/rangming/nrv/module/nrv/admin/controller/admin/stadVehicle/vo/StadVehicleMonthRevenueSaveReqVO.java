package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 车辆月营收情况统计新增/修改 Request VO")
@Data
public class StadVehicleMonthRevenueSaveReqVO {

    @Schema(description = "统计日期", requiredMode = Schema.RequiredMode.REQUIRED)
    private String showDate;

    @Schema(description = "所属地区", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "所属地区不能为空")
    private String address;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "29618")
    @NotEmpty(message = "公司标识不能为空")
    private String companyId;

    @Schema(description = "车牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车牌号不能为空")
    private String vehicleNo;

    @Schema(description = "车辆是否许可")
    private Integer isAllowVehicle;

    @Schema(description = "月接单数", example = "14446")
    private Integer orderCount;

    @Schema(description = "月载客里程")
    private Double driveMile;

    @Schema(description = "月载客时间（分钟）")
    private Integer driveTime;

    @Schema(description = "月营收金额", example = "17521")
    private Double factPrice;

}