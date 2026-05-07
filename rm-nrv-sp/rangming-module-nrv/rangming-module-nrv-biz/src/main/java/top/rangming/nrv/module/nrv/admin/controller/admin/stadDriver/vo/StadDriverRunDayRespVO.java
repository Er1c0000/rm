package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 驾驶员日营运情况统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadDriverRunDayRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "27771")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "统计日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统计日期")
    private String showDate;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "24124")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    @ExcelProperty("机动车驾驶员姓名")
    private String driverName;

    @Schema(description = "机动车驾驶证号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29836")
    @ExcelProperty("机动车驾驶证号")
    private String licenseId;

    @Schema(description = "驾驶员是否许可")
    @ExcelProperty("驾驶员是否许可")
    private Integer isAllowPerson;

    @Schema(description = "日接单数", example = "2410")
    @ExcelProperty("日接单数")
    private Integer orderCount;

    @Schema(description = "日载客里程（公里）")
    @ExcelProperty("日载客里程（公里）")
    private Double driveMile;

    @Schema(description = "日载客时间（分钟）")
    @ExcelProperty("日载客时间（分钟）")
    private Integer driveTime;

    @Schema(description = "日营收金额（元）", example = "4188")
    @ExcelProperty("日营收金额（元）")
    private Double factPrice;

    @Schema(description = "驾驶员参营时长（分钟）")
    @ExcelProperty("驾驶员参营时长（分钟）")
    private Integer onLineTime;

    @Schema(description = "数据录入时间")
    @ExcelProperty("数据录入时间")
    private LocalDateTime createTime;

}