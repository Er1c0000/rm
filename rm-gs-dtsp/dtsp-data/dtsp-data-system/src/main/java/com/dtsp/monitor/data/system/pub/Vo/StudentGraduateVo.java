package com.dtsp.monitor.data.system.pub.Vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.dtsp.monitor.base.common.annotation.Excel;

public class StudentGraduateVo {
    /** 驾校统一编号 */
    @Excel(name = "驾校统一编号")
    private String inscode;

    /** 驾校名称 */
    @Excel(name = "驾校名称")
    private String schoolName;
    /**
     * 省
     */
    @Excel(name = "省")
    private String province;
    /**
     * 学市
     */
    @Excel(name = "市")
    private String city;
    /**
     * 区
     */
    @Excel(name = "区")
    private String district;
    /**
     * 区名称
     */
    @Excel(name = "区名称")
    private String districtName;

    /** 学员编号	统一编号 */
    @Excel(name = "学员编号	统一编号")
    private String stunum;

    /** 学员名称 */
    @Excel(name = "学员名称")
    private String studentName;

    /**
     * 证件号
     */
    @Excel(name = "证件号")
    private String idcard;

    /** 发证培训机构编号	统一编号 */
    @Excel(name = "发证培训机构编号	统一编号")
    private String autinscode;

    /** 结业证书编号	省级道路运输管理机构统一编号 */
    @Excel(name = "结业证书编号	省级道路运输管理机构统一编号")
    private String gracertnum;

    /** 结业证书发放日期	YYYYMMDD */
    @Excel(name = "结业证书发放日期	YYYYMMDD")
    private String grantdate;

    /** 结业证书PDF文件ID */
    @Excel(name = "结业证书PDF文件ID")
    private String pdfid;

    /**
     * 结业证书网络地址
     */
    @TableField(exist = false)
    private String pdfUrl;

    /** 培训机构电子签章数据 */
    @Excel(name = "培训机构电子签章数据")
    private String esignature;

    /** 创建日期 */
    @Excel(name = "创建日期")
    private String createTime;

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getDistrictName() {
        return districtName;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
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

    public String getPdfid() {
        return pdfid;
    }

    public void setPdfid(String pdfid) {
        this.pdfid = pdfid;
    }

    public String getEsignature() {
        return esignature;
    }

    public void setEsignature(String esignature) {
        this.esignature = esignature;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
