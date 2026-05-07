package com.dtsp.monitor.server.web.request;

public class TrainingcarSubmitRequest {
    /**
     * 培训机构编号
     */
    private String transfernum;
    /**
     * 培训机构编号
     */
    private String photo2;
    /**
     * 车架号
     */
    private String photo3;

    public String getPhoto3() {
        return photo3;
    }

    public void setPhoto3(String photo3) {
        this.photo3 = photo3;
    }

    public String getPhoto2() {
        return photo2;
    }

    public void setPhoto2(String photo2) {
        this.photo2 = photo2;
    }

    public String getTransfernum() {
        return transfernum;
    }

    public void setTransfernum(String transfernum) {
        this.transfernum = transfernum;
    }
}
