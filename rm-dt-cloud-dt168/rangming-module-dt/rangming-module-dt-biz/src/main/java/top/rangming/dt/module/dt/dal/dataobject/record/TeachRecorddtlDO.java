package top.rangming.dt.module.dt.dal.dataobject.record;

import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@TableName("dt_teach_recorddtl")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class TeachRecorddtlDO extends BaseDO {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 培训科目ID，对应1、2、3、4
     */
    //@ExcelProperty("培训阶段")
    private Integer subjectid;
    @TableField(exist = false)
    private List<String> stunumList;

    /**
     * 课堂id
     */
   // @Excel(name = "课堂id")
    private String classId;

    /**
     * 培训机构编号
     */
    @ExcelProperty("培训机构编码")
    private String inscode;

    /**
     * 学员编号
     */
    @ExcelProperty("学员编号")
    private String stunum;

    @ExcelProperty("学员姓名")
    private String studentName;
    /**
     * 教练员编号
     */
    //@Excel(name = "教练员编号")
    private String coachnum;

    /**
     * 教练名称
     */
    //@Excel(name = "教练名称")
    private String coachName;

    /**
     * 教练车编号
     */
    //@Excel(name = "教练车编号")
    private String carnum;

    /**
     * 车牌号码
     */
   // @Excel(name = "车牌号码")
    private String licnum;

    /**
     * 计时终端编号
     */
    //@Excel(name = "计时终端编号")
    private String devnum;

    /**
     * 平台编号	计时平台或远程教育平台编号
     */
    //@Excel(name = "平台编号")
    private String platnum;

    /**
     * 电子教学日志编号
     */
   // @Excel(name = "电子教学日志编号")
    private String recnum;

    /**
     * 课程类型码 dt_common_class 1-实操 2-课堂教学 3-模拟器教学  4-远程教学
     */
    //@Excel(name = "课程类型码", readConverterExp = "1=实操,2=课堂教学,3=模拟器教学,4=远程教学")
    private Integer classCode;

    /**
     * 培训车型码 dt_common_traintype 数据字典维护，即C1、C2等
     */
   // @Excel(name = "培训车型码")
    private String traintype;

    /**
     * 培训部分码 dict_rule_subject
     */
    //@Excel(name = "培训部分码")
    private Integer partCode;

    /**
     * 培训项目码 dict_part_project
     */
    //@Excel(name = "培训项目码")
    private String projectCode;

    /**
     * 课程编码
     */
   // @Excel(name = "课程编码")
    private String subjcode;

    /**
     * 签到照片文件id
     */
    private String photo1;

    /**
     * 随机照片文件id
     */
    private String photo2;

    /**
     * 签退照片文件id
     */
    private String photo3;

    /**
     * 培训开始时间
     */
    //@Excel(name = "培训开始时间")
    private Date starttime;
    @TableField(exist = false)
    private Date reqstarttime;
    //要求开始时间
    @TableField(exist = false)
    private Date reqendtime;//要求结束时间
    /**
     * 培训结束时间
     */
    //@Excel(name = "培训结束时间")
    private Date endtime;

    /**
     * 培训学时	单位：min
     */
    //@Excel(name = "培训学时(分钟)")
    @ExcelProperty("累计培训时长(分钟)")
    private String duration;

    /**
     * 培训里程	单位：km，非实操时为0
     */
    //@Excel(name = "培训里程(公里)")
    private String mileage;

    /**
     * 培训平均速度	单位：km/h，非实操时为0
     */
   // @Excel(name = "培训平均速度")
    private String avevelocity;

    /**
     * 教练员点评
     */
    //@Excel(name = "教练员点评")
    private String coacmt;

    /**
     * 总累计学时min
     */
    //@Excel(name = "总累计学时(分钟)")
    private Long total;

    /**
     * 第一部分累计学时min
     */
    //@Excel(name = "第一部分累计学时(分钟)")
    private Long part1;

    /**
     * 第二部分总累计学时min
     */
    //@Excel(name = "第二部分累计学时(分钟)")
    private Long part2;

    /**
     * 第三部分总累计学时min
     */
    //@Excel(name = "第三部分累计学时(分钟)")
    private Long part3;

    /**
     * 第四部分总累计学时min
     */
   // @Excel(name = "第四部分累计学时(分钟)")
    private Long part4;

    /**
     * 评价记录id 0：未评价
     */
    //@Excel(name = "评价记录id 0：未评价")
    private Integer commentId;

    /**
     * 投诉记录id 0: 未投诉
     */
    //@Excel(name = "投诉记录id 0: 未投诉")
    private Integer complaintId;

    /**
     * 关联训练场地id，审核时更新
     */
   // @Excel(name = "关联训练场地")
    private Integer regionId;

    /**
     * 监管审核类型 1：手动审核，2：自动审核，3：手动+自动 dict_part_check_type
     */
    //@Excel(name = "监管审核类型", readConverterExp = "1=手动审核,2=自动审核,3=手动+自动")
    private Integer checkType;

    /**
     * 学时是否上报交管 1：是，0：否
     */
    //@Excel(name = "学时是否上报交管", readConverterExp = "1=是,0=否")
    private Integer isReport;

    /**
     * 审核不合格原因
     */
   // @Excel(name = "审核不合格原因")
    private String reasonid;

    /**
     * 复审审核不合格原因
     */
   // @Excel(name = "复审审核不合格原因")
    private String reasondesc;

    /**
     * 删除时间
     */
    //@Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /**
     * 初审有效时长，单位：分钟
     */
    //@Excel(name = "初审有效时长(分钟)")
    private Long examValidtime;

    /**
     * 复审有效时长，单位：分钟
     */
   // @Excel(name = "复审有效时长(分钟)")
    private Long reexamValidtime;

    /**
     * 终审有效时长，单位：分钟
     */
    //@Excel(name = "终审有效时长(分钟)")
    @ExcelProperty("终审有效时长(分钟)")
    private Long lastexamValidtime;

    /**
     * 监管审核有效里程
     */
    //@Excel(name = "监管审核有效里程(公里)")
    @ExcelProperty("有效里程(km")
    private String validMileage;

    /**
     * 终审有效时长，单位：分钟
     */
    //@Excel(name = "业务类型：1-培训日志，2-货运从业日志，3-考核日志")
    private Integer busiType;

    /**
     * 监管审核有效里程
     */
    //@Excel(name = "申诉状态，1-未申诉，2-待处理 3-已处理")
    private Integer appealStatus;

    private Integer checkState;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private String photo1Url;
    @TableField(exist = false)
    private String photo2Url;
    @TableField(exist = false)
    private String photo3Url;

    private String createBy;
    private String updateBy;
    private LocalDateTime updateTime;


    @Override
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("subjectid", getSubjectid())
                .append("classId", getClassId())
                .append("inscode", getInscode())
                .append("stunum", getStunum())
                .append("coachnum", getCoachnum())
                .append("coachName", getCoachName())
                .append("carnum", getCarnum())
                .append("licnum", getLicnum())
                .append("devnum", getDevnum())
                .append("platnum", getPlatnum())
                .append("recnum", getRecnum())
                .append("classCode", getClassCode())
                .append("traintype", getTraintype())
                .append("partCode", getPartCode())
                .append("projectCode", getProjectCode())
                .append("subjcode", getSubjcode())
                .append("photo1", getPhoto1())
                .append("photo2", getPhoto2())
                .append("photo3", getPhoto3())
                .append("starttime", getStarttime())
                .append("endtime", getEndtime())
                .append("duration", getDuration())
                .append("mileage", getMileage())
                .append("avevelocity", getAvevelocity())
                .append("coacmt", getCoacmt())
                .append("total", getTotal())
                .append("part1", getPart1())
                .append("part2", getPart2())
                .append("part3", getPart3())
                .append("part4", getPart4())
                .append("commentId", getCommentId())
                .append("complaintId", getComplaintId())
                .append("regionId", getRegionId())
                .append("checkType", getCheckType())
                .append("isReport", getIsReport())
                .append("reasonid", getReasonid())
                .append("reasondesc", getReasondesc())
                .append("createTime", getCreateTime())
                .append("createBy", getCreateBy())
                .append("updateTime", getUpdateTime())
                .append("updateBy", getUpdateBy())
                .append("deletedAt", getDeletedAt())
                .append("examValidtime", getExamValidtime())
                .append("reexamValidtime", getReexamValidtime())
                .append("lastexamValidtime", getLastexamValidtime())
                .append("validMileage", getValidMileage())
                .toString();
    }
}