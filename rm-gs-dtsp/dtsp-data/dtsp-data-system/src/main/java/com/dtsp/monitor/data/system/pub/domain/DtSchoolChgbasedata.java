package com.dtsp.monitor.data.system.pub.domain;

import com.dtsp.monitor.base.common.core.domain.BaseEntity;

import java.time.LocalDateTime;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.dtsp.monitor.base.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 驾校相关基础数据变更对象 dt_school_chgbasedata
 *
 * @author sh
 * @date 2024-07-02
 */
public class DtSchoolChgbasedata extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * 自增id
     */
    private Integer id;

    /**
     * 培训机构编号
     */
    @Excel(name = "培训机构编号")
    private String inscode;

    /**
     * 变更数据类型:reg-场地数据   coa-教练数据 exa:考核员  sec:安全数据  car:教练车数据  dev:终端设备数据
     */
    @Excel(name = "变更数据类型:reg-场地数据   coa-教练数据 exa:考核员  sec:安全数据  car:教练车数据  dev:终端设备数据")
    private String chgtype;

    /**
     * 相应的编码，如：区域编号、教练编号等
     */
    @Excel(name = "相应的编码，如：区域编号、教练编号等")
    private String basecode;

    /**
     * 变更时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "变更时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime chgTime;

    /**
     * 原数据
     */
    @Excel(name = "原数据")
    private String oldData;

    /**
     * 新数据
     */
    @Excel(name = "新数据")
    private String newData;

    /**
     * 数据来源：1-监管平台，2-计时平台
     */
    @Excel(name = "数据来源：1-监管平台，2-计时平台")
    private Integer sourcesType;

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getInscode() {
        return inscode;
    }

    public void setChgtype(String chgtype) {
        this.chgtype = chgtype;
    }

    public String getChgtype() {
        return chgtype;
    }

    public void setBasecode(String basecode) {
        this.basecode = basecode;
    }

    public String getBasecode() {
        return basecode;
    }

    public void setChgTime(LocalDateTime chgTime) {
        this.chgTime = chgTime;
    }

    public LocalDateTime getChgTime() {
        return chgTime;
    }

    public void setOldData(String oldData) {
        this.oldData = oldData;
    }

    public String getOldData() {
        return oldData;
    }

    public void setNewData(String newData) {
        this.newData = newData;
    }

    public String getNewData() {
        return newData;
    }


    public void setSourcesType(Integer sourcesType) {
        this.sourcesType = sourcesType;
    }

    public Integer getSourcesType() {
        return sourcesType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("inscode", getInscode())
                .append("chgtype", getChgtype())
                .append("basecode", getBasecode())
                .append("chgTime", getChgTime())
                .append("oldData", getOldData())
                .append("newData", getNewData())
                .append("sourcesType", getSourcesType())
                .append("updateBy", getUpdateBy())
                .toString();
    }
}
