package top.rangming.dt.module.dt.controller.admin.record.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 学员电子教学日志详情 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RecorddtlRespVO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6582")
    @ExcelProperty("自增id")
    private Long id;

    @Schema(description = "培训科目ID，对应1、2、3、4", example = "13710")
    @ExcelProperty("培训科目ID，对应1、2、3、4")
    private Integer subjectid;

    @Schema(description = "课堂id", example = "5783")
    @ExcelProperty("课堂id")
    private String classId;

    @Schema(description = "培训机构编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("培训机构编号")
    private String inscode;

    @Schema(description = "学员编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("学员编号")
    private String stunum;

    @Schema(description = "教练员编号")
    @ExcelProperty("教练员编号")
    private String coachnum;

    @Schema(description = "教练名称", example = "芋艿")
    @ExcelProperty("教练名称")
    private String coachName;

    @Schema(description = "教练车编号")
    @ExcelProperty("教练车编号")
    private String carnum;

    @Schema(description = "车牌号码")
    @ExcelProperty("车牌号码")
    private String licnum;

    @Schema(description = "计时终端编号")
    @ExcelProperty("计时终端编号")
    private String devnum;

    @Schema(description = "平台编号	计时平台或远程教育平台编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("平台编号	计时平台或远程教育平台编号")
    private String platnum;

    @Schema(description = "电子教学日志编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("电子教学日志编号")
    private String recnum;

    @Schema(description = "课程类型码 dt_common_class 1-实操 2-课堂教学 3-模拟器教学  4-远程教学")
    @ExcelProperty("课程类型码 dt_common_class 1-实操 2-课堂教学 3-模拟器教学  4-远程教学")
    private Integer classCode;

    @Schema(description = "培训车型码 dt_common_traintype 数据字典维护，即C1、C2等", example = "2")
    @ExcelProperty("培训车型码 dt_common_traintype 数据字典维护，即C1、C2等")
    private String traintype;

    @Schema(description = "培训部分码 dict_rule_subject")
    @ExcelProperty("培训部分码 dict_rule_subject")
    private Integer partCode;

    @Schema(description = "培训项目码 dict_part_project")
    @ExcelProperty("培训项目码 dict_part_project")
    private String projectCode;

    @Schema(description = "课程编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("课程编码")
    private String subjcode;

    @Schema(description = "签到照片文件id")
    @ExcelProperty("签到照片文件id")
    private String photo1;

    @Schema(description = "随机照片文件id")
    @ExcelProperty("随机照片文件id")
    private String photo2;

    @Schema(description = "签退照片文件id")
    @ExcelProperty("签退照片文件id")
    private String photo3;

    @Schema(description = "培训开始时间")
    @ExcelProperty("培训开始时间")
    private LocalDateTime starttime;

    @Schema(description = "培训结束时间")
    @ExcelProperty("培训结束时间")
    private LocalDateTime endtime;

    @Schema(description = "培训学时	单位：min")
    @ExcelProperty("培训学时	单位：min")
    private String duration;

    @Schema(description = "培训里程	单位：km，非实操时为0")
    @ExcelProperty("培训里程	单位：km，非实操时为0")
    private String mileage;

    @Schema(description = "培训平均速度	单位：km/h，非实操时为0")
    @ExcelProperty("培训平均速度	单位：km/h，非实操时为0")
    private String avevelocity;

    @Schema(description = "教练员点评")
    @ExcelProperty("教练员点评")
    private String coacmt;

    @Schema(description = "总累计学时min")
    @ExcelProperty("总累计学时min")
    private Integer total;

    @Schema(description = "第一部分累计学时min")
    @ExcelProperty("第一部分累计学时min")
    private Integer part1;

    @Schema(description = "第二部分总累计学时min")
    @ExcelProperty("第二部分总累计学时min")
    private Integer part2;

    @Schema(description = "第三部分总累计学时min")
    @ExcelProperty("第三部分总累计学时min")
    private Integer part3;

    @Schema(description = "第四部分总累计学时min")
    @ExcelProperty("第四部分总累计学时min")
    private Integer part4;

    @Schema(description = "评价记录id 0：未评价", example = "32037")
    @ExcelProperty("评价记录id 0：未评价")
    private Integer commentId;

    @Schema(description = "投诉记录id 0: 未投诉", example = "12984")
    @ExcelProperty("投诉记录id 0: 未投诉")
    private Integer complaintId;

    @Schema(description = "关联训练场地id，审核时更新", example = "17966")
    @ExcelProperty("关联训练场地id，审核时更新")
    private Integer regionId;

    @Schema(description = "监管审核类型 1：手动审核，2：自动审核，3：手动+自动 dict_part_check_type", example = "1")
    @ExcelProperty("监管审核类型 1：手动审核，2：自动审核，3：手动+自动 dict_part_check_type")
    private Boolean checkType;

    @Schema(description = "学时是否上报交管 1：是，0：否")
    @ExcelProperty("学时是否上报交管 1：是，0：否")
    private Boolean isReport;

    @Schema(description = "审核不合格原因", example = "17051")
    @ExcelProperty("审核不合格原因")
    private String reasonid;

    @Schema(description = "复审审核不合格原因")
    @ExcelProperty("复审审核不合格原因")
    private String reasondesc;

    @Schema(description = "业务类型：1-培训日志，2-货运从业日志，3-考核日志", example = "2")
    @ExcelProperty("业务类型：1-培训日志，2-货运从业日志，3-考核日志")
    private Boolean busiType;

    @Schema(description = "申诉状态，1-未申诉，2-待处理 3-已处理", example = "1")
    @ExcelProperty("申诉状态，1-未申诉，2-待处理 3-已处理")
    private Boolean appealStatus;

    @Schema(description = "创建时间，即日志上传时间")
    @ExcelProperty("创建时间，即日志上传时间")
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

    @Schema(description = "初审有效时长，单位：分钟")
    @ExcelProperty("初审有效时长，单位：分钟")
    private Integer examValidtime;

    @Schema(description = "复审有效时长，单位：分钟")
    @ExcelProperty("复审有效时长，单位：分钟")
    private Integer reexamValidtime;

    @Schema(description = "终审有效时长，单位：分钟")
    @ExcelProperty("终审有效时长，单位：分钟")
    private Integer lastexamValidtime;

    @Schema(description = "监管审核有效里程")
    @ExcelProperty("监管审核有效里程")
    private String validMileage;

    @Schema(description = "审核状态0为未审核1为通过2为失败")
    @ExcelProperty("审核状态0为未审核1为通过2为失败")
    private Integer checkState;

    @Schema(description = "学员姓名", example = "芋艿")
    @ExcelProperty("学员姓名")
    private String studentName;

}
