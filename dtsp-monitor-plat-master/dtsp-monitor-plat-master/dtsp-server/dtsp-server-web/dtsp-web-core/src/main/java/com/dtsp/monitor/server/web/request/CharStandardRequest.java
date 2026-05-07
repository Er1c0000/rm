package com.dtsp.monitor.server.web.request;

import java.math.BigDecimal;

public class CharStandardRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 收费标准编号
     */
    private Integer seq;
    /**
     * 培训车型
     */
    private String vehicletype;
    /**
     * 培训模式
     */
    private Integer trainningmode;
    /**
     * 培训部分及方式
     */
    private Integer subject;
    /**
     * 培训时段
     */
    private Integer trainningtime;
    /**
     * 收费模式
     */
    private Integer chargemode;
    /**
     * 付费模式
     */
    private Integer paymode;
    /**
     * 服务内容
     */
    private String service;
    /**
     * 金额
     */
    private BigDecimal price;
    /**
     * 班型名称
     */
    private String classcurr;
    /**
     * 更新时间
     */
    private String uptime;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public Integer getSeq() {
        return seq;
    }

    public void setSeq(Integer seq) {
        this.seq = seq;
    }

    public String getVehicletype() {
        return vehicletype;
    }

    public void setVehicletype(String vehicletype) {
        this.vehicletype = vehicletype;
    }

    public Integer getTrainningmode() {
        return trainningmode;
    }

    public void setTrainningmode(Integer trainningmode) {
        this.trainningmode = trainningmode;
    }

    public Integer getSubject() {
        return subject;
    }

    public void setSubject(Integer subject) {
        this.subject = subject;
    }

    public Integer getTrainningtime() {
        return trainningtime;
    }

    public void setTrainningtime(Integer trainningtime) {
        this.trainningtime = trainningtime;
    }

    public Integer getChargemode() {
        return chargemode;
    }

    public void setChargemode(Integer chargemode) {
        this.chargemode = chargemode;
    }

    public Integer getPaymode() {
        return paymode;
    }

    public void setPaymode(Integer paymode) {
        this.paymode = paymode;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getClasscurr() {
        return classcurr;
    }

    public void setClasscurr(String classcurr) {
        this.classcurr = classcurr;
    }

    public String getUptime() {
        return uptime;
    }

    public void setUptime(String uptime) {
        this.uptime = uptime;
    }
}
