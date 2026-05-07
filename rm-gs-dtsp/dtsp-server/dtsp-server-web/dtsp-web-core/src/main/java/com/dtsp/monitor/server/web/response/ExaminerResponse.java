package com.dtsp.monitor.server.web.response;

import io.swagger.annotations.ApiModelProperty;


public class ExaminerResponse {
    @ApiModelProperty(value = "考核员编号")
    private String examnum;

    public String getExamnum() {
        return examnum;
    }

    public void setExamnum(String examnum) {
        this.examnum = examnum;
    }
}
