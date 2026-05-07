package top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 24小时订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StadOperatePayDayOrder24hPageReqVO extends PageParam {

    @Schema(description = "统计时间月")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", example = "21656")
    private String companyId;

    @Schema(description = "0点到1点订单量")
    private Integer ordertime01;

    @Schema(description = "1点到2点订单量")
    private Integer ordertime12;

    @Schema(description = "2点到3点订单量")
    private Integer ordertime23;

    @Schema(description = "3点到4点订单量")
    private Integer ordertime34;

    @Schema(description = "4点到5点订单量")
    private Integer ordertime45;

    @Schema(description = "5点到6点订单量")
    private Integer ordertime56;

    @Schema(description = "6点到7点订单量")
    private Integer ordertime67;

    @Schema(description = "7点到8点订单量")
    private Integer ordertime78;

    @Schema(description = "8点到9点订单量")
    private Integer ordertime89;

    @Schema(description = "9点到10点订单量")
    private Integer ordertime910;

    @Schema(description = "10点到11点订单量")
    private Integer ordertime1011;

    @Schema(description = "11点到12点订单量")
    private Integer ordertime1112;

    @Schema(description = "12点到13点订单量")
    private Integer ordertime1213;

    @Schema(description = "13点到14点订单量")
    private Integer ordertime1314;

    @Schema(description = "14点到15点订单量")
    private Integer ordertime1415;

    @Schema(description = "15点到16点订单量")
    private Integer ordertime1516;

    @Schema(description = "16点到17点订单量")
    private Integer ordertime1617;

    @Schema(description = "17点到18点订单量")
    private Integer ordertime1718;

    @Schema(description = "18点到19点订单量")
    private Integer ordertime1819;

    @Schema(description = "19点到20点订单量")
    private Integer ordertime1920;

    @Schema(description = "20点到21点订单量")
    private Integer ordertime2021;

    @Schema(description = "21点到22点订单量")
    private Integer ordertime2122;

    @Schema(description = "22点到23点订单量")
    private Integer ordertime2223;

    @Schema(description = "23点到24点订单量")
    private Integer ordertime2324;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}