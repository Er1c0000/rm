package com.dtsp.monitor.data.system.pub.domain;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 学员电子教学日志对象 dt_teach_record
 * 
 * @author sh
 * @date 2024-07-13
 */
public class DtTeachRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 培训机构编码 */
    @Excel(name = "培训机构编码")
    private String inscode;

    /** 培训机构名称 */
    @Excel(name = "机构名称")
    private String schoolName;

    /** 学员编码 */
    @Excel(name = "学员编码")
    private String stunum;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String studentName;

    /**
     * 证件号
     */
    @Excel(name = "证件号")
    private String idcard;

    /**
     * 性别	1:男性;2:女性 dict_sex
     */
    @Excel(name = "性别",readConverterExp = "1=男性,2=女性")
    private Integer sex;

    /**
     * 手机号码
     */
    @Excel(name = "手机号码")
    private String phone;

    /** 培训阶段，即1、2、3、4 */
    @Excel(name = "培训阶段",readConverterExp = "1=科目一,2=科目二,3=科目三,4=科目四")
    private Integer subjectid;

    /** 累计培训时长，单位：分钟 */
    @Excel(name = "累计培训时长(分钟)")
    private Long totalTime;

    /** 初审有效时长，单位：分钟 */
    @Excel(name = "初审有效时长(分钟)")
    private Long examValidtime;

    /** 复审有效时长，单位：分钟 */
    @Excel(name = "复审有效时长(分钟)")
    private Long reexamValidtime;

    /** 终审有效时长，单位：分钟 */
    @Excel(name = "终审有效时长(分钟)")
    private Long lastexamValidtime;

    /** 有效里程，单位:km */
    @Excel(name = "有效里程(km)")
    private BigDecimal validMileage;

    /** 最近一次培训时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "最近一次培训时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime lastTraintime;

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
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

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setInscode(String inscode) 
    {
        this.inscode = inscode;
    }

    public String getInscode() 
    {
        return inscode;
    }
    public void setStunum(String stunum) 
    {
        this.stunum = stunum;
    }

    public String getStunum() 
    {
        return stunum;
    }
    public void setSubjectid(Integer subjectid)
    {
        this.subjectid = subjectid;
    }

    public Integer getSubjectid()
    {
        return subjectid;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Long getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(Long totalTime) {
        this.totalTime = totalTime;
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

    public BigDecimal getValidMileage() {
        return validMileage;
    }

    public void setValidMileage(BigDecimal validMileage) {
        this.validMileage = validMileage;
    }

    public void setLastTraintime(LocalDateTime lastTraintime)
    {
        this.lastTraintime = lastTraintime;
    }

    public LocalDateTime getLastTraintime()
    {
        return lastTraintime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("inscode", getInscode())
            .append("stunum", getStunum())
            .append("subjectid", getSubjectid())
            .append("totalTime", getTotalTime())
            .append("examValidtime", getExamValidtime())
            .append("reexamValidtime", getReexamValidtime())
            .append("lastexamValidtime", getLastexamValidtime())
            .append("validMileage", getValidMileage())
            .append("lastTraintime", getLastTraintime())
            .toString();
    }
}
