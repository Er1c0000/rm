package com.dtsp.monitor.server.web.request;

public class ComplaintRequest {
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 投诉对象类型
     */
    private Integer type;
    /**
     * 投诉对象编号
     */
    private String objenum;
    /**
     * 投诉时间
     */
    private String cdate;
    /**
     * 投诉内容
     */
    private String content;
    /**
     * 管理部门处理意见
     */
    private String depaopinion;
    /**
     * 培训机构处理意见
     */
    private String schopinion;

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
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
