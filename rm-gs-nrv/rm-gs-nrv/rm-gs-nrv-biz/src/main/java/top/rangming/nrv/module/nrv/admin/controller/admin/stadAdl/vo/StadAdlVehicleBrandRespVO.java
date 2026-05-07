package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 新增审批车辆品牌数量 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadAdlVehicleBrandRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11357")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "按天")
    @ExcelProperty("按天")
    private Long showDate;

    @Schema(description = "品牌名称")
    @ExcelProperty("品牌名称")
    private String brand;

    @Schema(description = "品牌数量", example = "31933")
    @ExcelProperty("品牌数量")
    private Integer brandCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}