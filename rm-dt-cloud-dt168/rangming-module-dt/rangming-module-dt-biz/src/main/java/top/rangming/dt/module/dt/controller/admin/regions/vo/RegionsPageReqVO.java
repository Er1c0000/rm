package top.rangming.dt.module.dt.controller.admin.regions.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.dt.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.dt.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 驾校教学区域分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RegionsPageReqVO extends PageParam {

    @Schema(description = "驾校名称", example = "王五")
    private String schoolName;

    @Schema(description = "教学区域名称", example = "张三")
    private String regionsName;

    @Schema(description = "教学区域地址")
    private String address;

    @Schema(description = "已投放车辆数")
    private String curvehnum;

    @Schema(description = "类型：1主训练场  2分训场", example = "1")
    private Integer siteType;

    @Schema(description = "场地性质（租赁/自有）")
    private String regionProperty;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", example = "1")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", example = "2")
    private Integer checkStatus;

    @Schema(description = "培训机构编号	社会统一信用代码")
    private String creditcode;



}