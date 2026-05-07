package com.dtsp.monitor.server.web.request;

public class TrainimginfoRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 教练编号
     */
    private String coachnum;
    /**
     * 课程
     */
    private String subjcode;
    /**
     * 来源计时终端编号
     */
    private String platnum;
    /**
     * 电子教学日志编号
     */
    private String recnum;
    /**
     * 时间
     */
    private String ptime;
    /**
     * 成功上传的图片文件ID
     */
    private String fileid;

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

    public String getCoachnum() {
        return coachnum;
    }

    public void setCoachnum(String coachnum) {
        this.coachnum = coachnum;
    }

    public String getSubjcode() {
        return subjcode;
    }

    public void setSubjcode(String subjcode) {
        this.subjcode = subjcode;
    }

    public String getPlatnum() {
        return platnum;
    }

    public void setPlatnum(String platnum) {
        this.platnum = platnum;
    }

    public String getRecnum() {
        return recnum;
    }

    public void setRecnum(String recnum) {
        this.recnum = recnum;
    }

    public String getPtime() {
        return ptime;
    }

    public void setPtime(String ptime) {
        this.ptime = ptime;
    }

    public String getFileid() {
        return fileid;
    }

    public void setFileid(String fileid) {
        this.fileid = fileid;
    }
}
