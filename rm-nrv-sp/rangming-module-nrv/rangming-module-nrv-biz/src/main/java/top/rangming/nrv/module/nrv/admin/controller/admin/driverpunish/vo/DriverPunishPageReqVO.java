package top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 驾驶员处罚信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DriverPunishPageReqVO extends PageParam {

    @Schema(description = "公司标识", example = "3739")
    private String companyId;

    @Schema(description = "机动车驾驶证号", example = "11295")
    private String licenseId;

    @Schema(description = "处罚时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] punishTime;

    @Schema(description = "处罚原因", example = "不喜欢")
    private String punishReason;

    @Schema(description = "处罚结果")
    private String punishResult;

    @Schema(description = "保留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据库更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "注册地行政区划编号")
    private Integer onArea;

    @Schema(description = "驾驶员姓名", example = "赵六")
    private String driverName;

    @Schema(description = "公司名称，全称或简称")
    private String companyName;

}