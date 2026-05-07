package com.dtsp.monitor.server.web.request;

public class GraduationRequest {
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 发证培训机构编号
     */
    private String autinscode;
    /**
     * 结业证书编号
     */
    private String gracertnum;
    /**
     * 结业证书发放日期
     */
    private String grantdate;
    /**
     * 结业证书PDF文件ID
     */
    private Long pdfid;
    /**
     * 培训机构电子签章数据
     */
    private String esignature;

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getAutinscode() {
        return autinscode;
    }

    public void setAutinscode(String autinscode) {
        this.autinscode = autinscode;
    }

    public String getGracertnum() {
        return gracertnum;
    }

    public void setGracertnum(String gracertnum) {
        this.gracertnum = gracertnum;
    }

    public String getGrantdate() {
        return grantdate;
    }

    public void setGrantdate(String grantdate) {
        this.grantdate = grantdate;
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
}
