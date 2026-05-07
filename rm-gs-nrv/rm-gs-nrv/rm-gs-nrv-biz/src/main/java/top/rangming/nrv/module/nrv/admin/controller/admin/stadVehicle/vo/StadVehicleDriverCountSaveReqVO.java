package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 接单车辆及驾驶员数量统计新增/修改 Request VO")
@Data
public class StadVehicleDriverCountSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3840")
    private Integer id;

    @Schema(description = "统计日期（形式：yyyyMM、yyyyMMdd）")
    private String showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", example = "7828")
    private String companyId;

    @Schema(description = "接单车辆数", example = "1525")
    private Integer vehicleCount;

    @Schema(description = "许可接单车辆数", example = "23222")
    private Integer allowVehicleCount;

    @Schema(description = "未许可接单车辆数", example = "26671")
    private Integer noAllowVehicleCount;

    @Schema(description = "接单驾驶员数", example = "25675")
    private Integer dirverCount;

    @Schema(description = "许可接单驾驶员数", example = "1810")
    private Integer allowDirverCount;

    @Schema(description = "未许可接单驾驶员数", example = "29538")
    private Integer noAllowDirverCount;

}