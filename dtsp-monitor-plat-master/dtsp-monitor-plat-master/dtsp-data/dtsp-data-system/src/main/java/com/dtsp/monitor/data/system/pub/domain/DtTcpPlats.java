package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 平台信息对象 dt_tcp_plats
 * 
 * @author sh
 * @date 2024-07-23
 */
@TableName("dt_tcp_plats")
public class DtTcpPlats extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 平台编号 */
    @Excel(name = "平台编号")
    private String platNum;

    /** 密码 */
    @Excel(name = "密码")
    private String password;

    /** 平台接入码 */
    @Excel(name = "平台接入码")
    private Long joinCode;

    /** ip地址list */
    @Excel(name = "ip地址list")
    private String ip;

    /** tcp地址list */
    @Excel(name = "tcp地址list")
    private String tcp;

    /** 状态 0:未登录 1:已登录 */
    @Excel(name = "状态 0:未登录 1:已登录")
    private Long tcpStatus;

    /** 1-正常，2-已删除 */
    @Excel(name = "1-正常，2-已删除")
    private Long delStatus;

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
    public void setPlatNum(String platNum) 
    {
        this.platNum = platNum;
    }

    public String getPlatNum() 
    {
        return platNum;
    }
    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getPassword() 
    {
        return password;
    }
    public void setJoinCode(Long joinCode) 
    {
        this.joinCode = joinCode;
    }

    public Long getJoinCode() 
    {
        return joinCode;
    }
    public void setIp(String ip) 
    {
        this.ip = ip;
    }

    public String getIp() 
    {
        return ip;
    }
    public void setTcp(String tcp) 
    {
        this.tcp = tcp;
    }

    public String getTcp() 
    {
        return tcp;
    }
    public void setTcpStatus(Long tcpStatus) 
    {
        this.tcpStatus = tcpStatus;
    }

    public Long getTcpStatus() 
    {
        return tcpStatus;
    }
    public void setDelStatus(Long delStatus) 
    {
        this.delStatus = delStatus;
    }

    public Long getDelStatus() 
    {
        return delStatus;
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
            .append("platNum", getPlatNum())
            .append("password", getPassword())
            .append("joinCode", getJoinCode())
            .append("ip", getIp())
            .append("tcp", getTcp())
            .append("tcpStatus", getTcpStatus())
            .append("delStatus", getDelStatus())
            .append("deletedAt", getDeletedAt())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
