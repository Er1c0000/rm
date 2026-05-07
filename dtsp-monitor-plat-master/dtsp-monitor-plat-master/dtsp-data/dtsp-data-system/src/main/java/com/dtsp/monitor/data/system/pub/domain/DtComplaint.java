package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 投诉信息对象 dt_complaint
 *
 * @author sh
 * @date 2024-07-09
 */
public class DtComplaint extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * ID
     */
    private Long id;
    /**
     * 培训机构编号
     */
    @Excel(name = "机构编号")
    private String inscode;

    /**
     * 培训机构名称
     */
    @Excel(name = "机构名称")
    private String schoolName;
    /**
     * 学员编号
     */
    @Excel(name = "学员编号")
    private String stunum;

    /**
     * 投诉对象类型
     * 1:教练员
     * 2:培训机构
     */
    @Excel(name = "投诉对象类型1:教练员2:培训机构")
    private Integer type;

    /**
     * 投诉对象编号 教练员或培训机构编号
     */
    @Excel(name = "投诉对象编号", readConverterExp = "inscode=培训机构编号")//教练员编号无
    private String objenum;

    /**
     * 投诉时间
     */
    @Excel(name = "投诉时间")
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String cdate;

    /**
     * 投诉内容
     */
    @Excel(name = "投诉内容")
    private String content;

    /**
     * 管理部门处理意见
     */
    @Excel(name = "管理部门处理意见")
    private String depaopinion;

    /**
     * 培训机构处理意见
     */
    @Excel(name = "培训机构处理意见")
    private String schopinion;

    @TableField(exist = false)
    private String studentName;

    @TableField(exist = false)
    private String coachName;


    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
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

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getObjenum() {
        return objenum;
    }

    public void setObjenum(String objenum) {
        this.objenum = objenum;
    }

    public String getCdate() {
        return cdate;
    }

    public void setCdate(String cdate) {
        this.cdate = cdate;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDepaopinion() {
        return depaopinion;
    }

    public void setDepaopinion(String depaopinion) {
        this.depaopinion = depaopinion;
    }

    public String getSchopinion() {
        return schopinion;
    }

    public void setSchopinion(String schopinion) {
        this.schopinion = schopinion;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("stunum", getStunum())
                .append("type", getType())
                .append("objenum", getObjenum())
                .append("cdate", getCdate())
                .append("content", getContent())
                .append("depaopinion", getDepaopinion())
                .append("schopinion", getSchopinion())
                .append("createTime", getCreateTime())
                .append("createBy", getCreateBy())
                .append("updateTime", getUpdateTime())
                .append("updateBy", getUpdateBy())
                .toString();
    }
}
