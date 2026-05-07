package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 乘客投诉信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadRatedPassengerComplaintRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "17560")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "3621")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "订单号", example = "14236")
    @ExcelProperty("订单号")
    private String orderId;

    @Schema(description = "投诉时间")
    @ExcelProperty("投诉时间")
    private Long complaintTime;

    @Schema(description = "投诉内容")
    @ExcelProperty("投诉内容")
    private String detail;

    @Schema(description = "处理结果")
    @ExcelProperty("处理结果")
    private String result;

    @Schema(description = "乘客满意度反馈：0 未反馈,1 满意，2 基本满意， 3不满意", example = "2")
    @ExcelProperty("乘客满意度反馈：0 未反馈,1 满意，2 基本满意， 3不满意")
    private Integer status;

    @Schema(description = "投诉途径：0 企业应用 ,1 服务平台")
    @ExcelProperty("投诉途径：0 企业应用 ,1 服务平台")
    private Integer way;

    @Schema(description = "处理时间")
    @ExcelProperty("处理时间")
    private Long handleTime;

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

    @Schema(description = "机动车驾驶员姓名", example = "王五")
    @ExcelProperty("机动车驾驶员姓名")
    private String driverName;

    @Schema(description = "机动车驾驶证号", example = "24824")
    @ExcelProperty("机动车驾驶证号")
    private String licenseId;

    @Schema(description = "企业名称", example = "王五")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "车牌号")
    @ExcelProperty("车牌号")
    private String vehicleNo;

    @Schema(description = "驾驶员资格证号")
    @ExcelProperty("驾驶员资格证号")
    private String certificateNo;

    @Schema(description = "机动车驾驶员电话")
    @ExcelProperty("机动车驾驶员电话")
    private String driverPhone;

}