package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 司机信息比对结果分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DriverCompareResultPageReqVO extends PageParam {

    @Schema(description = "驾驶证号")
    private String licenseNo;

    @Schema(description = "比对结果（0 一致，1 不一致，2 部分缺失，3 异常）")
    private Integer resultCode;

    private Integer area;

}