package top.rangming.dt.module.dt.controller.admin.security.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.dt.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.dt.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 安全员分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SecurityPageReqVO extends PageParam {

    @Schema(description = "驾校名称", example = "李四")
    private String schoolName;

    @Schema(description = "姓名", example = "王五")
    private String securityName;

    @Schema(description = "准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String teachpermitted;

    @Schema(description = "供职状态	0:在职 1:离职", example = "1")
    private Integer employstatus;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", example = "1")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", example = "1")
    private Integer checkStatus;

    @Schema(description = "证件类型", example = "2")
    private String cardType;

    @Schema(description = "证件号")
    private String cardNumber;

}