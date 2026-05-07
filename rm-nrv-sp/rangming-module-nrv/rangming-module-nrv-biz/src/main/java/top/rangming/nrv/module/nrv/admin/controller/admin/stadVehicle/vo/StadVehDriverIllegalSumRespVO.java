package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 非法驾驶员数和车辆数统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadVehDriverIllegalSumRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31787")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "按天")
    @ExcelProperty("按天")
    private Long showDate;

    @Schema(description = "企业id", example = "1353")
    @ExcelProperty("企业id")
    private String companyId;

    @Schema(description = "企业名称", example = "李四")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "车辆数", example = "24635")
    @ExcelProperty("车辆数")
    private Integer vehicleCount;

    @Schema(description = "驾驶员数", example = "18087")
    @ExcelProperty("驾驶员数")
    private Integer driverCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}