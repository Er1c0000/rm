package top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 订单过程 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProgressRespVO {

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "15908")
    @ExcelProperty("订单编号")
    private String orderId;

    @Schema(description = "发起地行政区划代码(order_create)")
    @ExcelProperty("发起地行政区划代码(order_create)")
    private Integer address;

    @Schema(description = "公司标识（order_create）", example = "987")
    @ExcelProperty("公司标识（order_create）")
    private String companyId;

    @Schema(description = "订单发起时间（order_create）")
    @ExcelProperty("订单发起时间（order_create）")
    private Long orderTime;

    @Schema(description = "预计用车时间（order_create）")
    @ExcelProperty("预计用车时间（order_create）")
    private Long departTime;

    @Schema(description = "预计出发地点详细地址（order_create）")
    @ExcelProperty("预计出发地点详细地址（order_create）")
    private String departure;

    @Schema(description = "预计目的地（order_create）")
    @ExcelProperty("预计目的地（order_create）")
    private String destination;

    @Schema(description = "机动车驾驶证号（operate_depart）", example = "2629")
    @ExcelProperty("机动车驾驶证号（operate_depart）")
    private String licenseId;

    @Schema(description = "车辆号牌(operate_depart)")
    @ExcelProperty("车辆号牌(operate_depart)")
    private String vehicleNo;

    @Schema(description = "上车时间（operate_depart）")
    @ExcelProperty("上车时间（operate_depart）")
    private Long depTime;

    @Schema(description = "下车时间（operate_arrive）")
    @ExcelProperty("下车时间（operate_arrive）")
    private Long destTime;

    @Schema(description = "是否订单创建（1是0否）")
    @ExcelProperty("是否订单创建（1是0否）")
    private Integer isOrderCreate;

    @Schema(description = "是否订单匹配（1是0否）")
    @ExcelProperty("是否订单匹配（1是0否）")
    private Integer isOrderMatch;

    @Schema(description = "是否订单取消（1是0否）")
    @ExcelProperty("是否订单取消（1是0否）")
    private Integer isOrderCancel;

    @Schema(description = "是否经营出发（1是0否）")
    @ExcelProperty("是否经营出发（1是0否）")
    private Integer isOperateDepart;

    @Schema(description = "是否经营到达（1是0否）")
    @ExcelProperty("是否经营到达（1是0否）")
    private Integer isOperateArrive;

    @Schema(description = "是否经营支付（1是0否）")
    @ExcelProperty("是否经营支付（1是0否）")
    private Integer isOperatePay;

    @Schema(description = "预留字段")
    @ExcelProperty("预留字段")
    private String reserved;

    @Schema(description = "预留字段2")
    @ExcelProperty("预留字段2")
    private String reserved1;

    //添加公司名称和公司简称，companyName,companyNameAlias
    @Schema(description = "公司名称")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "公司简称")
    @ExcelProperty("公司简称")
    private String companyNameAlias;

}