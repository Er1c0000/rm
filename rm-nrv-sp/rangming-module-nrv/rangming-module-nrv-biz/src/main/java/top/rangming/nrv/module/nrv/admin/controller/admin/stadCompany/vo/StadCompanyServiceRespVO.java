package top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 企业营运数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadCompanyServiceRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8397")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "订单id", example = "13623")
    @ExcelProperty("订单id")
    private String orderId;

    @Schema(description = "公司id", example = "20481")
    @ExcelProperty("公司id")
    private String companyId;

    @Schema(description = "乘客id", example = "635")
    @ExcelProperty("乘客id")
    private String passengerId;

    @Schema(description = "驾驶员id", example = "24301")
    @ExcelProperty("驾驶员id")
    private String driverId;

    @Schema(description = "上车地点")
    @ExcelProperty("上车地点")
    private String departure;

    @Schema(description = "下车地点")
    @ExcelProperty("下车地点")
    private String destination;

    @Schema(description = "订单发起时间")
    @ExcelProperty("订单发起时间")
    private Long orderTime;

    @Schema(description = "订单支付时间")
    @ExcelProperty("订单支付时间")
    private Long payTime;

    @Schema(description = "地区编码")
    @ExcelProperty("地区编码")
    private String address;

    @Schema(description = "预留字段")
    @ExcelProperty("预留字段")
    private String reserved;

    @Schema(description = "预留字段")
    @ExcelProperty("预留字段")
    private String reserved2;

}