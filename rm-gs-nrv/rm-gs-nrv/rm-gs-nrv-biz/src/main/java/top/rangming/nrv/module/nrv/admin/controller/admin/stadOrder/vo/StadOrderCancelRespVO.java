package top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 删除订单统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadOrderCancelRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30228")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "公司标识", example = "24617")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "上车地点行政区划代码")
    @ExcelProperty("上车地点行政区划代码")
    private Integer address;

    @Schema(description = "订单编号", example = "8764")
    @ExcelProperty("订单编号")
    private String orderId;

    @Schema(description = "订单时间")
    @ExcelProperty("订单时间")
    private Long orderTime;

    @Schema(description = "订单撤销时间")
    @ExcelProperty("订单撤销时间")
    private Long cancelTime;

    @Schema(description = "撤销发起方")
    @ExcelProperty("撤销发起方")
    private String operator;

    @Schema(description = "撤销类型代码")
    @ExcelProperty("撤销类型代码")
    private String cancelTypeCode;

    @Schema(description = "撤销或违约原因", example = "不好")
    @ExcelProperty("撤销或违约原因")
    private String cancelReason;

    @Schema(description = "保留字段")
    @ExcelProperty("保留字段")
    private String reserved;

    @Schema(description = "数据插入时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("数据插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "公司名称", example = "张三")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "机动车驾驶员标识", example = "509")
    @ExcelProperty("机动车驾驶员标识")
    private String licenseId;

    @Schema(description = "机动车驾驶员姓名", example = "赵六")
    @ExcelProperty("机动车驾驶员姓名")
    private String driverName;

    @Schema(description = "营运证号")
    @ExcelProperty("营运证号")
    private String certificate;

    @Schema(description = "车牌")
    @ExcelProperty("车牌")
    private String vehicleNo;

}