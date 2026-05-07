package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@TableName("dt_teach_recorddtl")
public class DtTeachRecorddtl extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 培训科目ID，对应1、2、3、4
     */
    @Excel(name = "培训科目", readConverterExp = "1=科目一,2=科目二,3=科目三,4=科目四")
    private Integer subjectid;

    /**
     * 课堂id
     */
    @Excel(name = "课堂id")
    private String classId;

    /**
     * 培训机构编号
     */
    @Excel(name = "机构编号")
    private String inscode;

    /**
     * 学员编号
     */
    @Excel(name = "学员编号")
    private String stunum;

    /**
     * 教练员编号
     */
    @Excel(name = "教练员编号")
    private String coachnum;

    /**
     * 教练名称
     */
    @Excel(name = "教练名称")
    private String coachName;

    /**
     * 教练车编号
     */
    @Excel(name = "教练车编号")
    private String carnum;

    /**
     * 车牌号码
     */
    @Excel(name = "车牌号码")
    private String licnum;

    /**
     * 计时终端编号
     */
    @Excel(name = "计时终端编号")
    private String devnum;

    /**
     * 平台编号	计时平台或远程教育平台编号
     */
    @Excel(name = "平台编号")
    private String platnum;

    /**
     * 电子教学日志编号
     */
    @Excel(name = "电子教学日志编号")
    private String recnum;

    /**
     * 课程类型码 dt_common_class 1-实操 2-课堂教学 3-模拟器教学  4-远程教学
     */
    @Excel(name = "课程类型码", readConverterExp = "1=实操,2=课堂教学,3=模拟器教学,4=远程教学")
    private Integer classCode;

    /**
     * 培训车型码 dt_common_traintype 数据字典维护，即C1、C2等
     */
    @Excel(name = "培训车型码")
    private String traintype;

    /**
     * 培训部分码 dict_rule_subject
     */
    @Excel(name = "培训部分码")
    private Integer partCode;

    /**
     * 培训项目码 dict_part_project
     */
    @Excel(name = "培训项目码")
    private String projectCode;

    /**
     * 课程编码
     */
    @Excel(name = "课程编码")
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
    @Excel(name = "培训开始时间")
    private String starttime;

    /**
     * 培训结束时间
     */
    @Excel(name = "培训结束时间")
    private String endtime;

    /**
     * 培训学时	单位：min
     */
    @Excel(name = "培训学时(分钟)")
    private String duration;

    /**
     * 培训里程	单位：km，非实操时为0
     */
    @Excel(name = "培训里程(公里)")
    private String mileage;

    /**
     * 培训平均速度	单位：km/h，非实操时为0
     */
    @Excel(name = "培训平均速度")
    private String avevelocity;

    /**
     * 教练员点评
     */
    @Excel(name = "教练员点评")
    private String coacmt;

    /**
     * 总累计学时min
     */
    @Excel(name = "总累计学时(分钟)")
    private Long total;

    /**
     * 第一部分累计学时min
     */
    @Excel(name = "第一部分累计学时(分钟)")
    private Long part1;

    /**
     * 第二部分总累计学时min
     */
    @Excel(name = "第二部分累计学时(分钟)")
    private Long part2;

    /**
     * 第三部分总累计学时min
     */
    @Excel(name = "第三部分累计学时(分钟)")
    private Long part3;

    /**
     * 第四部分总累计学时min
     */
    @Excel(name = "第四部分累计学时(分钟)")
    private Long part4;

    /**
     * 评价记录id 0：未评价
     */
    @Excel(name = "评价记录id 0：未评价")
    private Integer commentId;

    /**
     * 投诉记录id 0: 未投诉
     */
    @Excel(name = "投诉记录id 0: 未投诉")
    private Integer complaintId;

    /**
     * 关联训练场地id，审核时更新
     */
    @Excel(name = "关联训练场地")
    private Integer regionId;

    /**
     * 监管审核类型 1：手动审核，2：自动审核，3：手动+自动 dict_part_check_type
     */
    @Excel(name = "监管审核类型", readConverterExp = "1=手动审核,2=自动审核,3=手动+自动")
    private Integer checkType;

    /**
     * 学时是否上报交管 1：是，0：否
     */
    @Excel(name = "学时是否上报交管", readConverterExp = "1=是,0=否")
    private Integer isReport;

    /**
     * 审核不合格原因
     */
    @Excel(name = "审核不合格原因")
    private String reasonid;

    /**
     * 复审审核不合格原因
     */
    @Excel(name = "复审审核不合格原因")
    private String reasondesc;

    /**
     * 删除时间
     */
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /**
     * 初审有效时长，单位：分钟
     */
    @Excel(name = "初审有效时长(分钟)")
    private Long examValidtime;

    /**
     * 复审有效时长，单位：分钟
     */
    @Excel(name = "复审有效时长(分钟)")
    private Long reexamValidtime;

    /**
     * 终审有效时长，单位：分钟
     */
    @Excel(name = "终审有效时长(分钟)")
    private Long lastexamValidtime;

    /**
     * 监管审核有效里程
     */
    @Excel(name = "监管审核有效里程(公里)")
    private String validMileage;

    /**
     * 终审有效时长，单位：分钟
     */
    @Excel(name = "业务类型：1-培训日志，2-货运从业日志，3-考核日志")
    private Integer busiType;

    /**
     * 监管审核有效里程
     */
    @Excel(name = "申诉状态，1-未申诉，2-待处理 3-已处理")
    private Integer appealStatus;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private String photo1Url;
    @TableField(exist = false)
    private String photo2Url;
    @TableField(exist = false)
    private String photo3Url;

    public String getPhoto1Url() {
        return photo1Url;
    }

    public void setPhoto1Url(String photo1Url) {
        this.photo1Url = photo1Url;
    }

    public String getPhoto3Url() {
        return photo3Url;
    }

    public void setPhoto3Url(String photo3Url) {
        this.photo3Url = photo3Url;
    }

    public String getPhoto2Url() {
        return photo2Url;
    }

    public void setPhoto2Url(String photo2Url) {
        this.photo2Url = photo2Url;
    }

    @Override
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    @Override
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Integer getSubjectid() {
        return subjectid;
    }

    public void setSubjectid(Integer subjectid) {
        this.subjectid = subjectid;
    }

    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getCoachnum() {
        return coachnum;
    }

    public void setCoachnum(String coachnum) {
        this.coachnum = coachnum;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getCarnum() {
        return carnum;
    }

    public void setCarnum(String carnum) {
        this.carnum = carnum;
    }

    public String getLicnum() {
        return licnum;
    }

    public void setLicnum(String licnum) {
        this.licnum = licnum;
    }

    public String getDevnum() {
        return devnum;
    }

    public void setDevnum(String devnum) {
        this.devnum = devnum;
    }

    public String getPlatnum() {
        return platnum;
    }

    public void setPlatnum(String platnum) {
        this.platnum = platnum;
    }

    public String getRecnum() {
        return recnum;
    }

    public void setRecnum(String recnum) {
        this.recnum = recnum;
    }

    public Integer getClassCode() {
        return classCode;
    }

    public void setClassCode(Integer classCode) {
        this.classCode = classCode;
    }

    public String getTraintype() {
        return traintype;
    }

    public void setTraintype(String traintype) {
        this.traintype = traintype;
    }

    public Integer getPartCode() {
        return partCode;
    }

    public void setPartCode(Integer partCode) {
        this.partCode = partCode;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public String getSubjcode() {
        return subjcode;
    }

    public void setSubjcode(String subjcode) {
        this.subjcode = subjcode;
    }

    public String getPhoto1() {
        return photo1;
    }

    public void setPhoto1(String photo1) {
        this.photo1 = photo1;
    }

    public String getPhoto2() {
        return photo2;
    }

    public void setPhoto2(String photo2) {
        this.photo2 = photo2;
    }

    public String getPhoto3() {
        return photo3;
    }

    public void setPhoto3(String photo3) {
        this.photo3 = photo3;
    }

    public String getStarttime() {
        return starttime;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime;
    }

    public String getEndtime() {
        return endtime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getMileage() {
        return mileage;
    }

    public void setMileage(String mileage) {
        this.mileage = mileage;
    }

    public String getAvevelocity() {
        return avevelocity;
    }

    public void setAvevelocity(String avevelocity) {
        this.avevelocity = avevelocity;
    }

    public String getCoacmt() {
        return coacmt;
    }

    public void setCoacmt(String coacmt) {
        this.coacmt = coacmt;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Long getPart1() {
        return part1;
    }

    public void setPart1(Long part1) {
        this.part1 = part1;
    }

    public Long getPart2() {
        return part2;
    }

    public void setPart2(Long part2) {
        this.part2 = part2;
    }

    public Long getPart3() {
        return part3;
    }

    public void setPart3(Long part3) {
        this.part3 = part3;
    }

    public Long getPart4() {
        return part4;
    }

    public void setPart4(Long part4) {
        this.part4 = part4;
    }

    public Integer getCommentId() {
        return commentId;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }

    public Integer getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(Integer complaintId) {
        this.complaintId = complaintId;
    }

    public Integer getRegionId() {
        return regionId;
    }

    public void setRegionId(Integer regionId) {
        this.regionId = regionId;
    }

    public Integer getCheckType() {
        return checkType;
    }

    public void setCheckType(Integer checkType) {
        this.checkType = checkType;
    }

    public Integer getIsReport() {
        return isReport;
    }

    public void setIsReport(Integer isReport) {
        this.isReport = isReport;
    }

    public String getReasonid() {
        return reasonid;
    }

    public void setReasonid(String reasonid) {
        this.reasonid = reasonid;
    }

    public String getReasondesc() {
        return reasondesc;
    }

    public void setReasondesc(String reasondesc) {
        this.reasondesc = reasondesc;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public Long getExamValidtime() {
        return examValidtime;
    }

    public void setExamValidtime(Long examValidtime) {
        this.examValidtime = examValidtime;
    }

    public Long getReexamValidtime() {
        return reexamValidtime;
    }

    public void setReexamValidtime(Long reexamValidtime) {
        this.reexamValidtime = reexamValidtime;
    }

    public Long getLastexamValidtime() {
        return lastexamValidtime;
    }

    public void setLastexamValidtime(Long lastexamValidtime) {
        this.lastexamValidtime = lastexamValidtime;
    }

    public String getValidMileage() {
        return validMileage;
    }

    public void setValidMileage(String validMileage) {
        this.validMileage = validMileage;
    }

    public Integer getBusiType() {
        return busiType;
    }

    public void setBusiType(Integer busiType) {
        this.busiType = busiType;
    }

    public Integer getAppealStatus() {
        return appealStatus;
    }

    public void setAppealStatus(Integer appealStatus) {
        this.appealStatus = appealStatus;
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