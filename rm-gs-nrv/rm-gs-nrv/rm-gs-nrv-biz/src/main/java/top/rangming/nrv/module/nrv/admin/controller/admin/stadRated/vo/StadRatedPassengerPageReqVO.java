package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 乘客评价信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadRatedPassengerPageReqVO extends PageParam {

    @Schema(description = "公司标识", example = "11183")
    private String companyId;

    @Schema(description = "订单号", example = "4782")
    private String orderId;

    @Schema(description = "评价时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] evaluateTime;

    @Schema(description = "服务满意度")
    private Integer serviceScore;

    @Schema(description = "驾驶员满意度")
    private Integer driverScore;

    @Schema(description = "车辆满意度")
    private Integer vehicleScore;

    @Schema(description = "评价内容")
    private String detail;

    @Schema(description = "预留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] insertTime;

    @Schema(description = "数据库更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] modifyTime;

    @Schema(description = "上车位置行政区划编号")
    private Integer onArea;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    private String driverName;

    @Schema(description = "机动车驾驶证号", example = "9704")
    private String licenseId;

    @Schema(description = "企业名称", example = "王五")
    private String companyName;

    @Schema(description = "经营许可证号")
    private String certificate;

    @Schema(description = "车牌号")
    private String vehicleNo;

    @Schema(description = "驾驶员资格证号")
    private String certificateNo;

}