package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 从业人员月排名 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadDriverRankRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3694")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "统计时间")
    @ExcelProperty("统计时间")
    private Long showDate;

    @Schema(description = "企业id", example = "32527")
    @ExcelProperty("企业id")
    private String companyId;

    @Schema(description = "统计名称", example = "张三")
    @ExcelProperty("统计名称")
    private String name;

    @Schema(description = "统计数据值")
    @ExcelProperty("统计数据值")
    private Double orderData;

    @Schema(description = "1.收入 2 接单  3里程", example = "1")
    @ExcelProperty("1.收入 2 接单  3里程")
    private Integer type;

    @Schema(description = "类型")
    @ExcelProperty("类型")
    private String address;

    @Schema(description = "证件id", example = "23646")
    @ExcelProperty("证件id")
    private String licenseId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}