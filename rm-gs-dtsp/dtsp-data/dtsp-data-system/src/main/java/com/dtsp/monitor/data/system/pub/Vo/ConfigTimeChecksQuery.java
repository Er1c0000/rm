package com.dtsp.monitor.data.system.pub.Vo;

import com.dtsp.monitor.base.common.annotation.Excel;

public class ConfigTimeChecksQuery {
    /**
     * 配置名称
     */
    @Excel(name = "配置名称")
    private String configName;
    /**
     * 备注说明
     */
    @Excel(name = "备注说明")
    private String description;

    public String getConfigName() {
        return configName;
    }

    public void setConfigName(String configName) {
        this.configName = configName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
