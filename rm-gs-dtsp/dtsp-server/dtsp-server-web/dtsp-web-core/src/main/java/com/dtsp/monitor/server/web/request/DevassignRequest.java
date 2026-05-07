package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.server.web.common.valid.LengthValid;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class DevassignRequest {
    @NotBlank
    @LengthValid(length = 16)
    @ApiModelProperty(value = "终端编号", required = true, example = "最大长度16")
    private String devnum;
    @NotBlank
    @LengthValid(length = 16)
    @ApiModelProperty(value = "车辆编号", required = true, example = "最大长度16")
    private String carnum;
    @NotBlank
    @LengthValid(length = 16)
    @ApiModelProperty(value = "终端SIM卡号", required = true, example = "最大长度16")
    private String sim;

    public String getDevnum() {
        return devnum;
    }

    public void setDevnum(String devnum) {
        this.devnum = devnum;
    }

    public String getCarnum() {
        return carnum;
    }

    public void setCarnum(String carnum) {
        this.carnum = carnum;
    }

    public String getSim() {
        return sim;
    }

    public void setSim(String sim) {
        this.sim = sim;
    }
}
