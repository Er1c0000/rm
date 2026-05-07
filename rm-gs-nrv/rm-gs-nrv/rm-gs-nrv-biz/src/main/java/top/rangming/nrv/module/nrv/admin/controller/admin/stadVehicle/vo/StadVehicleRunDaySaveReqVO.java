package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 车辆日营运情况统计新增/修改 Request VO")
@Data
public class StadVehicleRunDaySaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19381")
    private Long id;

    @Schema(description = "统计日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "统计日期不能为空")
    private String showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "12515")
    @NotEmpty(message = "公司标识不能为空")
    private String companyId;

    @Schema(description = "车牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车牌号不能为空")
    private String vehicleNo;

    @Schema(description = "车辆是否许可")
    private Integer isAllowVehicle;

    @Schema(description = "日接单数", example = "2376")
    private Integer orderCount;

    @Schema(description = "日载客里程（公里）")
    private Double driveMile;

    @Schema(description = "日载客时间（分钟）")
    private Integer driveTime;

    @Schema(description = "日营收金额（元）", example = "6427")
    private Double factPrice;

    @Schema(description = "车辆在线时长（分钟）")
    private Integer onLineTime;

}