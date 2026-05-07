package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @version 1.8
 * @注释  评价信息 dt_evaluation
 * @Author liuchuanping
 * @Date 2024-07-18 10:01
 */
public class DtEvaluation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 培训机构编号 */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 培训机构名称 */
    @Excel(name = "培训机构名称")
    private String schoolName;

    /** 学员编号 */
    @Excel(name = "学员编号")
    private String stunum;

    /** 评价对象编号：教练员或培训机构编号 */
    @Excel(name = "学员编号",readConverterExp = "inscode=培训机构编号")//教练员编号无
    private String evalobject;

    /** 评价对象类型  1:教练员  2:培训机构 */
    @Excel(name = "评价对象类型",readConverterExp = "1=教练员,2=培训机构")
    private Integer type;

    /** 总体满意度
     1:一星
     2:二星
     3:三星
     4:四星
     5:五星（最满意） */
    @Excel(name = "总体满意度",readConverterExp = "1=一星,2=二星,3=三星,4=四星,5=五星（最满意）")
    private Integer overall;

    /** 培训部分
     1:第一部分
     2:第二部分
     3:第三部分
     4:第四部分 */
    @Excel(name = "培训部分",readConverterExp = "1=第一部分,2=第二部分,3=第三部分,4=第四部分")
    private Integer part;

    /** 评价时间 */
    @Excel(name = "评价时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String evaluatetime;

    /** 评价用语列表,英文逗号分隔 */
    @Excel(name = "评价用语列表")
    private String srvmanner;

    /** 个性化评价 */
    @Excel(name = "个性化评价")
    private String teachlevel;

    @TableField(exist = false)
    private String studentName;

    @TableField(exist = false)
    private String coachName;

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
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

    public String getEvalobject() {
        return evalobject;
    }

    public void setEvalobject(String evalobject) {
        this.evalobject = evalobject;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getOverall() {
        return overall;
    }

    public void setOverall(Integer overall) {
        this.overall = overall;
    }

    public Integer getPart() {
        return part;
    }

    public void setPart(Integer part) {
        this.part = part;
    }

    public String getEvaluatetime() {
        return evaluatetime;
    }

    public void setEvaluatetime(String evaluatetime) {
        this.evaluatetime = evaluatetime;
    }

    public String getSrvmanner() {
        return srvmanner;
    }

    public void setSrvmanner(String srvmanner) {
        this.srvmanner = srvmanner;
    }

    public String getTeachlevel() {
        return teachlevel;
    }

    public void setTeachlevel(String teachlevel) {
        this.teachlevel = teachlevel;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("inscode", getInscode())
                .append("schoolName", getSchoolName())
                .append("stunum", getStunum())
                .append("evalobject", getEvalobject())
                .append("type", getType())
                .append("overall", getOverall())
                .append("part", getPart())
                .append("evaluatetime", getEvaluatetime())
                .append("srvmanner", getSrvmanner())
                .append("teachlevel", getTeachlevel())
                .toString();
    }
}
