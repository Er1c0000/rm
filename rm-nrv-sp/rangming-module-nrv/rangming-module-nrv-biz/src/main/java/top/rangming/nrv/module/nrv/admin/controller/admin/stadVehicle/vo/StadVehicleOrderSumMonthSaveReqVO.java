package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 车辆日均运营情况月报新增/修改 Request VO")
@Data
public class StadVehicleOrderSumMonthSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24768")
    private Long id;

    @Schema(description = "统计时间月")
    private Long showMonth;

    @Schema(description = "车牌号")
    private String vehicleNo;

    @Schema(description = "当月订单总数", example = "29475")
    private Integer allOrderCount;

    @Schema(description = "当月里程总数")
    private Double allDriverMile;

    @Schema(description = "当月营收总数", example = "21375")
    private Double allFactPrice;

    @Schema(description = "接单天数")
    private Integer orderDay;

    @Schema(description = "当月合规里程总数")
    private Double allowDriverMile;

    @Schema(description = "当月不合规里程总数")
    private Double noAllowDriverMile;

    @Schema(description = "当月合规营收总数", example = "18816")
    private Double allowFactPrice;

    @Schema(description = "当月不合规营收总数", example = "29500")
    private Double noAllowFactPrice;

}