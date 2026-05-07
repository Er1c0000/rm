package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 从业人员月排名中间处理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadDriverRankMiddleRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5934")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "统计日期")
    @ExcelProperty("统计日期")
    private Long payDate;

    @Schema(description = "上车位置行政区划编号")
    @ExcelProperty("上车位置行政区划编号")
    private String address;

    @Schema(description = "企业标识", example = "4163")
    @ExcelProperty("企业标识")
    private String companyId;

    @Schema(description = "驾驶证号", example = "2797")
    @ExcelProperty("驾驶证号")
    private String licenseId;

    @Schema(description = "驾驶员姓名", example = "张三")
    @ExcelProperty("驾驶员姓名")
    private String driverName;

    @Schema(description = "单日接单量", example = "32564")
    @ExcelProperty("单日接单量")
    private Integer orderCount;

    @Schema(description = "单日载客里程")
    @ExcelProperty("单日载客里程")
    private Double driveMile;

    @Schema(description = "单日实收金额", example = "31045")
    @ExcelProperty("单日实收金额")
    private Double factPrice;

    @Schema(description = "处理时间")
    @ExcelProperty("处理时间")
    private LocalDateTime createTime;

}