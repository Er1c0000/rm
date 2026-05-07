package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.dtsp.monitor.base.common.core.domain.TreeEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 营业状态变更对象 dt_status_change
 * 
 * @author sh
 * @date 2025-06-22
 */
public class DtStatusChange extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 对象类型:car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员 */
    @Excel(name = "对象类型:car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员")
    private String subtype;

    /** 培训机构编号 */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 相应的编码，如：区域编号、教练编号等，当 */
    @Excel(name = "相应的编码，如：区域编号、教练编号等，当")
    private String basecode;

    /** 原状态 */
    @Excel(name = "原状态")
    private Integer oldbusistatus;

    /** 新状态 */
    @Excel(name = "新状态")
    private Integer newbusistatus;

    /** 变更状态原因 */
    @Excel(name = "变更状态原因")
    private String reason;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSubtype(String subtype) 
    {
        this.subtype = subtype;
    }

    public String getSubtype() 
    {
        return subtype;
    }
    public void setInscode(String inscode) 
    {
        this.inscode = inscode;
    }

    public String getInscode() 
    {
        return inscode;
    }
    public void setBasecode(String basecode) 
    {
        this.basecode = basecode;
    }

    public String getBasecode() 
    {
        return basecode;
    }
    public void setOldbusistatus(Integer oldbusistatus)
    {
        this.oldbusistatus = oldbusistatus;
    }

    public Integer getOldbusistatus()
    {
        return oldbusistatus;
    }
    public void setNewbusistatus(Integer newbusistatus)
    {
        this.newbusistatus = newbusistatus;
    }

    public Integer getNewbusistatus()
    {
        return newbusistatus;
    }
    public void setReason(String reason) 
    {
        this.reason = reason;
    }

    public String getReason() 
    {
        return reason;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("subtype", getSubtype())
            .append("inscode", getInscode())
            .append("basecode", getBasecode())
            .append("oldbusistatus", getOldbusistatus())
            .append("newbusistatus", getNewbusistatus())
            .append("reason", getReason())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .toString();
    }
}
