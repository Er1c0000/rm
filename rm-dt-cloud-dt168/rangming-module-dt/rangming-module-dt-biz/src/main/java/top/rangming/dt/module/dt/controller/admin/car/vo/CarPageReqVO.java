package top.rangming.dt.module.dt.controller.admin.car.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.dt.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.dt.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 车辆信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarPageReqVO extends PageParam {

    @Schema(description = "教练车编号	统一编号")
    private String carnum;

    @Schema(description = "培训机构名称", example = "王五")
    private String schoolName;

    @Schema(description = "车辆牌号")
    private String licnum;

    @Schema(description = "培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P", example = "1")
    private String perdritype;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", example = "1")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", example = "2")
    private Integer checkStatus;

    @Schema(description = "拉黑状态：dict_black_status 0未拉黑  1已拉黑", example = "1")
    private Integer blackStatus;

    @Schema(description = "删除状态:delstatus  0-正常   1.删除", example = "1")
    private Integer delstatus;

    @Schema(description = "培训状态采用1位数字码，定义如下： 1:正常 2:停训", example = "2")
    private Integer busistatus;

    @Schema(description = "0-停用，1-正常", example = "1")
    private Integer carStatus;

    @Schema(description = "培训机构编号	社会统一信用代码")
    private String creditcode;

}