package top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 城市支付订单月数据统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadOperatePayMonthRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16144")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "展示日期")
    @ExcelProperty("展示日期")
    private Long showDate;

    @Schema(description = "公司id", example = "1785")
    @ExcelProperty("公司id")
    private String companyId;

    @Schema(description = "公司名称简称", example = "李四")
    @ExcelProperty("公司名称简称")
    private String companyName;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "企业是否许可 1为许可，2为不许可")
    @ExcelProperty("企业是否许可 1为许可，2为不许可")
    private Integer isAllowCompany;

    @Schema(description = "接单车辆总数", example = "15814")
    @ExcelProperty("接单车辆总数")
    private Integer allSumVehicleCount;

    @Schema(description = "许可接单车辆总数", example = "31779")
    @ExcelProperty("许可接单车辆总数")
    private Integer allowVehicleCount;

    @Schema(description = "未许可接单车辆总数", example = "1268")
    @ExcelProperty("未许可接单车辆总数")
    private Integer noAllowVehicleCount;

    @Schema(description = "接单驾驶员总数", example = "21415")
    @ExcelProperty("接单驾驶员总数")
    private Integer allSumDriverCount;

    @Schema(description = "许可接单驾驶员总数", example = "14816")
    @ExcelProperty("许可接单驾驶员总数")
    private Integer allowDriverCount;

    @Schema(description = "未许可接单驾驶员总数", example = "24059")
    @ExcelProperty("未许可接单驾驶员总数")
    private Integer noAllowDriverCount;

    @Schema(description = "订单总数", example = "22671")
    @ExcelProperty("订单总数")
    private Integer allOrderCount;

    @Schema(description = "双许可订单总数", example = "17671")
    @ExcelProperty("双许可订单总数")
    private Integer allowAllOrderCount;

    @Schema(description = "双未许可订单总数", example = "7863")
    @ExcelProperty("双未许可订单总数")
    private Integer allNoAllowOrderCount;

    @Schema(description = "许可车辆订单总数", example = "21200")
    @ExcelProperty("许可车辆订单总数")
    private Integer allowDriverOrderCount;

    @Schema(description = "许可驾驶员订单总数", example = "2656")
    @ExcelProperty("许可驾驶员订单总数")
    private Integer allowVehicleOrderCount;

    @Schema(description = "营收总额", example = "18667")
    @ExcelProperty("营收总额")
    private Double allFactPrice;

    @Schema(description = "空驶里程总数")
    @ExcelProperty("空驶里程总数")
    private Double allWaitMile;

    @Schema(description = "载客里程总数")
    @ExcelProperty("载客里程总数")
    private Double allDriveMile;

    @Schema(description = "载客时间总数")
    @ExcelProperty("载客时间总数")
    private Double allDriveTime;

    @Schema(description = "部平台传输车辆总数", example = "1095")
    @ExcelProperty("部平台传输车辆总数")
    private Integer allBaseVehicleCount;

    @Schema(description = "取消的订单总数", example = "28985")
    @ExcelProperty("取消的订单总数")
    private Integer allCancelOrderCount;

    @Schema(description = "当天出车车辆总数", example = "29602")
    @ExcelProperty("当天出车车辆总数")
    private Integer allDayVehicleCount;

    @Schema(description = "许可车辆营收金额", example = "4702")
    @ExcelProperty("许可车辆营收金额")
    private Double allowVehicleFactPrice;

    @Schema(description = "未许可车辆营收金额", example = "17048")
    @ExcelProperty("未许可车辆营收金额")
    private Double noAllowVehicleFactPrice;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}