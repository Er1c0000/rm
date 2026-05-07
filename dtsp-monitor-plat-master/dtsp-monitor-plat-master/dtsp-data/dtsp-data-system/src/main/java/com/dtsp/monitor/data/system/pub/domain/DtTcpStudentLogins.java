package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * tcp学员登录数据对象 dt_tcp_student_logins
 * 
 * @author sh
 * @date 2024-07-13
 */
@TableName("dt_tcp_student_logins")
public class DtTcpStudentLogins extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    //@TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 手机号 */
    @Excel(name = "手机号")
    private String mobileNo;

    /** 终端编号 */
    @Excel(name = "终端编号")
    private String terminalNo;

    /** 学员编号 */
    @Excel(name = "学员编号")
    private String studentNo;

    /** 教练编号 */
    @Excel(name = "教练编号")
    private String coachNo;

    /** 培训课程 */
    @Excel(name = "培训课程")
    private String className;

    /** 课堂ID */
    @Excel(name = "课堂ID")
    private String classId;

    /** 1-登录，2-登出 */
    @Excel(name = "1-登录，2-登出")
    private Long loginType;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deletedAt;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setMobileNo(String mobileNo) 
    {
        this.mobileNo = mobileNo;
    }

    public String getMobileNo() 
    {
        return mobileNo;
    }
    public void setTerminalNo(String terminalNo) 
    {
        this.terminalNo = terminalNo;
    }

    public String getTerminalNo() 
    {
        return terminalNo;
    }
    public void setStudentNo(String studentNo) 
    {
        this.studentNo = studentNo;
    }

    public String getStudentNo() 
    {
        return studentNo;
    }
    public void setCoachNo(String coachNo) 
    {
        this.coachNo = coachNo;
    }

    public String getCoachNo() 
    {
        return coachNo;
    }
    public void setClassName(String className) 
    {
        this.className = className;
    }

    public String getClassName() 
    {
        return className;
    }
    public void setClassId(String classId) 
    {
        this.classId = classId;
    }

    public String getClassId() 
    {
        return classId;
    }
    public void setLoginType(Long loginType) 
    {
        this.loginType = loginType;
    }

    public Long getLoginType() 
    {
        return loginType;
    }
    public void setDeletedAt(Date deletedAt) 
    {
        this.deletedAt = deletedAt;
    }

    public Date getDeletedAt() 
    {
        return deletedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("mobileNo", getMobileNo())
            .append("terminalNo", getTerminalNo())
            .append("studentNo", getStudentNo())
            .append("coachNo", getCoachNo())
            .append("className", getClassName())
            .append("classId", getClassId())
            .append("loginType", getLoginType())
            .append("deletedAt", getDeletedAt())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
