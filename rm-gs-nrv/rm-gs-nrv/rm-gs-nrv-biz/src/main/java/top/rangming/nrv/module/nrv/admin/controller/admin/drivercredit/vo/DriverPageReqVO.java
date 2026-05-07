package top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 驾驶员信誉信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DriverPageReqVO extends PageParam {

    @Schema(description = "公司标识", example = "31881")
    private String companyId;

    private String companyName;

    @Schema(description = "机动车驾驶证号", example = "5232")
    private String licenseId;

    @Schema(description = "服务质量信誉等级")
    private Integer level;

    @Schema(description = "服务质量信誉考核日期")
    private Long testDate;

    @Schema(description = "服务质量信誉考核机构")
    private String testDepartment;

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

    private List<String> companyIds;

}