package top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 订单许可情况月报 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadCompanyOrderAllowMonthRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20456")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "统计月份")
    @ExcelProperty("统计月份")
    private Long showMonth;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "企业id", example = "22143")
    @ExcelProperty("企业id")
    private String companyId;

    @Schema(description = "企业名称", example = "王五")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "订单总数", example = "31781")
    @ExcelProperty("订单总数")
    private Integer orderCount;

    @Schema(description = "许可车辆接单数", example = "17827")
    @ExcelProperty("许可车辆接单数")
    private Integer vehicleAllowOrderCount;

    @Schema(description = "许可驾驶员接单数", example = "11446")
    @ExcelProperty("许可驾驶员接单数")
    private Integer driverAllowOrderCount;

    @Schema(description = "双许可接单数", example = "13768")
    @ExcelProperty("双许可接单数")
    private Integer allAllowOrderCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}