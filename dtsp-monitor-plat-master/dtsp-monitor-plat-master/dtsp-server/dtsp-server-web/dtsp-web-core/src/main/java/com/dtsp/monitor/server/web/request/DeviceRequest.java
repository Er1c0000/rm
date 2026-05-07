package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.server.web.common.valid.LengthValid;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class DeviceRequest {
    @LengthValid(length = 4)
    @ApiModelProperty(value = "计时终端类型 1:车载计程计时终端\n" +
            "2:课堂教学计时终端\n" +
            "3:模拟训练计时终端", required = true, example = "最大长度4")
    private Integer termtype;

    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "生产厂家", required = true, example = "最大长度128")
    private String vender;

    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "终端型号", required = true, example = "最大长度128")
    private String model;

    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "终端IMEI号或设备MAC地址", required = true, example = "最大长度128")
    private String imei;

    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "终端出厂序列号", required = true, example = "最大长度128")
    private String sn;


    @LengthValid(length = 16)
    @ApiModelProperty(value = "培训机构编号", required = false, example = "最大长度18")
    private String inscode;

    @NotBlank
    @ApiModelProperty(value = "终端公钥证书", required = true, example = "最大长度2000")
    private String cerbase64;

    public Integer getTermtype() {
        return termtype;
    }

    public void setTermtype(Integer termtype) {
        this.termtype = termtype;
    }

    public String getVender() {
        return vender;
    }

    public void setVender(String vender) {
        this.vender = vender;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getImei() {
        return imei;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getCerbase64() {
        return cerbase64;
    }

    public void setCerbase64(String cerbase64) {
        this.cerbase64 = cerbase64;
    }
}
