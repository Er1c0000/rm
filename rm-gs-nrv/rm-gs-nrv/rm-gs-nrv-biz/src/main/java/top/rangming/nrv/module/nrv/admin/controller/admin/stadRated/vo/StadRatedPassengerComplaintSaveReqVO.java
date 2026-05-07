package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 乘客投诉信息新增/修改 Request VO")
@Data
public class StadRatedPassengerComplaintSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "17560")
    private Long id;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "3621")
    @NotEmpty(message = "公司标识不能为空")
    private String companyId;

    @Schema(description = "订单号", example = "14236")
    private String orderId;

    @Schema(description = "投诉时间")
    private Long complaintTime;

    @Schema(description = "投诉内容")
    private String detail;

    @Schema(description = "处理结果")
    private String result;

    @Schema(description = "乘客满意度反馈：0 未反馈,1 满意，2 基本满意， 3不满意", example = "2")
    private Integer status;

    @Schema(description = "投诉途径：0 企业应用 ,1 服务平台")
    private Integer way;

    @Schema(description = "处理时间")
    private Long handleTime;

    @Schema(description = "预留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据库更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "上车位置行政区划编号")
    private Integer onArea;

    @Schema(description = "机动车驾驶员姓名", example = "王五")
    private String driverName;

    @Schema(description = "机动车驾驶证号", example = "24824")
    private String licenseId;

    @Schema(description = "企业名称", example = "王五")
    private String companyName;

    @Schema(description = "车牌号")
    private String vehicleNo;

    @Schema(description = "驾驶员资格证号")
    private String certificateNo;

    @Schema(description = "机动车驾驶员电话")
    private String driverPhone;

}