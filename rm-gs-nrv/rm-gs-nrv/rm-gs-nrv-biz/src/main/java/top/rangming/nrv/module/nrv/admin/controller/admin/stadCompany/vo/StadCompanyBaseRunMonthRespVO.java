package top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 平台基本运行情况月 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadCompanyBaseRunMonthRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31390")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "统计时间月")
    @ExcelProperty("统计时间月")
    private Long showMonth;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "经营范围（1、网约车 2、出租车）")
    @ExcelProperty("经营范围（1、网约车 2、出租车）")
    private Integer businessScope;

    @Schema(description = "累计许可平台数", example = "5782")
    @ExcelProperty("累计许可平台数")
    private Integer allAllowCompanyCount;

    @Schema(description = "新增许可平台数", example = "12571")
    @ExcelProperty("新增许可平台数")
    private Integer addAllowCompanyCount;

    @Schema(description = "新增许可平台名称，用逗号隔开")
    @ExcelProperty("新增许可平台名称，用逗号隔开")
    private String addAllowCompanyNames;

    @Schema(description = "累计许可的驾驶员数", example = "17254")
    @ExcelProperty("累计许可的驾驶员数")
    private Integer allAllowDriverCount;

    @Schema(description = "申请中的驾驶员数", example = "20146")
    @ExcelProperty("申请中的驾驶员数")
    private Integer applyingDriverCount;

    @Schema(description = "累计许可的车辆数", example = "13413")
    @ExcelProperty("累计许可的车辆数")
    private Integer allAllowVehicleCount;

    @Schema(description = "申请中的车辆数", example = "16025")
    @ExcelProperty("申请中的车辆数")
    private Integer applyingVehicleCount;

    @Schema(description = "接单平台数", example = "1730")
    @ExcelProperty("接单平台数")
    private Integer companyCount;

    @Schema(description = "当月订单数", example = "1212")
    @ExcelProperty("当月订单数")
    private Integer orderCount;

    @Schema(description = "当月接单驾驶员数", example = "12120")
    @ExcelProperty("当月接单驾驶员数")
    private Integer driverCount;

    @Schema(description = "当月接单车辆数", example = "16011")
    @ExcelProperty("当月接单车辆数")
    private Integer vehicleCount;

    @Schema(description = "当月合规接单驾驶员数", example = "14764")
    @ExcelProperty("当月合规接单驾驶员数")
    private Integer allowDriverCount;

    @Schema(description = "当月合规接单车辆数", example = "23219")
    @ExcelProperty("当月合规接单车辆数")
    private Integer allowVehicleCount;

    @Schema(description = "当月合规接单驾驶员完成的订单数", example = "17195")
    @ExcelProperty("当月合规接单驾驶员完成的订单数")
    private Integer allowDriverOrderCount;

    @Schema(description = "当月合规接单车辆完成的订单数", example = "12862")
    @ExcelProperty("当月合规接单车辆完成的订单数")
    private Integer allowVehicleOrderCount;

    @Schema(description = "当月双合规完成的订单数", example = "31048")
    @ExcelProperty("当月双合规完成的订单数")
    private Integer allAllowOrderCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}