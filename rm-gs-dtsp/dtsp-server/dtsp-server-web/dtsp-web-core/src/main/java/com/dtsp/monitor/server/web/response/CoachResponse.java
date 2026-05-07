package com.dtsp.monitor.server.web.response;

import io.swagger.annotations.ApiModelProperty;


public class CoachResponse {
    @ApiModelProperty(value = "教练员编号")
    private String coachnum;

    public String getCoachnum() {
        return coachnum;
    }

    public void setCoachnum(String coachnum) {
        this.coachnum = coachnum;
    }
}
