package top.rangming.dt.module.dt.controller.admin.teachsubject.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 学员阶段培训 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TeachSubjectRespVO {

    @Schema(description = "唯一标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "4653")
    @ExcelProperty("唯一标识")
    private Integer id;

    @Schema(description = "培训机构编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("培训机构编号")
    private String inscode;

    @Schema(description = "驾校名称", example = "李四")
    @ExcelProperty("驾校名称")
    private String schoolName;

    @Schema(description = "学员编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("学员编号")
    private String stunum;

    @Schema(description = "学员姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("学员姓名")
    private String studentName;

    @Schema(description = "学员身份证号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("学员身份证号")
    private String idcard;

    @Schema(description = "培训部分：	1:第一部分；	2:第二部分；	3:第三部分；	4:第四部分", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("培训部分：	1:第一部分；	2:第二部分；	3:第三部分；	4:第四部分")
    private Integer subject;

    @Schema(description = "培训部分总学时")
    @ExcelProperty("培训部分总学时")
    private Integer totaltime;

    @Schema(description = "实车教学学时")
    @ExcelProperty("实车教学学时")
    private Integer vehicletime;

    @Schema(description = "课堂教学学时")
    @ExcelProperty("课堂教学学时")
    private Integer classtime;

    @Schema(description = "模拟器教学学时")
    @ExcelProperty("模拟器教学学时")
    private Integer simulatortime;

    @Schema(description = "远程教学学时")
    @ExcelProperty("远程教学学时")
    private Integer networktime;

    @Schema(description = "培训车型：	00-无，01- A1，02-A2，03-A3，11-B1，12-B2，21-C1，22-C2，23-C3，24-C4，25-C5，31-D，32-E，33-F，41-M，42-N，43-P", example = "2")
    @ExcelProperty("培训车型：	00-无，01- A1，02-A2，03-A3，11-B1，12-B2，21-C1，22-C2，23-C3，24-C4，25-C5，31-D，32-E，33-F，41-M，42-N，43-P")
    private String teachtype;

    @Schema(description = "单位：分钟，本次上报本培训部分的初审总学时", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单位：分钟，本次上报本培训部分的初审总学时")
    private String duration;

    @Schema(description = "考核结果")
    @ExcelProperty("考核结果")
    private Integer examresult;

    @Schema(description = "培训里程,非第三部分时可置“0”")
    @ExcelProperty("培训里程,非第三部分时可置“0”")
    private String mileage;

    @Schema(description = "电子培训部分记录表PDF文件ID", example = "23542")
    @ExcelProperty("电子培训部分记录表PDF文件ID")
    private String pdfid;

    @Schema(description = "培训机构电子签章数据")
    @ExcelProperty("培训机构电子签章数据")
    private String esignature;

    @Schema(description = "学时组成 1：实车教学；2：课堂教学；3：模拟器教学；4：远程教学；5：混合", example = "2")
    @ExcelProperty("学时组成 1：实车教学；2：课堂教学；3：模拟器教学；4：远程教学；5：混合")
    private String rectype;

    @Schema(description = "学时记录编号")
    @ExcelProperty("学时记录编号")
    private String recArray;

    @Schema(description = "初审状态 0=待审核,1=初审通过,2=初审不通过,3=预警  dict_review_status", example = "2")
    @ExcelProperty("初审状态 0=待审核,1=初审通过,2=初审不通过,3=预警  dict_review_status")
    private Integer checkStatus;

    @Schema(description = "初审预警原因或初审不通过原因", example = "19036")
    @ExcelProperty("初审预警原因或初审不通过原因")
    private String checkReasonid;

    @Schema(description = "审核不合格原因", example = "19587")
    @ExcelProperty("审核不合格原因")
    private String reasonid;

    @Schema(description = "复审状态 0=待审核,1=复审通过,2=复审不通过")
    @ExcelProperty("复审状态 0=待审核,1=复审通过,2=复审不通过")
    private Boolean isReview;

    @Schema(description = "复审时间")
    @ExcelProperty("复审时间")
    private LocalDateTime reviewTime;

    @Schema(description = "复审人")
    @ExcelProperty("复审人")
    private String reviewBy;

    @Schema(description = "监管审核有效里程")
    @ExcelProperty("监管审核有效里程")
    private String validMileage;

    @Schema(description = "学时是否上报交管 1：是，0：否")
    @ExcelProperty("学时是否上报交管 1：是，0：否")
    private Integer isReport;

    @Schema(description = "阶段学时通过审核标志:1=人工审核,2=系统审核", example = "23249")
    @ExcelProperty("阶段学时通过审核标志:1=人工审核,2=系统审核")
    private Integer valid;

    @Schema(description = "本次的审核认可总学时，单位min")
    @ExcelProperty("本次的审核认可总学时，单位min")
    private String validTime;

    @Schema(description = "本培训部分需要补学的学时，单位min")
    @ExcelProperty("本培训部分需要补学的学时，单位min")
    private String needFulTime;

    @Schema(description = "本次的审核合格总学时，单位min")
    @ExcelProperty("本次的审核合格总学时，单位min")
    private String qualifiedDuration;

    @Schema(description = "本次的审核不合格总学时，n分钟")
    @ExcelProperty("本次的审核不合格总学时，n分钟")
    private String totalInvalidTime;

    @Schema(description = "审查时间")
    @ExcelProperty("审查时间")
    private LocalDateTime checkedAt;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String createBy;

    @Schema(description = "更新人")
    @ExcelProperty("更新人")
    private String updateBy;

    @Schema(description = "删除时间")
    @ExcelProperty("删除时间")
    private LocalDateTime deletedAt;

}