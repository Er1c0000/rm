package top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 乘客投诉信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PassengerComplaintPageReqVO extends PageParam {

    @Schema(description = "公司标识", example = "25272")
    private String companyId;

    @Schema(description = "订单号", example = "20655")
    private String orderId;

    @Schema(description = "投诉时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] complaintTime;

    @Schema(description = "投诉内容")
    private String detail;

    @Schema(description = "处理结果")
    private String result;

    @Schema(description = "乘客满意度反馈：0 未反馈（default） ,1 满意，2 基本满意， 3不满意", example = "1")
    private Integer status;

    @Schema(description = "投诉途径：0 企业应用 ,1 服务平台")
    private Integer way;

    @Schema(description = "处理时间")
    private Long handleTime;

    @Schema(description = "保留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据库更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "上车位置行政区划编号")
    private Integer onArea;

    @Schema(description = "机动车驾驶证号", example = "32624")
    private String licenseId;

    @Schema(description = "驾驶员姓名", example = "王五")
    private String driverName;

    @Schema(description = "车牌号")
    private String vehicleNo;

}