package com.dtsp.monitor.server.web.response;

import io.swagger.annotations.ApiModelProperty;


public class InstitutionResponse {
    @ApiModelProperty(value = "培训机构编号")
    private String inscode;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }
}
