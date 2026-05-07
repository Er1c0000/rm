package com.dtsp.monitor.data.system.pub.domain;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.dtsp.monitor.base.common.core.domain.TreeEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 学员阶段培训对象 dt_teach_subject
 * 
 * @author sh
 * @date 2024-07-13
 */
public class DtTeachSubject extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 培训机构编号 */
    @Excel(name = "机构编号")
    private String inscode;

    /** 驾校名称 */
    @Excel(name = "驾校名称")
    private String schoolName;

    /** 学员编号 */
    @Excel(name = "学员编号")
    private String stunum;

    /** 学员姓名 */
    @Excel(name = "学员姓名")
    private String studentName;

    /** 学员身份证号 */
    @Excel(name = "身份证号")
    private String idcard;

    /** 培训部分：1:第一部分；2:第二部分；3:第三部分；4:第四部分 */
    @Excel(name = "培训部分",readConverterExp = "1=第一部分,2=第二部分,3=第三部分,4=第四部分")
    private Integer subject;

    /** 培训部分总学时 */
    @Excel(name = "培训部分总学时(分钟)")
    private Integer totaltime;

    /** 实车教学学时 */
    @Excel(name = "实车教学学时(分钟)")
    private Integer vehicletime;

    /** 课堂教学学时 */
    @Excel(name = "课堂教学学时(分钟)")
    private Integer classtime;

    /** 模拟器教学学时 */
    @Excel(name = "模拟器教学学时(分钟)")
    private Integer simulatortime;

    /** 远程教学学时 */
    @Excel(name = "远程教学学时(分钟)")
    private Integer networktime;

    /** 培训车型：00-无，01- A1，02-A2，03-A3，11-B1，12-B2，21-C1，22-C2，23-C3，24-C4，25-C5，31-D，32-E，33-F，41-M，42-N，43-P */
    @Excel(name = "培训车型")
    private String teachtype;

    /** 单位：分钟，本次上报本培训部分的初审总学时 */
    @Excel(name = "初审总学时(分钟)")
    private String duration;

    /** 考核结果 */
    @Excel(name = "考核结果")
    private Integer examresult;

    /** 培训里程,非第三部分时可置“0” */
    @Excel(name = "培训里程")
    private String mileage;

    /** 电子培训部分记录表PDF文件ID */
    @Excel(name = "文件ID")
    private String pdfid;

    /** 培训机构电子签章数据 */
    private String esignature;

    /** 学时组成 1：实车教学；2：课堂教学；3：模拟器教学；4：远程教学；5：混合 */
    @Excel(name = "学时组成",readConverterExp = "1=实车教学,2=课堂教学,3=模拟器教学,4=远程教学,5=混合")
    private String rectype;

    /** 学时记录编号 */
    @Excel(name = "学时记录编号")
    private String recArray;

    /** 监管复核状态 0-待复核 1-人工已复核  2-自动已复核dict_review_status */
    @Excel(name = "初审状态",readConverterExp = "0=待审核,1=初审通过,2=初审不通过")
    private Integer checkStatus;

    /** 初审预警原因或初审不通过原因 */
    @Excel(name = "初审预警原因或初审不通过原因")
    private String checkReasonid;

    /** 审核不合格原因 */
    @Excel(name = "审核不合格原因")
    private String reasonid;

    /** 复审状态 0=待审核,1=复审通过,2=复审不通过 */
    @Excel(name = "复审状态 0=待审核,1=复审通过,2=复审不通过")
    private Integer isReview;

    /** 复审时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "复审时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime reviewTime;

    /** 复审人 */
    @Excel(name = "复审人")
    private String reviewBy;

    /** 监管审核有效里程 */
    @Excel(name = "监管审核有效里程")
    private String validMileage;

    /** 学时是否上报交管 1：是，0：否 */
    @Excel(name = "上报交管",readConverterExp = "0=否,1=是")
    private String isReport;

    /** 阶段学时通过审核标志:2：不通过；1：通过 */
    @Excel(name = "审核标志",readConverterExp = "1=人工审核,2=系统审核")
    private String valid;

    /** 本次的审核认可总学时，单位min */
    @Excel(name = "认可总学时(分钟)")
    private String validTime;

    /**
     * 本培训部分需要补学的学时，单位min
     */
    @Excel(name = "本培训部分需要补学的学时，单位min")
    private String needFulTime;

    /**
     * 本次的审核合格总学时，单位min
     */
    @Excel(name = "本次的审核合格总学时，单位min")
    private String qualifiedDuration;

    /**
     * 本次的审核不合格总学时，n分钟
     */
    @Excel(name = "本次的审核不合格总学时，n分钟")
    private String totalInvalidTime;

    /**
     * 审查时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审查时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime checkedAt;

    /**
     * 删除时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deletedAt;

    @TableField(exist = false)
    private String[] ids;

    private Long jurid;
    private List<Long> jurids;
    private List<Long> schoolids;

    public Long getJurid() {
        return jurid;
    }

    public void setJurid(Long jurid) {
        this.jurid = jurid;
    }

    public List<Long> getJurids() {
        return jurids;
    }

    public void setJurids(List<Long> jurids) {
        this.jurids = jurids;
    }

    public List<Long> getSchoolids() {
        return schoolids;
    }

    public void setSchoolids(List<Long> schoolids) {
        this.schoolids = schoolids;
    }

    public String[] getIds() {
        return ids;
    }

    public void setIds(String[] ids) {
        this.ids = ids;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }

    public Integer getSubject() {
        return subject;
    }

    public void setSubject(Integer subject) {
        this.subject = subject;
    }

    public Integer getTotaltime() {
        return totaltime;
    }

    public void setTotaltime(Integer totaltime) {
        this.totaltime = totaltime;
    }

    public Integer getVehicletime() {
        return vehicletime;
    }

    public void setVehicletime(Integer vehicletime) {
        this.vehicletime = vehicletime;
    }

    public Integer getClasstime() {
        return classtime;
    }

    public void setClasstime(Integer classtime) {
        this.classtime = classtime;
    }

    public Integer getSimulatortime() {
        return simulatortime;
    }

    public void setSimulatortime(Integer simulatortime) {
        this.simulatortime = simulatortime;
    }

    public Integer getNetworktime() {
        return networktime;
    }

    public void setNetworktime(Integer networktime) {
        this.networktime = networktime;
    }

    public String getTeachtype() {
        return teachtype;
    }

    public void setTeachtype(String teachtype) {
        this.teachtype = teachtype;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public Integer getExamresult() {
        return examresult;
    }

    public void setExamresult(Integer examresult) {
        this.examresult = examresult;
    }

    public String getMileage() {
        return mileage;
    }

    public void setMileage(String mileage) {
        this.mileage = mileage;
    }

    public String getPdfid() {
        return pdfid;
    }

    public void setPdfid(String pdfid) {
        this.pdfid = pdfid;
    }

    public String getEsignature() {
        return esignature;
    }

    public void setEsignature(String esignature) {
        this.esignature = esignature;
    }

    public String getRectype() {
        return rectype;
    }

    public void setRectype(String rectype) {
        this.rectype = rectype;
    }

    public String getRecArray() {
        return recArray;
    }

    public void setRecArray(String recArray) {
        this.recArray = recArray;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Integer checkStatus) {
        this.checkStatus = checkStatus;
    }

    public String getCheckReasonid() {
        return checkReasonid;
    }

    public void setCheckReasonid(String checkReasonid) {
        this.checkReasonid = checkReasonid;
    }

    public String getReasonid() {
        return reasonid;
    }

    public void setReasonid(String reasonid) {
        this.reasonid = reasonid;
    }

    public Integer getIsReview() {
        return isReview;
    }

    public void setIsReview(Integer isReview) {
        this.isReview = isReview;
    }

    public LocalDateTime getReviewTime() {
        return reviewTime;
    }

    public void setReviewTime(LocalDateTime reviewTime) {
        this.reviewTime = reviewTime;
    }

    public String getReviewBy() {
        return reviewBy;
    }

    public void setReviewBy(String reviewBy) {
        this.reviewBy = reviewBy;
    }

    public String getValidMileage() {
        return validMileage;
    }

    public void setValidMileage(String validMileage) {
        this.validMileage = validMileage;
    }

    public String getIsReport() {
        return isReport;
    }

    public void setIsReport(String isReport) {
        this.isReport = isReport;
    }

    public String getValid() {
        return valid;
    }

    public void setValid(String valid) {
        this.valid = valid;
    }

    public String getValidTime() {
        return validTime;
    }

    public void setValidTime(String validTime) {
        this.validTime = validTime;
    }

    public String getNeedFulTime() {
        return needFulTime;
    }

    public void setNeedFulTime(String needFulTime) {
        this.needFulTime = needFulTime;
    }

    public String getQualifiedDuration() {
        return qualifiedDuration;
    }

    public void setQualifiedDuration(String qualifiedDuration) {
        this.qualifiedDuration = qualifiedDuration;
    }

    public String getTotalInvalidTime() {
        return totalInvalidTime;
    }

    public void setTotalInvalidTime(String totalInvalidTime) {
        this.totalInvalidTime = totalInvalidTime;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    public void setCheckedAt(LocalDateTime checkedAt) {
        this.checkedAt = checkedAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("inscode", getInscode())
            .append("schoolName", getSchoolName())
            .append("stunum", getStunum())
            .append("studentName", getStudentName())
            .append("idcard", getIdcard())
            .append("subject", getSubject())
            .append("totaltime", getTotaltime())
            .append("vehicletime", getVehicletime())
            .append("classtime", getClasstime())
            .append("simulatortime", getSimulatortime())
            .append("networktime", getNetworktime())
            .append("teachtype", getTeachtype())
            .append("duration", getDuration())
            .append("examresult", getExamresult())
            .append("mileage", getMileage())
            .append("pdfid", getPdfid())
            .append("esignature", getEsignature())
            .append("rectype", getRectype())
            .append("recArray", getRecArray())
            .append("checkStatus", getCheckStatus())
            .append("isReview", getIsReview())
            .append("isReport", getIsReport())
            .append("valid", getValid())
            .append("validTime", getValidTime())
            .append("needFulTime", getNeedFulTime())
            .append("qualifiedDuration", getQualifiedDuration())
            .append("totalInvalidTime", getTotalInvalidTime())
            .append("checkedAt", getCheckedAt())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("deletedAt", getDeletedAt())
            .toString();
    }
}
