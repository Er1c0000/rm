package top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class UnifiedOrderRespVO {
    @ExcelProperty("主键ID")
    private Long id;

    //订单类型，1.预约订单，2已支付订单
    @ExcelProperty("订单类型")
    private Integer orderType;

    @ExcelProperty("订单创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Long orderTime;

    @ExcelProperty("行驶里程(km)")
    @NumberFormat("#.##")
    private Double driveMile;

    @ExcelProperty("出发地经度")
    private Long depLongitude;

    @ExcelProperty("目的地区域")
    private String destArea;

    @ExcelProperty("支付时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Long payTime;

    @ExcelProperty("订单号")
    @ColumnWidth(20)
    private String orderId;

    @ExcelProperty("目的地经度")
    private Long destLongitude;

    @ExcelProperty("支付状态")
    private String payState;

    @ExcelProperty("目的地纬度")
    private Long destLatitude;

    @ExcelProperty("预约出发时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Long bookDepTime;

    @ExcelProperty("实际价格")
    @NumberFormat("#.##")
    private Double factPrice;

    @ExcelProperty("订单价格")
    @NumberFormat("#.##")
    private Double price;

    @ExcelProperty("车型")
    private String model;

    @ExcelProperty("上车区域")
    private Integer onArea;

    @ExcelProperty("车牌号")
    private String licenseId;

    @ExcelProperty("出发地纬度")
    private Long depLatitude;

    @ExcelProperty("到达时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Long destTime;

    @ExcelProperty("出发时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Long depTime;

    @ExcelProperty("订单匹配时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Long orderMatchTime;

    @ExcelProperty("出发区域")
    private String depArea;

    @ExcelProperty("预约车型")
    private String bookModel;

    @ExcelProperty("车牌号码")
    private String vehicleNo;

    @ExcelProperty("公司ID")
    private String companyId;

    @ExcelProperty("公司名称")
    private String companyName;

    @ExcelProperty("公司别名")
    private String companyNameAlias;

    @ExcelProperty("行驶时长(秒)")
    private Integer driveTime;

    @ExcelProperty("等待里程(km)")
    @NumberFormat("#.##")
    private Double waitMile;

    @ExcelProperty("司机姓名")
    private String driverName;

    @ExcelProperty("等待时长(秒)")
    private Integer waitTime;

    @ExcelProperty("司机状态")
    private boolean driverStatus;

    @ExcelProperty("车辆状态")
    private boolean vehicleStatus;

    @Schema(description = "发起地行政区划代码(order_create)")
    @ExcelProperty("发起地行政区划代码(order_create)")
    private Integer address;

    @Schema(description = "预计用车时间（order_create）")
    @ExcelProperty("预计用车时间（order_create）")
    private Long departTime;

    @Schema(description = "预计出发地点详细地址（order_create）")
    @ExcelProperty("预计出发地点详细地址（order_create）")
    private String departure;

    @Schema(description = "预计目的地（order_create）")
    @ExcelProperty("预计目的地（order_create）")
    private String destination;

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
}
