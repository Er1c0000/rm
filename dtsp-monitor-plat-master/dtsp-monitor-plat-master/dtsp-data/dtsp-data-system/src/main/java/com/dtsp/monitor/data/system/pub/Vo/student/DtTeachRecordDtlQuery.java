package com.dtsp.monitor.data.system.pub.Vo.student;

import java.util.List;

public class DtTeachRecordDtlQuery {
    private Integer subjectid;
    private String stunum;
    private Integer busitype;
    private Integer classCode;
    private Integer status;
    private String beginTime;
    private String endTime;
    private List<String> recnums;

    public Integer getSubjectid() {
        return subjectid;
    }

    public void setSubjectid(Integer subjectid) {
        this.subjectid = subjectid;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public Integer getBusitype() {
        return busitype;
    }

    public void setBusitype(Integer busitype) {
        this.busitype = busitype;
    }

    public Integer getClassCode() {
        return classCode;
    }

    public void setClassCode(Integer classCode) {
        this.classCode = classCode;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getBeginTime() {
        return beginTime;
    }

    public void setBeginTime(String beginTime) {
        this.beginTime = beginTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public List<String> getRecnums() {
        return recnums;
    }

    public void setRecnums(List<String> recnums) {
        this.recnums = recnums;
    }
}
