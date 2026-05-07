package com.dtsp.monitor.data.system.pub.domain;

import java.time.LocalDateTime;
import java.util.Date;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 培训机构信息变更对象 dt_school_chg
 *
 * @author sh
 * @date 2024-07-02
 */
public class DtSchoolChg extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Integer id;

    /** 培训机构编号 */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 培训机构名称/填写名称全称 */
    @Excel(name = "培训机构名称")
    private String schoolname;

    /** 培训机构简称/填写简称 */
    @Excel(name = "培训机构简称")
    private String shortname;

    /** 变更时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "变更时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime chgTime;

    /** 原数据 */
    @Excel(name = "原数据")
    private String oldData;

    /** 新数据 */
    @Excel(name = "新数据")
    private String newData;

    /** 数据来源：1-监管平台，2-计时平台 */
    @Excel(name = "数据来源",readConverterExp = "1=监管平台,2=计时平台")
    private Integer sourcesType;

    public String getSchoolname() {
        return schoolname;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public String getShortname() {
        return shortname;
    }

    public void setShortname(String shortname) {
        this.shortname = shortname;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public LocalDateTime getChgTime() {
        return chgTime;
    }

    public void setChgTime(LocalDateTime chgTime) {
        this.chgTime = chgTime;
    }

    public String getOldData() {
        return oldData;
    }

    public void setOldData(String oldData) {
        this.oldData = oldData;
    }

    public String getNewData() {
        return newData;
    }

    public void setNewData(String newData) {
        this.newData = newData;
    }


    public Integer getSourcesType() {
        return sourcesType;
    }

    public void setSourcesType(Integer sourcesType) {
        this.sourcesType = sourcesType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("inscode", getInscode())
                .append("chgTime", getChgTime())
                .append("oldData", getOldData())
                .append("newData", getNewData())
                .append("sourcesType", getSourcesType())
                .append("updateBy", getUpdateBy())
                .toString();
    }
}