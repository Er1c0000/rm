package com.dtsp.monitor.server.web.response;

public class ComplaintResponse {
    /**
     * 学员编号1
     */
    private String stunum;
    /**
     * 投诉对象类型1
     */
    private String type;
    /**
     * 投诉对象编号1
     */
    private String objenum;
    /**
     * 投诉时间1
     */
    private String cdate;
    /**
     * 投诉内容1
     */
    private String content;
    /**
     * 管理部门处理意见
     */
    private String depaopinion;
    /**
     * 培训机构处理意见1
     */
    private String schopinion;

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getObjenum() {
        return objenum;
    }

    public void setObjenum(String objenum) {
        this.objenum = objenum;
    }

    public String getCdate() {
        return cdate;
    }

    public void setCdate(String cdate) {
        this.cdate = cdate;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDepaopinion() {
        return depaopinion;
    }

    public void setDepaopinion(String depaopinion) {
        this.depaopinion = depaopinion;
    }

    public String getSchopinion() {
        return schopinion;
    }

    public void setSchopinion(String schopinion) {
        this.schopinion = schopinion;
    }
}
