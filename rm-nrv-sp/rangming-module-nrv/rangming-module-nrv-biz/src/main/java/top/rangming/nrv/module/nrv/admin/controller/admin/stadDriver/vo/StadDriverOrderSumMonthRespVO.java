package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 驾驶员均运营情况月报 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadDriverOrderSumMonthRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23455")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "统计时间月")
    @ExcelProperty("统计时间月")
    private Long showMonth;

    @Schema(description = "驾驶员id", example = "29602")
    @ExcelProperty("驾驶员id")
    private String licenseId;

    @Schema(description = "驾驶员姓名", example = "王五")
    @ExcelProperty("驾驶员姓名")
    private String driverName;

    @Schema(description = "当月订单总数", example = "18744")
    @ExcelProperty("当月订单总数")
    private Integer allOrderCount;

    @Schema(description = "当月里程总数")
    @ExcelProperty("当月里程总数")
    private Double allDriverMile;

    @Schema(description = "当月营收总数", example = "14973")
    @ExcelProperty("当月营收总数")
    private Double allFactPrice;

    @Schema(description = "接单天数")
    @ExcelProperty("接单天数")
    private Integer orderDay;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "当月合规订单总数", example = "31126")
    @ExcelProperty("当月合规订单总数")
    private Integer allowOrderCount;

    @Schema(description = "当月不合规订单总数", example = "27872")
    @ExcelProperty("当月不合规订单总数")
    private Integer noAllowOrderCount;

    @Schema(description = "当月合规营收总数", example = "28638")
    @ExcelProperty("当月合规营收总数")
    private Double allowFactPrice;

    @Schema(description = "当月不合规营收总数", example = "19633")
    @ExcelProperty("当月不合规营收总数")
    private Double noAllowFactPrice;

}