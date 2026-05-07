package com.dtsp.monitor.server.web.response;

import java.util.List;

public class StagetrainningtimereviewResponse {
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
     * 阶段学时通过审核标志
     */
    private String valid;
    /**
     * 审核认可学时
     */
    private Integer validtime;
    /**
     * 补学学时
     */
    private Integer needfultime;
    /**
     * 审核学时合格
     */
    private Integer duration;
    /**
     * 电子培训部分记录表PDF文件ID
     */
    private Long pdfid;
    /**
     * 管理部门电子签章数据
     */
    private String esignature;
    /**
     * 不合格学时
     */
    private Integer totalinvalidtime;
    /**
     * 学时审核结果数组
     */
    private List<RecordarryResponse> recordarry;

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

    public String getValid() {
        return valid;
    }

    public void setValid(String valid) {
        this.valid = valid;
    }

    public Integer getValidtime() {
        return validtime;
    }

    public void setValidtime(Integer validtime) {
        this.validtime = validtime;
    }

    public Integer getNeedfultime() {
        return needfultime;
    }

    public void setNeedfultime(Integer needfultime) {
        this.needfultime = needfultime;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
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

    public Integer getTotalinvalidtime() {
        return totalinvalidtime;
    }

    public void setTotalinvalidtime(Integer totalinvalidtime) {
        this.totalinvalidtime = totalinvalidtime;
    }

    public List<RecordarryResponse> getRecordarry() {
        return recordarry;
    }

    public void setRecordarry(List<RecordarryResponse> recordarry) {
        this.recordarry = recordarry;
    }
}
