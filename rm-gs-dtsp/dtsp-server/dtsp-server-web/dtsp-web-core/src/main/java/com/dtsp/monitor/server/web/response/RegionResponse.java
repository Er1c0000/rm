package com.dtsp.monitor.server.web.response;

import io.swagger.annotations.ApiModelProperty;


public class RegionResponse {
    @ApiModelProperty(value = "教学区域编号")
    private String seq;

    public String getSeq() {
        return seq;
    }

    public void setSeq(String seq) {
        this.seq = seq;
    }
}
