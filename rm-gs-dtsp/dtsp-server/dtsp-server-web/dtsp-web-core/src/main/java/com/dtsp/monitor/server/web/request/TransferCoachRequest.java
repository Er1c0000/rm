package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.server.web.common.valid.LengthValid;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class TransferCoachRequest {
    private static final long serialVersionUID = 1L;
    /**
     * 培训机构编号
     */
    @NotBlank
    @LengthValid(length = 18)
    @ApiModelProperty(value = "培训机构编号", required = true, example = "最大长度18")
    private String inscode;

    /**
     * 培训机构名称
     */
    @Excel(name = "培训机构名称")
    private String schoolName;

    /**
     * 内部唯一标识
     */
    @Excel(name = "内部唯一标识")
    private String insideMark;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String name;

    /**
     * 性别	1:男性;2:女性
     */
    @Excel(name = "性别	1:男性;2:女性")
    private Integer sex;

    /**
     * 身份证号
     */
    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "身份证号", required = true, example = "最大长度128")
    private String idcard;

    /**
     * 手机号码
     */
    @Excel(name = "手机号码")
    private String mobile;

    /**
     * 联系地址
     */
    @Excel(name = "联系地址")
    private String address;

    /**
     * 照片文件ID	成功上传的教练员头像文件ID
     */
    @Excel(name = "照片文件ID	成功上传的教练员头像文件ID")
    private String photo;

    /**
     * 准许文件照片文件ID
     */
    @Excel(name = "准许文件照片文件ID")
    private String photo1;

    /**
     * 驾驶证图片文件id
     */
    @Excel(name = "驾驶证图片文件id")
    private String photo2;

    /**
     * 成功上传的留底备案图片文件ID
     */
    @Excel(name = "成功上传的留底备案图片文件ID")
    private String photo3;

    /**
     * 执教证证图片文件id
     */
    @Excel(name = "执教证证图片文件id")
    private String photo4;

    /**
     * 指纹图片ID	成功上传的指纹图片ID
     */
    @Excel(name = "指纹图片ID	成功上传的指纹图片ID")
    private String fingerprint;

    /**
     * 行驶证证照片文件id
     */
    @Excel(name = "行驶证证照片文件id")
    private String drilicenseprint;

    /**
     * 驾驶证号
     */
    @Excel(name = "驾驶证号")
    private String drilicence;

    /**
     * 驾驶证初领日期	YYYY-MM-DD
     */
    @Excel(name = "驾驶证初领日期	YYYY-MM-DD")
    private String fstdrilicdate;

    /**
     * 职业资格证号
     */
    @Excel(name = "职业资格证号")
    private String occupationno;

    /**
     * 职业资格等级	1:一级 2:二级 3:三级 4:四级
     */
    @Excel(name = "职业资格等级	1:一级 2:二级 3:三级 4:四级")
    private Long occupationlevel;

    /**
     * 准教科目
     */
    @Excel(name = "准教科目")
    private String teachingsubjects;

    /**
     * 准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String dripermitted;

    /**
     * 准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String teachpermitted;

    /**
     * 供职状态	0:在职 1:离职
     */
    @Excel(name = "供职状态	0:在职 1:离职")
    private Integer employstatus;

    /**
     * 入职日期	YYYY-MM-DD
     */
    @Excel(name = "入职日期	YYYY-MM-DD")
    private String hiredate;

    /**
     * 离职日期	YYYY-MM-DD
     */
    @Excel(name = "离职日期	YYYY-MM-DD")
    private String leavedate;

    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    @Excel(name = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案")
    private Integer syncStatus;

    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核
     */
    @Excel(name = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核")
    private Integer checkStatus;

    /**
     * 信息来源 1:驾校,2:计时首次提交,3:计时
     */
    @Excel(name = "信息来源 1:驾校,2:计时首次提交,3:计时")
    private Integer sourceType;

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

    public @NotBlank String getInscode() {
        return inscode;
    }

    public void setInscode(@NotBlank String inscode) {
        this.inscode = inscode;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getInsideMark() {
        return insideMark;
    }

    public void setInsideMark(String insideMark) {
        this.insideMark = insideMark;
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

    public @NotBlank String getIdcard() {
        return idcard;
    }

    public void setIdcard(@NotBlank String idcard) {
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

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getPhoto1() {
        return photo1;
    }

    public void setPhoto1(String photo1) {
        this.photo1 = photo1;
    }

    public String getPhoto2() {
        return photo2;
    }

    public void setPhoto2(String photo2) {
        this.photo2 = photo2;
    }

    public String getPhoto3() {
        return photo3;
    }

    public void setPhoto3(String photo3) {
        this.photo3 = photo3;
    }

    public String getPhoto4() {
        return photo4;
    }

    public void setPhoto4(String photo4) {
        this.photo4 = photo4;
    }

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
    }

    public String getDrilicenseprint() {
        return drilicenseprint;
    }

    public void setDrilicenseprint(String drilicenseprint) {
        this.drilicenseprint = drilicenseprint;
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

    public Long getOccupationlevel() {
        return occupationlevel;
    }

    public void setOccupationlevel(Long occupationlevel) {
        this.occupationlevel = occupationlevel;
    }

    public String getTeachingsubjects() {
        return teachingsubjects;
    }

    public void setTeachingsubjects(String teachingsubjects) {
        this.teachingsubjects = teachingsubjects;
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

    public Integer getEmploystatus() {
        return employstatus;
    }

    public void setEmploystatus(Integer employstatus) {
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

    public Integer getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(Integer syncStatus) {
        this.syncStatus = syncStatus;
    }

    public Integer getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Integer checkStatus) {
        this.checkStatus = checkStatus;
    }

    public Integer getSourceType() {
        return sourceType;
    }

    public void setSourceType(Integer sourceType) {
        this.sourceType = sourceType;
    }
}
