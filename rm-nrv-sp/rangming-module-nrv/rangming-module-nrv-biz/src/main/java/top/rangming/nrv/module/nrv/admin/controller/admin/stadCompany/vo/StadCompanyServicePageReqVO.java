package top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.nrv.framework.common.pojo.PageParam;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 企业营运数据分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadCompanyServicePageReqVO extends PageParam {

    @Schema(description = "订单id", example = "13623")
    private String orderId;

    @Schema(description = "公司id", example = "20481")
    private String companyId;

    @Schema(description = "乘客id", example = "635")
    private String passengerId;

    @Schema(description = "驾驶员id", example = "24301")
    private String driverId;

    @Schema(description = "上车地点")
    private String departure;

    @Schema(description = "下车地点")
    private String destination;

    @Schema(description = "订单发起时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] orderTime;

    @Schema(description = "订单支付时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] payTime;

    @Schema(description = "地区编码")
    private String address;

    @Schema(description = "预留字段")
    private String reserved;

    @Schema(description = "预留字段")
    private String reserved2;

}