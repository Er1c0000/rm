package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 平台许可车辆数汇总 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadAdlCompanyVehicleRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8821")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "按天")
    @ExcelProperty("按天")
    private Long showDate;

    @Schema(description = "企业标识", example = "29751")
    @ExcelProperty("企业标识")
    private String companyId;

    @Schema(description = "企业名称", example = "芋艿")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "车辆数量", example = "4248")
    @ExcelProperty("车辆数量")
    private Integer vehicleCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}