package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 车辆月营收情况统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadVehicleMonthRevenueRespVO {

    @Schema(description = "统计日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统计日期")
    private String showDate;

    @Schema(description = "所属地区", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "29618")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "车牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("车牌号")
    private String vehicleNo;

    @Schema(description = "车辆是否许可")
    @ExcelProperty("车辆是否许可")
    private Integer isAllowVehicle;

    @Schema(description = "月接单数", example = "14446")
    @ExcelProperty("月接单数")
    private Integer orderCount;

    @Schema(description = "月载客里程")
    @ExcelProperty("月载客里程")
    private Double driveMile;

    @Schema(description = "月载客时间（分钟）")
    @ExcelProperty("月载客时间（分钟）")
    private Integer driveTime;

    @Schema(description = "月营收金额", example = "17521")
    @ExcelProperty("月营收金额")
    private Double factPrice;

    @Schema(description = "数据录入时间")
    @ExcelProperty("数据录入时间")
    private LocalDateTime createTime;

}