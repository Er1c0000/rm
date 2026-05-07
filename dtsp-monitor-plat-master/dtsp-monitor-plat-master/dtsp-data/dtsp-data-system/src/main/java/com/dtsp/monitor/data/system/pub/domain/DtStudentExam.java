package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.List;

/**
 * 学员考试成绩对象 dt_student_exam
 * 
 * @author sh
 * @date 2024-09-25
 */
@TableName("dt_student_exam")
public class DtStudentExam extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 学员id */
    private Long stuid;

    @TableField(exist = false)
    @Excel(name = "管辖机构")
    private String jurname;

    @TableField(exist = false)
    @Excel(name = "驾培机构")
    private String schoolname;

    @TableField(exist = false)
    @Excel(name = "学员姓名")
    private String studentName;

    @TableField(exist = false)
    private String idcard;

    /** 考试科目1=科目一,2=科目二,3=科目三,4=科目四 */
    @Excel(name = "考试科目",readConverterExp = "1=科目一,2=科目二,3=科目三,4=科目四")
    private Long examsubjectid;

    /** 考试分数 */
    @Excel(name = "考试分数")
    private BigDecimal examscore;

    /** 考试日期YYYYMMDD */
    @Excel(name = "考试日期")
    private String examdate;

    /** 驾校id */
    private Long schoolid;

    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    @TableField(exist = false)
    private String district;

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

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

    public String getJurname() {
        return jurname;
    }

    public void setJurname(String jurname) {
        this.jurname = jurname;
    }

    public String getSchoolname() {
        return schoolname;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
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

    public BigDecimal getExamscore() {
        return examscore;
    }

    public void setExamscore(BigDecimal examscore) {
        this.examscore = examscore;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setStuid(Long stuid) 
    {
        this.stuid = stuid;
    }

    public Long getStuid() 
    {
        return stuid;
    }
    public void setExamsubjectid(Long examsubjectid) 
    {
        this.examsubjectid = examsubjectid;
    }

    public Long getExamsubjectid() 
    {
        return examsubjectid;
    }
    public void setExamdate(String examdate)
    {
        this.examdate = examdate;
    }

    public String getExamdate() 
    {
        return examdate;
    }
    public void setSchoolid(Long schoolid) 
    {
        this.schoolid = schoolid;
    }

    public Long getSchoolid() 
    {
        return schoolid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("stuid", getStuid())
            .append("examsubjectid", getExamsubjectid())
            .append("examscore", getExamscore())
            .append("examdate", getExamdate())
            .append("schoolid", getSchoolid())
            .append("createTime", getCreateTime())
            .toString();
    }
}
