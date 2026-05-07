package com.dtsp.monitor.server.web.request;

public class CoachSubmitRequest {
    /**
     * 培训机构编号
     */
    private String transfernum;
    /**
     * 照片文件ID
     */
    private String photo3;
    /**
     * 照片文件ID
     */
    private String photo4;


    public String getTransfernum() {
        return transfernum;
    }

    public void setTransfernum(String transfernum) {
        this.transfernum = transfernum;
    }

    public String getPhoto3() {
        return photo3;
    }

    public void setPhoto3(String photo3) {
        this.photo3 = photo3;
    }

    public String getPhoto4() {
        return photo4;
    }

    public void setPhoto4(String photo4) {
        this.photo4 = photo4;
    }
}
