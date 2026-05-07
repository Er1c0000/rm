package com.dtsp.monitor.server.web.response;

import io.swagger.annotations.ApiModelProperty;


public class SecurityguardResponse {
    @ApiModelProperty(value = "安全员编号")
    private String secunum;

    public String getSecunum() {
        return secunum;
    }

    public void setSecunum(String secunum) {
        this.secunum = secunum;
    }
}
