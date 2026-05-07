package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 乘客评价信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadRatedPassengerRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4432")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "公司标识", example = "11183")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "订单号", example = "4782")
    @ExcelProperty("订单号")
    private String orderId;

    @Schema(description = "评价时间")
    @ExcelProperty("评价时间")
    private Long evaluateTime;

    @Schema(description = "服务满意度")
    @ExcelProperty("服务满意度")
    private Integer serviceScore;

    @Schema(description = "驾驶员满意度")
    @ExcelProperty("驾驶员满意度")
    private Integer driverScore;

    @Schema(description = "车辆满意度")
    @ExcelProperty("车辆满意度")
    private Integer vehicleScore;

    @Schema(description = "评价内容")
    @ExcelProperty("评价内容")
    private String detail;

    @Schema(description = "预留字段")
    @ExcelProperty("预留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    @ExcelProperty("数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据库更新时间")
    @ExcelProperty("数据库更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "上车位置行政区划编号")
    @ExcelProperty("上车位置行政区划编号")
    private Integer onArea;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    @ExcelProperty("机动车驾驶员姓名")
    private String driverName;

    @Schema(description = "机动车驾驶证号", example = "9704")
    @ExcelProperty("机动车驾驶证号")
    private String licenseId;

    @Schema(description = "企业名称", example = "王五")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "经营许可证号")
    @ExcelProperty("经营许可证号")
    private String certificate;

    @Schema(description = "车牌号")
    @ExcelProperty("车牌号")
    private String vehicleNo;

    @Schema(description = "驾驶员资格证号")
    @ExcelProperty("驾驶员资格证号")
    private String certificateNo;

}