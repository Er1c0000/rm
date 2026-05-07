package com.dtsp.monitor.data.system.pub.domain;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 黑名单列对象 dt_blacklist
 * 
 * @author sh
 * @date 2024-07-09
 */
public class DtBlacklist extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 黑名单类型 car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员*/
    @Excel(name = "黑名单类型",readConverterExp = "car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员")
    private String blacktype;

    /** 培训机构编号 */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 唯一编号 */
    @Excel(name = "唯一编号")
    private String basecode;

    /** 进出黑名称类型 1=拉入,2=移出*/
    @Excel(name = "进出类型",readConverterExp = "1=拉入,2=移出")
    private Long inorout;

    /** 原因 */
    @Excel(name = "原因")
    private String reason;

    /**  */
    @Excel(name = "")
    private String filename;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBlacktype(String blacktype) 
    {
        this.blacktype = blacktype;
    }

    public String getBlacktype() 
    {
        return blacktype;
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
    public void setInorout(Long inorout) 
    {
        this.inorout = inorout;
    }

    public Long getInorout() 
    {
        return inorout;
    }
    public void setReason(String reason) 
    {
        this.reason = reason;
    }

    public String getReason() 
    {
        return reason;
    }
    public void setFilename(String filename) 
    {
        this.filename = filename;
    }

    public String getFilename() 
    {
        return filename;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("blacktype", getBlacktype())
            .append("inscode", getInscode())
            .append("basecode", getBasecode())
            .append("inorout", getInorout())
            .append("reason", getReason())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("filename", getFilename())
            .toString();
    }
}
