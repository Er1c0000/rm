package top.rangming.dt.module.dt.controller.admin.teachsubject.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.dt.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.dt.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 学员阶段培训分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeachSubjectPageReqVO extends PageParam {

    @Schema(description = "培训机构编号")
    private String inscode;

    @Schema(description = "驾校名称", example = "李四")
    private String schoolName;

    @Schema(description = "学员编号")
    private String stunum;

    @Schema(description = "学员姓名", example = "李四")
    private String studentName;

    @Schema(description = "学员身份证号")
    private String idcard;

    @Schema(description = "培训部分：	1:第一部分；	2:第二部分；	3:第三部分；	4:第四部分")
    private Integer subject;

    @Schema(description = "初审状态 0=待审核,1=初审通过,2=初审不通过,3=预警  dict_review_status", example = "2")
    private Integer checkStatus;



    @Schema(description = "学时是否上报交管 1：是，0：否")
    private Integer isReport;


    @Schema(description = "创建时间范围-开始（时间戳）")
    private Long createTime1;

    @Schema(description = "创建时间范围-结束（时间戳）")
    private Long createTime2;

    @Schema(description = "省平台审核时间范围-开始（时间戳）")
    private Long provinceVerifyTime1;

    @Schema(description = "省平台审核时间范围-结束（时间戳）")
    private Long provinceVerifyTime2;

    @Schema(description = "报名时间范围-开始（时间戳）")
    private Long ApplyDate1;

    @Schema(description = "报名时间范围-结束（时间戳）")
    private Long ApplyDate2;

    @Schema(description = "页码", example = "1")
    private Integer pageNo ;

    @Schema(description = "每页条数", example = "10")
    private Integer pageSize ;
}