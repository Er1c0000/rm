package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 车辆日均运营情况月报 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadVehicleOrderSumMonthRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24768")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "统计时间月")
    @ExcelProperty("统计时间月")
    private Long showMonth;

    @Schema(description = "车牌号")
    @ExcelProperty("车牌号")
    private String vehicleNo;

    @Schema(description = "当月订单总数", example = "29475")
    @ExcelProperty("当月订单总数")
    private Integer allOrderCount;

    @Schema(description = "当月里程总数")
    @ExcelProperty("当月里程总数")
    private Double allDriverMile;

    @Schema(description = "当月营收总数", example = "21375")
    @ExcelProperty("当月营收总数")
    private Double allFactPrice;

    @Schema(description = "接单天数")
    @ExcelProperty("接单天数")
    private Integer orderDay;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "当月合规里程总数")
    @ExcelProperty("当月合规里程总数")
    private Double allowDriverMile;

    @Schema(description = "当月不合规里程总数")
    @ExcelProperty("当月不合规里程总数")
    private Double noAllowDriverMile;

    @Schema(description = "当月合规营收总数", example = "18816")
    @ExcelProperty("当月合规营收总数")
    private Double allowFactPrice;

    @Schema(description = "当月不合规营收总数", example = "29500")
    @ExcelProperty("当月不合规营收总数")
    private Double noAllowFactPrice;

}