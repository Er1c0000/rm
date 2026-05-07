package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 接单车辆及驾驶员数量统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadVehicleDriverCountRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3840")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "统计日期（形式：yyyyMM、yyyyMMdd）")
    @ExcelProperty("统计日期（形式：yyyyMM、yyyyMMdd）")
    private String showDate;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "公司标识", example = "7828")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "接单车辆数", example = "1525")
    @ExcelProperty("接单车辆数")
    private Integer vehicleCount;

    @Schema(description = "许可接单车辆数", example = "23222")
    @ExcelProperty("许可接单车辆数")
    private Integer allowVehicleCount;

    @Schema(description = "未许可接单车辆数", example = "26671")
    @ExcelProperty("未许可接单车辆数")
    private Integer noAllowVehicleCount;

    @Schema(description = "接单驾驶员数", example = "25675")
    @ExcelProperty("接单驾驶员数")
    private Integer dirverCount;

    @Schema(description = "许可接单驾驶员数", example = "1810")
    @ExcelProperty("许可接单驾驶员数")
    private Integer allowDirverCount;

    @Schema(description = "未许可接单驾驶员数", example = "29538")
    @ExcelProperty("未许可接单驾驶员数")
    private Integer noAllowDirverCount;

    @Schema(description = "数据录入时间")
    @ExcelProperty("数据录入时间")
    private LocalDateTime createTime;

}