package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 管辖区路面培训路段对象 dt_jurisdiction_region
 * 
 * @author sh
 * @date 2024-08-06
 */
@TableName("dt_jurisdiction_region")
public class DtJurisdictionRegion extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 管辖机构ID */
    @Excel(name = "管辖机构ID")
    private Long juridId;

    @TableField(exist = false)
    private String jurname;

    public String getJurname() {
        return jurname;
    }

    public void setJurname(String jurname) {
        this.jurname = jurname;
    }

    /** 路段区域名称 */
    @Excel(name = "路段区域名称")
    private String regionName;

    /** 坐标集 */
    @Excel(name = "坐标集")
    private String coordinates;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deletedAt;

    /** 删除状态:delstatus  0-正常   1.删除 */
    @Excel(name = "删除状态:delstatus  0-正常   1.删除")
    private Long delstatus;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setJuridId(Long juridId) 
    {
        this.juridId = juridId;
    }

    public Long getJuridId() 
    {
        return juridId;
    }
    public void setRegionName(String regionName) 
    {
        this.regionName = regionName;
    }

    public String getRegionName() 
    {
        return regionName;
    }
    public void setCoordinates(String coordinates) 
    {
        this.coordinates = coordinates;
    }

    public String getCoordinates() 
    {
        return coordinates;
    }
    public void setDeletedAt(Date deletedAt) 
    {
        this.deletedAt = deletedAt;
    }

    public Date getDeletedAt() 
    {
        return deletedAt;
    }
    public void setDelstatus(Long delstatus) 
    {
        this.delstatus = delstatus;
    }

    public Long getDelstatus() 
    {
        return delstatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("juridId", getJuridId())
            .append("regionName", getRegionName())
            .append("coordinates", getCoordinates())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("deletedAt", getDeletedAt())
            .append("delstatus", getDelstatus())
            .toString();
    }
}
