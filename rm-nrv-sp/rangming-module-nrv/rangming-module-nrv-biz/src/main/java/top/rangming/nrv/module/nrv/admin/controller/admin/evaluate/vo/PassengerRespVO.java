package top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 乘客评价信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PassengerRespVO {

    @Schema(description = "评价主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1007")
    @ExcelProperty("评价主键")
    private Long id;

    @Schema(description = "公司标识", example = "28362")
    @ExcelProperty("公司标识")
    private String companyId;//公司名称要转换为中文

    /**
     * 企业简称
     */
    @Schema(description = "公司名称", example = "28362")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "订单号", example = "16826")
    @ExcelProperty("订单号")
    private String orderId;//订单编号

    @Schema(description = "评价时间")
    @ExcelProperty("评价时间")
    private Long evaluateTime;//评价时间

    @Schema(description = "服务满意度")
    @ExcelProperty("服务满意度")
    private Integer serviceScore;//

    @Schema(description = "驾驶员满意度")
    @ExcelProperty("驾驶员满意度")
    private Integer driverScore;//

    @Schema(description = "车辆满意度")
    @ExcelProperty("车辆满意度")
    private Integer vehicleScore;//

    @Schema(description = "评价详情")
    @ExcelProperty("评价详情")
    private String detail;//

    @Schema(description = "上车位置行政区划编号")
    @ExcelProperty("上车位置行政区划编号")
    private Integer onArea;//订单发起地区要转换为中文

    @Schema(description = "机动车驾驶证号", example = "26102")
    @ExcelProperty("机动车驾驶证号")
    private String licenseId;//驾驶证号

    @Schema(description = "驾驶员姓名", example = "张三")
    @ExcelProperty("驾驶员姓名")
    private String driverName;//驾驶员姓名

    @Schema(description = "车牌号")
    @ExcelProperty("车牌号")
    private String vehicleNo;//车牌号

}