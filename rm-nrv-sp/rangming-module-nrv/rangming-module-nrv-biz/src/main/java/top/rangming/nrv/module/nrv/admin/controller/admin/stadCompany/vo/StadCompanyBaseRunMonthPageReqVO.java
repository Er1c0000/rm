package top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 平台基本运行情况月分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadCompanyBaseRunMonthPageReqVO extends PageParam {

    @Schema(description = "统计时间月")
    private Long showMonth;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "经营范围（1、网约车 2、出租车）")
    private Integer businessScope;

    @Schema(description = "累计许可平台数", example = "5782")
    private Integer allAllowCompanyCount;

    @Schema(description = "新增许可平台数", example = "12571")
    private Integer addAllowCompanyCount;

    @Schema(description = "新增许可平台名称，用逗号隔开")
    private String addAllowCompanyNames;

    @Schema(description = "累计许可的驾驶员数", example = "17254")
    private Integer allAllowDriverCount;

    @Schema(description = "申请中的驾驶员数", example = "20146")
    private Integer applyingDriverCount;

    @Schema(description = "累计许可的车辆数", example = "13413")
    private Integer allAllowVehicleCount;

    @Schema(description = "申请中的车辆数", example = "16025")
    private Integer applyingVehicleCount;

    @Schema(description = "接单平台数", example = "1730")
    private Integer companyCount;

    @Schema(description = "当月订单数", example = "1212")
    private Integer orderCount;

    @Schema(description = "当月接单驾驶员数", example = "12120")
    private Integer driverCount;

    @Schema(description = "当月接单车辆数", example = "16011")
    private Integer vehicleCount;

    @Schema(description = "当月合规接单驾驶员数", example = "14764")
    private Integer allowDriverCount;

    @Schema(description = "当月合规接单车辆数", example = "23219")
    private Integer allowVehicleCount;

    @Schema(description = "当月合规接单驾驶员完成的订单数", example = "17195")
    private Integer allowDriverOrderCount;

    @Schema(description = "当月合规接单车辆完成的订单数", example = "12862")
    private Integer allowVehicleOrderCount;

    @Schema(description = "当月双合规完成的订单数", example = "31048")
    private Integer allAllowOrderCount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}