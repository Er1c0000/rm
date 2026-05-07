package top.rangming.dt.module.dt.controller.admin.device.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.dt.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.dt.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 计时终端分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DevicePageReqVO extends PageParam {

    @Schema(description = "终端编号	统一编号")
    private String devnum;

    @Schema(description = "关联培训机构的名称", example = "李四")
    private String schoolName;

    @Schema(description = "计时终端类型	1:车载计程计时终端 2:课堂教学计时终端 3:模拟训练计时终端", example = "1")
    private Integer termtype;

    @Schema(description = "终端绑定的车辆编号")
    private String bindCarnum;

    @Schema(description = "终端绑定状态：0-待绑定；1-已绑定；2-已解绑；", example = "1")
    private Integer bindStatus;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", example = "1")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", example = "2")
    private Integer checkStatus;

    @Schema(description = "拉黑状态：dict_black_status 0未拉黑  1已拉黑", example = "2")
    private Integer blackStatus;

    @Schema(description = "删除状态:delstatus  0-正常   1.删除", example = "1")
    private Integer delstatus;

}