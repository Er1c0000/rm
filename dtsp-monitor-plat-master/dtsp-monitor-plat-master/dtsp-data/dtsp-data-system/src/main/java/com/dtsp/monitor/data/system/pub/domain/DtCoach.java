package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@TableName("dt_coach")
public class DtCoach extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Integer id;

    /** 教练员编号	统一编号 */
    @Excel(name = "教练员编号")
    private String coachnum;

    /** 培训机构编号 */
    @Excel(name = "机构编号")
    private String inscode;

    /** 培训机构名称 */
    @Excel(name = "机构名称")
    private String schoolName;

    /** 内部唯一标识 */
    @Excel(name = "内部唯一标识")
    private String insideMark;

    /** 姓名 */
    @Excel(name = "姓名")
    private String coachName;

    /** 性别	1:男性;2:女性 */
    @Excel(name = "性别",readConverterExp = "1=男性,2=女性")
    private Integer sex;

    @TableField(exist = false)
    private String sexvalue;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String idcard;

    /**
     * 年龄
     */
    @TableField(exist = false)
    private String age;

    /** 手机号码 */
    @Excel(name = "手机号码")
    private String mobile;

    /** 联系地址 */
    @Excel(name = "联系地址")
    private String address;

    /** 照片文件ID	成功上传的教练员头像文件ID */
    private String photo;

    /** 转入转出证明文件id */
    private String photo1;

    /** 驾驶证照片文件id */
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
     * 行驶证文件照片文件ID
     */
    private String drilicenseprint;

    @TableField(exist = false)
    private String photourl;//照片文件地址

    /** 指纹图片ID	成功上传的指纹图片ID */
    @Excel(name = "指纹图片")
    private String fingerprint;

    /** 驾驶证号 */
    @Excel(name = "驾驶证号")
    private String drilicence;

    /** 驾驶证初领日期	YYYYMMDD */
    @Excel(name = "驾驶证初领日期")
    private String fstdrilicdate;

    /** 职业资格证号 */
    @Excel(name = "职业资格证号")
    private String occupationno;

    /** 职业资格等级	1:一级 2:二级 3:三级 4:四级 */
    @Excel(name = "职业资格等级",readConverterExp = "1=一级,2=二级,3=三级,4=四级")
    private Integer occupationlevel;

    @TableField(exist = false)
    private String occupationlevelvalue;

    /** 准教科目 */
    @Excel(name = "准教科目")
    private String teachingsubjects;

    /** 准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "准驾车型")
    private String dripermitted;

    /** 准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "准教车型")
    private String teachpermitted;

    /** 供职状态	0:在职 1:离职 */
    @Excel(name = "供职状态",readConverterExp = "0=在职,1=离职")
    private Integer employstatus;

    @TableField(exist = false)
    private String employstatusvalue;


    /** 入职日期	YYYYMMDD */
    @Excel(name = "入职日期	YYYYMMDD")
    private String hiredate;

    /** 离职日期	YYYYMMDD */
    @Excel(name = "离职日期	YYYYMMDD")
    private String leavedate;

    /** 信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA */
    @Excel(name = "信誉等级",readConverterExp = "0=--,1=B,2=A,3=AA,4=AAA")
    private Integer reputationLevel;

    @TableField(exist = false)
    private String reputationLevelvalue;


    /** 信誉状态：dict_reputation_status 0:不变 1:上升 2:下降 */
    @Excel(name = "信誉状态",readConverterExp = "0=不变,1=上升,2=下降")
    private Integer reputationStatus;

    @TableField(exist = false)
    private String reputationStatusvalue;

    /** 投诉数量 */
    @Excel(name = "投诉数量")
    private Integer complaintNum;

    /** 最近投诉时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最近投诉时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime complaintAt;

    /** 排序 */
    @Excel(name = "排序")
    private Integer sort;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    @TableField(exist = false)
    private String syncStatusvalue;


    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    @TableField(exist = false)
    private String checkStatusvalue;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    @Excel(name = "信息来源",readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    @TableField(exist = false)
    private String sourceTypevalue;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    @Excel(name = "拉黑状态",readConverterExp = "0=未拉黑,1=已拉黑")
    private Integer blackStatus;

    @TableField(exist = false)
    private String blackStatusvalue;


    /** delstatus  0-正常   1.删除*/
    @Excel(name = "删除状态",readConverterExp = "0=正常,1=删除")
    private Integer delstatus;

    @TableField(exist = false)
    private String delstatusvalue;


    @TableField(exist = false)
    private String[] ids;

    @Excel(name = "带教状态",readConverterExp = "1=正常,2=停训")
    private Integer busistatus;

    @TableField(exist = false)
    private String busistatusvalue;

    /** 管辖机构ID */
    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    @TableField(exist = false)
    private String jurname;

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

    @TableField(exist = false)
    private String district;


    @TableField(exist = false)
    private Integer ageMin;
    @TableField(exist = false)
    private Integer ageMax;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;


    /**
     * 是否有执教卡 0-没有 1-有
     */
    @Excel(name = "执教卡",readConverterExp = "0=没有,1=有")
    private String hascert;

    /**
     * 发卡日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime certdate;

    /**
     * 证书编码
     */
    private String certificateCode;

    /**
     * 证书编码二维码
     */
    private String certificateQrCode;

    /**
     * 姓名首字母拼音
     */
    private String namePy;

    public String getNamePy() {
        return namePy;
    }

    public void setNamePy(String namePy) {
        this.namePy = namePy;
    }

    public String getHascert() {
        return hascert;
    }

    public void setHascert(String hascert) {
        this.hascert = hascert;
    }

    public LocalDateTime getCertdate() {
        return certdate;
    }

    public void setCertdate(LocalDateTime certdate) {
        this.certdate = certdate;
    }

    public String getCertificateCode() {
        return certificateCode;
    }

    public void setCertificateCode(String certificateCode) {
        this.certificateCode = certificateCode;
    }

    public String getCertificateQrCode() {
        return certificateQrCode;
    }

    public void setCertificateQrCode(String certificateQrCode) {
        this.certificateQrCode = certificateQrCode;
    }

    @Override
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    @Override
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public Integer getAgeMin() {
        return ageMin;
    }

    public void setAgeMin(Integer ageMin) {
        this.ageMin = ageMin;
    }

    public Integer getAgeMax() {
        return ageMax;
    }

    public void setAgeMax(Integer ageMax) {
        this.ageMax = ageMax;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public LocalDateTime getSyncTime() {
        return syncTime;
    }

    public void setSyncTime(LocalDateTime syncTime) {
        this.syncTime = syncTime;
    }

    public LocalDateTime getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(LocalDateTime checkTime) {
        this.checkTime = checkTime;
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

    @TableField(exist = false)
    private Set<String> inscodes;

    public Set<String> getInscodes() {
        return inscodes;
    }

    public void setInscodes(Set<String> inscodes) {
        this.inscodes = inscodes;
    }

    public List<Long> getSchoolids() {
        return schoolids;
    }

    public void setSchoolids(List<Long> schoolids) {
        this.schoolids = schoolids;
    }

    public Long getJurid() {
        return jurid;
    }

    public void setJurid(Long jurid) {
        this.jurid = jurid;
    }

    public List<Long> getJurids() {
        return jurids;
    }

    public void setJurids(List<Long> jurids) {
        this.jurids = jurids;
    }

    public String getJurname() {
        return jurname;
    }

    public void setJurname(String jurname) {
        this.jurname = jurname;
    }

    public String getSexvalue() {
        return sexvalue;
    }

    public void setSexvalue(String sexvalue) {
        this.sexvalue = sexvalue;
    }

    public String getOccupationlevelvalue() {
        return occupationlevelvalue;
    }

    public void setOccupationlevelvalue(String occupationlevelvalue) {
        this.occupationlevelvalue = occupationlevelvalue;
    }

    public String getEmploystatusvalue() {
        return employstatusvalue;
    }

    public void setEmploystatusvalue(String employstatusvalue) {
        this.employstatusvalue = employstatusvalue;
    }

    public String getReputationLevelvalue() {
        return reputationLevelvalue;
    }

    public void setReputationLevelvalue(String reputationLevelvalue) {
        this.reputationLevelvalue = reputationLevelvalue;
    }

    public String getReputationStatusvalue() {
        return reputationStatusvalue;
    }

    public void setReputationStatusvalue(String reputationStatusvalue) {
        this.reputationStatusvalue = reputationStatusvalue;
    }

    public String getSyncStatusvalue() {
        return syncStatusvalue;
    }

    public void setSyncStatusvalue(String syncStatusvalue) {
        this.syncStatusvalue = syncStatusvalue;
    }

    public String getCheckStatusvalue() {
        return checkStatusvalue;
    }

    public void setCheckStatusvalue(String checkStatusvalue) {
        this.checkStatusvalue = checkStatusvalue;
    }

    public String getSourceTypevalue() {
        return sourceTypevalue;
    }

    public void setSourceTypevalue(String sourceTypevalue) {
        this.sourceTypevalue = sourceTypevalue;
    }

    public String getBlackStatusvalue() {
        return blackStatusvalue;
    }

    public void setBlackStatusvalue(String blackStatusvalue) {
        this.blackStatusvalue = blackStatusvalue;
    }

    public String getDelstatusvalue() {
        return delstatusvalue;
    }

    public void setDelstatusvalue(String delstatusvalue) {
        this.delstatusvalue = delstatusvalue;
    }

    public String getBusistatusvalue() {
        return busistatusvalue;
    }

    public void setBusistatusvalue(String busistatusvalue) {
        this.busistatusvalue = busistatusvalue;
    }

    public String[] getIds() {
        return ids;
    }

    public void setIds(String[] ids) {
        this.ids = ids;
    }
    public String getPhotourl() {
        return photourl;
    }

    public void setPhotourl(String photourl) {
        this.photourl = photourl;
    }

    public String getPhoto1() {
        return photo1;
    }

    public void setPhoto1(String photo1) {
        this.photo1 = photo1;
    }

    public Integer getDelstatus() {
        return delstatus;
    }

    public void setDelstatus(Integer delstatus) {
        this.delstatus = delstatus;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCoachnum() {
        return coachnum;
    }

    public void setCoachnum(String coachnum) {
        this.coachnum = coachnum;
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

    public String getInsideMark() {
        return insideMark;
    }

    public void setInsideMark(String insideMark) {
        this.insideMark = insideMark;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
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

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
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

    public Integer getOccupationlevel() {
        return occupationlevel;
    }

    public void setOccupationlevel(Integer occupationlevel) {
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

    public Integer getReputationLevel() {
        return reputationLevel;
    }

    public void setReputationLevel(Integer reputationLevel) {
        this.reputationLevel = reputationLevel;
    }

    public Integer getReputationStatus() {
        return reputationStatus;
    }

    public void setReputationStatus(Integer reputationStatus) {
        this.reputationStatus = reputationStatus;
    }

    public Integer getComplaintNum() {
        return complaintNum;
    }

    public void setComplaintNum(Integer complaintNum) {
        this.complaintNum = complaintNum;
    }

    public LocalDateTime getComplaintAt() {
        return complaintAt;
    }

    public void setComplaintAt(LocalDateTime complaintAt) {
        this.complaintAt = complaintAt;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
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

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public Integer getBlackStatus() {
        return blackStatus;
    }

    public void setBlackStatus(Integer blackStatus) {
        this.blackStatus = blackStatus;
    }

    public Integer getBusistatus() {
        return busistatus;
    }

    public void setBusistatus(Integer busistatus) {
        this.busistatus = busistatus;
    }

    public String getDrilicenseprint() {
        return drilicenseprint;
    }

    public void setDrilicenseprint(String drilicenseprint) {
        this.drilicenseprint = drilicenseprint;
    }
}