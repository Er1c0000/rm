package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 车辆日营收情况统计新增/修改 Request VO")
@Data
public class StadVehicleDayRevenueSaveReqVO {

    @Schema(description = "统计日期", requiredMode = Schema.RequiredMode.REQUIRED)
    private String showDate;

    @Schema(description = "所属地区", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "所属地区不能为空")
    private String address;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "11187")
    @NotEmpty(message = "公司标识不能为空")
    private String companyId;

    @Schema(description = "车牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车牌号不能为空")
    private String vehicleNo;

    @Schema(description = "车辆是否许可")
    private Integer isAllowVehicle;

    @Schema(description = "日接单数", example = "2705")
    private Integer orderCount;

    @Schema(description = "日载客里程")
    private Double driveMile;

    @Schema(description = "日载客时间（分钟）")
    private Integer driveTime;

    @Schema(description = "日营收金额", example = "21177")
    private Double factPrice;

    @Schema(description = "车辆在线时长")
    private Integer onLineTime;

    @Schema(description = "近一周接单数")
    private Integer orderCount7;

    @Schema(description = "近一周载客里程")
    private Double driveMile7;

    @Schema(description = "近一周载客时间（分钟）")
    private Integer driveTime7;

    @Schema(description = "近一周营收金额")
    private Double factPrice7;

    @Schema(description = "近30日接单数")
    private Integer orderCount30;

    @Schema(description = "近30日载客里程")
    private Double driveMile30;

    @Schema(description = "近30日载客时间（分钟）")
    private Integer driveTime30;

    @Schema(description = "近30日营收金额")
    private Double factPrice30;

}