package com.dtsp.monitor.server.web.response;

import io.swagger.annotations.ApiModelProperty;


public class DeviceResponse {

    @ApiModelProperty(value = "终端IMEI号或设备MAC地址")
    private String imei;
    @ApiModelProperty(value = "终端编号")
    private String devnum;
    @ApiModelProperty(value = "终端证书")
    private String key;
    @ApiModelProperty(value = "终端证书口令")
    private String passwd;

    public String getImei() {
        return imei;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    public String getDevnum() {
        return devnum;
    }

    public void setDevnum(String devnum) {
        this.devnum = devnum;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }
}
