package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 公司信息比对结果分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CompanyCompareResultPageReqVO extends PageParam {

    @Schema(description = "公司标识", example = "27584")
    private String companyId;

    @Schema(description = "出发 id", example = "27330")
    private Long departId;

    @Schema(description = "订单号", example = "9398")
    private String orderId;

    @Schema(description = "比对结果（0 一致，1 不一致，2 静态缺失，3 动态缺失）")
    private Integer resultCode;

    @Schema(description = "差异详情，存字段和值，方便前端展示")
    private String diffDetail;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "地区码")
    private Integer area;

}