package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

@TableName("dt_plat_config_time_checks")
public class DtPlatConfigTimeChecks extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * 自增id
     */
    private Integer id;
    /**
     * 配置名称
     */
    @Excel(name = "配置名称")
    private String configName;
    /**
     * 配置编码
     */
    @Excel(name = "配置编码")
    private String configCode;
    /**
     * 配置值
     */
    @Excel(name = "配置值")
    private String configValue;
    /**
     * 单位
     */
    @Excel(name = "单位")
    private String configUnit;
    /**
     * 备注说明
     */
    @Excel(name = "备注说明")
    private String description;
    /**
     * 审核类型：0普通  1图片异常 2轨迹异常
     */
    @Excel(name = "审核类型",readConverterExp = "0=普通,1=图片异常,2=轨迹异常")
    private Integer checkType;
    /**
     * 排序
     */
    @Excel(name = "排序")
    private Integer sort;

    /**
     * 状态 1:正常 2:停用
     */
    @Excel(name = "状态",readConverterExp = "1=正常,2=停用")
    private Integer status;
    /**
     * 删除时间
     */
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deleteTime;


    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getConfigName() {
        return configName;
    }

    public void setConfigName(String configName) {
        this.configName = configName;
    }

    public String getConfigCode() {
        return configCode;
    }

    public void setConfigCode(String configCode) {
        this.configCode = configCode;
    }

    public String getConfigValue() {
        return configValue;
    }

    public void setConfigValue(String configValue) {
        this.configValue = configValue;
    }

    public String getConfigUnit() {
        return configUnit;
    }

    public void setConfigUnit(String configUnit) {
        this.configUnit = configUnit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCheckType() {
        return checkType;
    }

    public void setCheckType(Integer checkType) {
        this.checkType = checkType;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public LocalDateTime getDeleteTime() {
        return deleteTime;
    }

    public void setDeleteTime(LocalDateTime deleteTime) {
        this.deleteTime = deleteTime;
    }
}

