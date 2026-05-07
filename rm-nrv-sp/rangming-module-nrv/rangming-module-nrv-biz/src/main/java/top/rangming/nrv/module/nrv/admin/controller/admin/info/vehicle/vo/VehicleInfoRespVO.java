package top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 网约车车辆基本信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class VehicleInfoRespVO {

    @Schema(description = "车辆id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13534")
    @ExcelProperty("车辆id")
    private Long id;

    @Schema(description = "公司标识", example = "12044")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "车牌号码")
    @ExcelProperty("车牌号码")
    private String vehicleNo;

    @Schema(description = "公司标识", example = "12044")
    @ExcelProperty("公司标识")
    private String companyName;


    @Schema(description = "车辆厂牌")
    @ExcelProperty("车辆厂牌")
    private String brand;

    @Schema(description = "车辆型号")
    @ExcelProperty("车辆型号")
    private String model;

    @Schema(description = "车辆类型", example = "1")
    @ExcelProperty("车辆类型")
    private String vehicleType;




    @Schema(description = "车辆燃料类型", example = "2")
    @ExcelProperty("车辆燃料类型")
    private String fuelType;


    @Schema(description = "运输证字号")
    @ExcelProperty("运输证字号")
    private String certificate;


}