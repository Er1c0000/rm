package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.TreeEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 管辖机构，本手工维护对象 dt_jurisdiction
 * 
 * @author sh
 * @date 2024-07-29
 */
public class DtJurisdiction extends TreeEntity
{
    private static final long serialVersionUID = 1L;

    /** 管辖机构ID */
    private Long jurid;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    private String jurname;

    /** 上级管辖机构ID */
    @Excel(name = "上级管辖机构ID")
    private Long fjurid;

    private String longitude;//经度

    private String latitude;//纬度

    @TableField(exist = false)
    private String regions;//坐标组

    @TableField(exist = false)
    private List<Long> jurids;

    public String getRegions() {
        return regions;
    }

    public void setRegions(String regions) {
        this.regions = regions;
    }

    public List<Long> getJurids() {
        return jurids;
    }

    public void setJurids(List<Long> jurids) {
        this.jurids = jurids;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public void setJurid(Long jurid)
    {
        this.jurid = jurid;
    }

    public Long getJurid() 
    {
        return jurid;
    }
    public void setJurname(String jurname) 
    {
        this.jurname = jurname;
    }

    public String getJurname() 
    {
        return jurname;
    }
    public void setFjurid(Long fjurid) 
    {
        this.fjurid = fjurid;
    }

    public Long getFjurid() 
    {
        return fjurid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("jurid", getJurid())
            .append("jurname", getJurname())
            .append("fjurid", getFjurid())
            .toString();
    }
}
