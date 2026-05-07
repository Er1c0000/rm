package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.server.web.common.valid.LengthValid;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class CoachUpdateRequest {
    @NotBlank
    @LengthValid(length = 18)
    @ApiModelProperty(value = "培训机构编号", required = true, example = "最大长度18")
    private String inscode;

    @NotBlank
    @LengthValid(length = 18)
    @ApiModelProperty(value = "教练员编号", required = true, example = "最大长度18")
    private String coachnum;

    @NotBlank
    @LengthValid(length = 64)
    @ApiModelProperty(value = "姓名", required = true, example = "最大长度64")
    private String name;

    @LengthValid(length = 4)
    @ApiModelProperty(value = "性别1:男性;2:女性", required = true, example = "最大长度4")
    private Integer sex;

    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "身份证号", required = true, example = "最大长度128")
    private String idcard;

    @NotBlank
    @LengthValid(length = 32)
    @ApiModelProperty(value = "手机号码", required = true, example = "最大长度32")
    private String mobile;

    @LengthValid(length = 256)
    @ApiModelProperty(value = "联系地址", required = true, example = "最大长度256")
    private String address;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "照片文件ID", required = true, example = "最大长度16")
    private Long photo;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "准许文件照片文件ID", required = true, example = "最大长度16")
    private Long photo1;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "驾驶证照片文件ID", required = true, example = "最大长度16")
    private Long photo2;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "指纹图片ID", required = true, example = "最大长度16")
    private Long fingerprint;

    /**
     * 行驶证文件照片文件ID
     */
    private Long drilicenseprint;

    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "驾驶证号", required = true, example = "最大长度128")
    private String drilicence;

    @NotBlank
    @LengthValid(length = 64)
    @ApiModelProperty(value = "驾驶证初领日期", required = true, example = "最大长度64")
    private String fstdrilicdate;

    @LengthValid(length = 128)
    @ApiModelProperty(value = "职业资格证号", required = true, example = "最大长度128")
    private String occupationno;

    @LengthValid(length = 8)
    @ApiModelProperty(value = "职业资格等级", required = true, example = "最大长度8")
    @Pattern(regexp = "^[1-4]*$", message = "职业资格等级码值不对")
    private String occupationlevel;

    @NotBlank
    @LengthValid(length = 8)
    @ApiModelProperty(value = "准驾车型", required = true, example = "最大长度8")
    private String dripermitted;

    @NotBlank
    @LengthValid(length = 8)
    @ApiModelProperty(value = "准教车型", required = true, example = "最大长度8")
    private String teachpermitted;

    @NotBlank
    @LengthValid(length = 4)
    @ApiModelProperty(value = "供职状态 0:在职 1:离职", required = true, example = "最大长度4")
    @Pattern(regexp = "^[0-1]*$", message = "供职状态码值不对")
    private String employstatus;

    @NotBlank
    @LengthValid(length = 64)
    @ApiModelProperty(value = "入职日期", required = true, example = "最大长度64")
    private String hiredate;

    @LengthValid(length = 64)
    @ApiModelProperty(value = "离职日期 YYYYMMDD", required = true, example = "最大长度64")
    private String leavedate;

    /**
     * 执教卡号
     */
    private String certificateCode;

    public String getCertificateCode() {
        return certificateCode;
    }

    public void setCertificateCode(String certificateCode) {
        this.certificateCode = certificateCode;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getCoachnum() {
        return coachnum;
    }

    public void setCoachnum(String coachnum) {
        this.coachnum = coachnum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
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

    public Long getPhoto1() {
        return photo1;
    }

    public void setPhoto1(Long photo1) {
        this.photo1 = photo1;
    }

    public Long getPhoto2() {
        return photo2;
    }

    public void setPhoto2(Long photo2) {
        this.photo2 = photo2;
    }

    public Long getDrilicenseprint() {
        return drilicenseprint;
    }

    public void setDrilicenseprint(Long drilicenseprint) {
        this.drilicenseprint = drilicenseprint;
    }

    public Long getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(Long fingerprint) {
        this.fingerprint = fingerprint;
    }

    public String getDrilicence() {
        return drilicence;
    }

    public void setDrilicence(String drilicence) {
        this.drilicence = drilicence;
    }

    public String getFstdrilicdate() {
        return fstdrilicdate;
    }

    public void setFstdrilicdate(String fstdrilicdate) {
        this.fstdrilicdate = fstdrilicdate;
    }

    public String getOccupationno() {
        return occupationno;
    }

    public void setOccupationno(String occupationno) {
        this.occupationno = occupationno;
    }

    public String getOccupationlevel() {
        return occupationlevel;
    }

    public void setOccupationlevel(String occupationlevel) {
        this.occupationlevel = occupationlevel;
    }

    public String getDripermitted() {
        return dripermitted;
    }

    public void setDripermitted(String dripermitted) {
        this.dripermitted = dripermitted;
    }

    public String getTeachpermitted() {
        return teachpermitted;
    }

    public void setTeachpermitted(String teachpermitted) {
        this.teachpermitted = teachpermitted;
    }

    public String getEmploystatus() {
        return employstatus;
    }

    public void setEmploystatus(String employstatus) {
        this.employstatus = employstatus;
    }

    public String getHiredate() {
        return hiredate;
    }

    public void setHiredate(String hiredate) {
        this.hiredate = hiredate;
    }

    public String getLeavedate() {
        return leavedate;
    }

    public void setLeavedate(String leavedate) {
        this.leavedate = leavedate;
    }
}
