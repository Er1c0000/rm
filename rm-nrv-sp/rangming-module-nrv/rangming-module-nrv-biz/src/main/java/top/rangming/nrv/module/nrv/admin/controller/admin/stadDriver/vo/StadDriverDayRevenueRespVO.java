package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 驾驶员日营收情况统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadDriverDayRevenueRespVO {

    @Schema(description = "统计日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统计日期")
    private String showDate;

    @Schema(description = "所属地区", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "30304")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "机动车驾驶员姓名", example = "张三")
    @ExcelProperty("机动车驾驶员姓名")
    private String driverName;

    @Schema(description = "机动车驾驶证号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4711")
    @ExcelProperty("机动车驾驶证号")
    private String licenseId;

    @Schema(description = "驾驶员是否许可")
    @ExcelProperty("驾驶员是否许可")
    private Integer isAllowPerson;

    @Schema(description = "日接单数", example = "12917")
    @ExcelProperty("日接单数")
    private Integer orderCount;

    @Schema(description = "日载客里程")
    @ExcelProperty("日载客里程")
    private Double driveMile;

    @Schema(description = "日载客时间（分钟）")
    @ExcelProperty("日载客时间（分钟）")
    private Integer driveTime;

    @Schema(description = "日营收金额", example = "13755")
    @ExcelProperty("日营收金额")
    private Double factPrice;

    @Schema(description = "近一周接单数")
    @ExcelProperty("近一周接单数")
    private Integer orderCount7;

    @Schema(description = "近一周载客里程")
    @ExcelProperty("近一周载客里程")
    private Double driveMile7;

    @Schema(description = "近一周载客时间（分钟）")
    @ExcelProperty("近一周载客时间（分钟）")
    private Integer driveTime7;

    @Schema(description = "近一周营收金额")
    @ExcelProperty("近一周营收金额")
    private Double factPrice7;

    @Schema(description = "近30日接单数")
    @ExcelProperty("近30日接单数")
    private Integer orderCount30;

    @Schema(description = "近30日载客里程")
    @ExcelProperty("近30日载客里程")
    private Double driveMile30;

    @Schema(description = "近30日载客时间（分钟）")
    @ExcelProperty("近30日载客时间（分钟）")
    private Integer driveTime30;

    @Schema(description = "近30日营收金额")
    @ExcelProperty("近30日营收金额")
    private Double factPrice30;

    @Schema(description = "数据录入时间")
    @ExcelProperty("数据录入时间")
    private LocalDateTime createTime;

}