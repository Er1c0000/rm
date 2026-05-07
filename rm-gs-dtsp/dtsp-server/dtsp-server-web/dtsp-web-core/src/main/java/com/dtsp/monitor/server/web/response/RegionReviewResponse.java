package com.dtsp.monitor.server.web.response;

public class RegionReviewResponse {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 教学区域编号
     */
    private String seq;
    /**
     * 启用标识
     */
    private String flag;
    /**
     * 原因
     */
    private String reason;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getSeq() {
        return seq;
    }

    public void setSeq(String seq) {
        this.seq = seq;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
