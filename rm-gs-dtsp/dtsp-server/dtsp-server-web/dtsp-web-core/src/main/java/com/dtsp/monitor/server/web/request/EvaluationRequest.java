package com.dtsp.monitor.server.web.request;

import io.swagger.models.auth.In;

public class EvaluationRequest {
    /**
     * 培训机构编号
     */
    private String stunum;
    /**
     * 培训机构编号
     */
    private String evalobject;
    /**
     * 培训机构编号
     */
    private Integer type;
    /**
     * 培训机构编号
     */
    private Integer overall;
    /**
     * 培训机构编号
     */
    private Integer part;
    /**
     * 培训机构编号
     */
    private String evaluatetime;
    /**
     * 培训机构编号
     */
    private String srvmanner;
    /**
     * 培训机构编号
     */
    private String teachlevel;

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

    public String getTeachlevel() {
        return teachlevel;
    }

    public void setTeachlevel(String teachlevel) {
        this.teachlevel = teachlevel;
    }
}
