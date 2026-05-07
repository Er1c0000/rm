package com.dtsp.monitor.server.web.request;

public class TransfertRequest {
    /**
     * 培训机构编号
     */
    private String inscode;

    /**
     * 学员编号
     */
    private String stunum;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }
}
