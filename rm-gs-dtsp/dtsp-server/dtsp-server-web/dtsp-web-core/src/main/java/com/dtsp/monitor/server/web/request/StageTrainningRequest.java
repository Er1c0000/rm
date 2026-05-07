package com.dtsp.monitor.server.web.request;

import java.math.BigDecimal;
import java.util.List;

public class StageTrainningRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 培训部分
     */
    private Integer subject;
    /**
     * 培训部分总学时
     */
    private Integer totaltime;
    /**
     * 实车教学学时
     */
    private Integer vehicletime;
    /**
     * 课堂教学学时
     */
    private Integer classtime;
    /**
     * 模拟器教学学时
     */
    private Integer simulatortime;
    /**
     * 远程教学学时
     */
    private Integer networktime;
    /**
     * 培训学时
     */
    private Integer duration;
    /**
     * 考核结果
     */
    private Integer examresult;
    /**
     * 培训里程
     */
    private BigDecimal mileage;
    /**
     * 电子培训部分记录表PDF文件ID
     */
    private Long pdfid;
    /**
     * 培训机构电子签章数据
     */
    private String esignature;
    /**
     * 学时组成
     */
    private Integer rectype;
    /**
     * 学时记录编号数组
     */
    private List<Rnum> recarray;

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

    public Integer getSubject() {
        return subject;
    }

    public void setSubject(Integer subject) {
        this.subject = subject;
    }

    public Integer getTotaltime() {
        return totaltime;
    }

    public void setTotaltime(Integer totaltime) {
        this.totaltime = totaltime;
    }

    public Integer getVehicletime() {
        return vehicletime;
    }

    public void setVehicletime(Integer vehicletime) {
        this.vehicletime = vehicletime;
    }

    public Integer getClasstime() {
        return classtime;
    }

    public void setClasstime(Integer classtime) {
        this.classtime = classtime;
    }

    public Integer getSimulatortime() {
        return simulatortime;
    }

    public void setSimulatortime(Integer simulatortime) {
        this.simulatortime = simulatortime;
    }

    public Integer getNetworktime() {
        return networktime;
    }

    public void setNetworktime(Integer networktime) {
        this.networktime = networktime;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Integer getExamresult() {
        return examresult;
    }

    public void setExamresult(Integer examresult) {
        this.examresult = examresult;
    }

    public BigDecimal getMileage() {
        return mileage;
    }

    public void setMileage(BigDecimal mileage) {
        this.mileage = mileage;
    }

    public Long getPdfid() {
        return pdfid;
    }

    public void setPdfid(Long pdfid) {
        this.pdfid = pdfid;
    }

    public String getEsignature() {
        return esignature;
    }

    public void setEsignature(String esignature) {
        this.esignature = esignature;
    }

    public Integer getRectype() {
        return rectype;
    }

    public void setRectype(Integer rectype) {
        this.rectype = rectype;
    }

    public List<Rnum> getRecarray() {
        return recarray;
    }

    public void setRecarray(List<Rnum> recarray) {
        this.recarray = recarray;
    }
}
