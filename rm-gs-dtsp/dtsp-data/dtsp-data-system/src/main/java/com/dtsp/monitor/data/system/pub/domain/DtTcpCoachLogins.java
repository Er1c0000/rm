package com.dtsp.monitor.data.system.pub.domain;

import java.util.Date;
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
 * tcp教练登录数据对象 dt_tcp_coach_logins
 * 
 * @author sh
 * @date 2024-07-13
 */
public class DtTcpCoachLogins extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 手机号 */
    @Excel(name = "手机号")
    private String mobileNo;

    /** 终端编号 */
    @Excel(name = "终端编号")
    private String terminalNo;

    /** 教练编号 */
    @Excel(name = "教练编号")
    private String coachNo;

    /** 教练身份证号 */
    @Excel(name = "教练身份证号")
    private String coachIdentity;

    /** 准教车型 */
    @Excel(name = "准教车型")
    private String carType;

    /** 1-登录，2-登出 */
    @Excel(name = "1-登录，2-登出")
    private Long loginType;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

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
    public void setCoachNo(String coachNo) 
    {
        this.coachNo = coachNo;
    }

    public String getCoachNo() 
    {
        return coachNo;
    }
    public void setCoachIdentity(String coachIdentity) 
    {
        this.coachIdentity = coachIdentity;
    }

    public String getCoachIdentity() 
    {
        return coachIdentity;
    }
    public void setCarType(String carType) 
    {
        this.carType = carType;
    }

    public String getCarType() 
    {
        return carType;
    }
    public void setLoginType(Long loginType) 
    {
        this.loginType = loginType;
    }

    public Long getLoginType() 
    {
        return loginType;
    }
    public void setCreatedAt(Date createdAt) 
    {
        this.createdAt = createdAt;
    }

    public Date getCreatedAt() 
    {
        return createdAt;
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
            .append("coachNo", getCoachNo())
            .append("coachIdentity", getCoachIdentity())
            .append("carType", getCarType())
            .append("loginType", getLoginType())
            .append("createdAt", getCreatedAt())
            .append("deletedAt", getDeletedAt())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
