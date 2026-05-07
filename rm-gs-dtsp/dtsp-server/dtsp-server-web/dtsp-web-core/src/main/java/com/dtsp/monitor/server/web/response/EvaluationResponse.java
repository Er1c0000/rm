package com.dtsp.monitor.server.web.response;

public class EvaluationResponse {
    /**
     * 学员编号1
     */
    private String stunum;
    /**
     * 评价对象编号1
     */
    private String evalobject;
    /**
     * 评价对象类型1
     */
    private Integer type;
    /**
     * 总体满意度1
     */
    private Integer overall;
    /**
     * 培训部分1
     */
    private Integer part;
    /**
     * 评价时间1
     */
    private String evaluatetime;
    /**
     * 评价用语列表1
     */
    private String srvmanner;
    /**
     * 个性化评价1
     */
    private String personaleval;

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getEvalobject() {
        return evalobject;
    }

    public void setEvalobject(String evalobject) {
        this.evalobject = evalobject;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getOverall() {
        return overall;
    }

    public void setOverall(Integer overall) {
        this.overall = overall;
    }

    public Integer getPart() {
        return part;
    }

    public void setPart(Integer part) {
        this.part = part;
    }

    public String getEvaluatetime() {
        return evaluatetime;
    }

    public void setEvaluatetime(String evaluatetime) {
        this.evaluatetime = evaluatetime;
    }

    public String getSrvmanner() {
        return srvmanner;
    }

    public void setSrvmanner(String srvmanner) {
        this.srvmanner = srvmanner;
    }

    public String getPersonaleval() {
        return personaleval;
    }

    public void setPersonaleval(String personaleval) {
        this.personaleval = personaleval;
    }
}
