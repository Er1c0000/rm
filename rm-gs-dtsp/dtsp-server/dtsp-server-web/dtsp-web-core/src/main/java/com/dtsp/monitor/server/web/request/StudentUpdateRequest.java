package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.server.web.common.valid.LengthValid;
import io.swagger.annotations.ApiModelProperty;

public class StudentUpdateRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 证件类型
     */
    private String cardtype;
    /**
     * 证件号
     */
    private String idcard;
    /**
     * 国籍
     */
    private String nationality;
    /**
     * 姓名
     */
    private String name;
    /**
     * 性别
     */
    private String sex;
    /**
     * 手机号码
     */
    private String phone;
    /**
     * 准许文件照片文件ID
     */
    private Long photo1;
    /**
     * 联系地址
     */
    private String address;
    /**
     * 照片文件ID
     */
    private Long photo;
    /**
     * 指纹图片ID
     */
    private Long fingerprint;
    /**
     * 业务类型
     */
    private String busitype;
    /**
     * 驾驶证号
     */
    private String drilicnum;
    /**
     * 驾驶证初领日期
     */
    private String fstdrilicdate;
    /**
     * 原准驾车型
     */
    private String perdritype;
    /**
     * 培训车型
     */
    private String traintype;
    /**
     * 报名时间
     */
    private String  applydate;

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

    public String getCardtype() {
        return cardtype;
    }

    public void setCardtype(String cardtype) {
        this.cardtype = cardtype;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Long getPhoto1() {
        return photo1;
    }

    public void setPhoto1(Long photo1) {
        this.photo1 = photo1;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getPhoto() {
        return photo;
    }

    public void setPhoto(Long photo) {
        this.photo = photo;
    }

    public Long getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(Long fingerprint) {
        this.fingerprint = fingerprint;
    }

    public String getBusitype() {
        return busitype;
    }

    public void setBusitype(String busitype) {
        this.busitype = busitype;
    }

    public String getDrilicnum() {
        return drilicnum;
    }

    public void setDrilicnum(String drilicnum) {
        this.drilicnum = drilicnum;
    }

    public String getFstdrilicdate() {
        return fstdrilicdate;
    }

    public void setFstdrilicdate(String fstdrilicdate) {
        this.fstdrilicdate = fstdrilicdate;
    }

    public String getPerdritype() {
        return perdritype;
    }

    public void setPerdritype(String perdritype) {
        this.perdritype = perdritype;
    }

    public String getTraintype() {
        return traintype;
    }

    public void setTraintype(String traintype) {
        this.traintype = traintype;
    }

    public String getApplydate() {
        return applydate;
    }

    public void setApplydate(String applydate) {
        this.applydate = applydate;
    }
}
