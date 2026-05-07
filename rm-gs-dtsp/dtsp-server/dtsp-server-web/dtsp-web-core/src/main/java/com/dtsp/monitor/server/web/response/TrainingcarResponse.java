package com.dtsp.monitor.server.web.response;

import io.swagger.annotations.ApiModelProperty;


public class TrainingcarResponse {
    @ApiModelProperty(value = "教练车编")
    private String carnum;

    public String getCarnum() {
        return carnum;
    }

    public void setCarnum(String carnum) {
        this.carnum = carnum;
    }
}
