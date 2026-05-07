package com.dtsp.monitor.data.system.pub.domain;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 安全员对象 dt_security
 * 
 * @author sh
 * @date 2024-06-25
 */
@TableName("dt_security")
public class DtSecurity extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Integer id;

    /** 安全员编号	统一编号 */
    @Excel(name = "安全员编号")
    private String secunum;

    /** 培训机构编号 */
    @Excel(name = "机构编号")
    private String inscode;

    /** 驾校名称 */
    @Excel(name = "机构名称")
    private String schoolName;

    /** 姓名 */
    @Excel(name = "姓名")
    private String securityName;

    /** 性别	1:男性;2:女性 */
    @Excel(name = "性别",readConverterExp = "1=男性,2=女性")
    private Integer sex;

    private String sexvalue;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String idcard;

    /** 手机号码 */
    @Excel(name = "手机号码")
    private String mobile;

    /** 联系地址 */
    @Excel(name = "联系地址")
    private String address;

    /** 照片文件ID	成功上传的教练员头像文件ID */
    private String photo;

    @TableField(exist = false)
    private String photourl;//照片文件地址

    /** 指纹图片ID	成功上传的指纹图片ID */
    private String fingerprint;

    /** 驾驶证号 */
    @Excel(name = "驾驶证号")
    private String drilicence;

    /** 驾驶证初领日期	YYYYMMDD */
    @Excel(name = "驾驶证初领日期")
    private String fstdrilicdate;

    /** 准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "准驾车型")
    private String dripermitted;

    /** 准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "准教车型")
    private String teachpermitted;

    /** 供职状态	0:在职 1:离职 */
    @Excel(name = "供职状态",readConverterExp = "0=在职,1=离职")
    private Integer employstatus;

    private String employstatusvalue;

    /** 入职日期	YYYYMMDD */
    @Excel(name = "入职日期")
    private String hiredate;

    /** 离职日期	YYYYMMDD */
    @Excel(name = "离职日期")
    private String leavedate;

    /** 排序 */
    @Excel(name = "排序")
    private Integer sort;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    private String syncStatusvalue;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    private String checkStatusvalue;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    @Excel(name = "信息来源",readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    private String sourceTypevalue;

    /** delstatus  0-正常   1.删除*/
    @Excel(name = "删除状态",readConverterExp = "0=正常,1=删除")
    private Integer delstatus;

    private String delstatusvalue;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    @TableField(exist = false)
    private String[] ids;

    /** 管辖机构ID */
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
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

    public String getEmploystatusvalue() {
        return employstatusvalue;
    }

    public void setEmploystatusvalue(String employstatusvalue) {
        this.employstatusvalue = employstatusvalue;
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

    public String getDelstatusvalue() {
        return delstatusvalue;
    }

    public void setDelstatusvalue(String delstatusvalue) {
        this.delstatusvalue = delstatusvalue;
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

    public String getSecunum() {
        return secunum;
    }

    public void setSecunum(String secunum) {
        this.secunum = secunum;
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

    public String getSecurityName() {
        return securityName;
    }

    public void setSecurityName(String securityName) {
        this.securityName = securityName;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("secunum", getSecunum())
            .append("inscode", getInscode())
            .append("schoolName", getSchoolName())
            .append("securityName", getSecurityName())
            .append("sex", getSex())
            .append("idcard", getIdcard())
            .append("mobile", getMobile())
            .append("address", getAddress())
            .append("photo", getPhoto())
            .append("fingerprint", getFingerprint())
            .append("drilicence", getDrilicence())
            .append("fstdrilicdate", getFstdrilicdate())
            .append("dripermitted", getDripermitted())
            .append("teachpermitted", getTeachpermitted())
            .append("employstatus", getEmploystatus())
            .append("hiredate", getHiredate())
            .append("leavedate", getLeavedate())
            .append("sort", getSort())
            .append("syncStatus", getSyncStatus())
            .append("checkStatus", getCheckStatus())
            .append("sourceType", getSourceType())
            .append("deletedAt", getDeletedAt())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
