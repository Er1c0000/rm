package com.dtsp.monitor.server.web.request;

import javax.validation.constraints.Pattern;

public class ExaminerUpdateRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 考核员编号
     */
    private String examnum;
    /**
     * 姓名
     */
    private String name;
    /**
     * 性别
     */
    private Integer sex;
    /**
     * 身份证号
     */
    private String idcard;
    /**
     * 手机号码
     */
    private String mobile;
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
     * 驾驶证号
     */
    private String drilicence;
    /**
     * 驾驶证初领日期
     */
    private String fstdrilicdate;
    /**
     * 职业资格证号
     */
    private String occupationno;
    /**
     * 职业资格等级
     */
    @Pattern(regexp = "^[1-4]*$", message = "职业资格等级码值不对")
    private String occupationlevel;
    /**
     * 准驾车型
     */
    private String dripermitted;
    /**
     * 准教车型
     */
    private String teachpermitted;
    /**
     * 供职状态
     */
    @Pattern(regexp = "^[0-1]*$", message = "供职状态码值不对")
    private String employstatus;
    /**
     * 入职日期
     */
    private String hiredate;
    /**
     * 离职日期
     */
    private String leavedate;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getExamnum() {
        return examnum;
    }

    public void setExamnum(String examnum) {
        this.examnum = examnum;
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
