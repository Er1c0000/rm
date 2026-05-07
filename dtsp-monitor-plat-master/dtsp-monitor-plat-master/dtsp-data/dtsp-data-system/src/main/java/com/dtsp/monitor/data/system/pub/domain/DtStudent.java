package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 学员对象 dt_student
 *
 * @author sh
 * @date 2024-06-25
 */
@TableName("dt_student")
public class DtStudent extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    private Integer id;

    /**
     * 学员编号	统一编号
     */
    @Excel(name = "学员编号")
    private String stunum;

    /**
     * 培训机构编号	统一编号
     */
    @Excel(name = "培训机构编号")
    private String inscode;

    /**
     * 驾校名称
     */
    @Excel(name = "驾校名称")
    private String schoolName;

    /**
     * 证件类型	1:身份证 2:护照 3:军官证 4:驾驶证 5:其他 dict_card_type
     */
    @Excel(name = "证件类型",readConverterExp = "1=身份证,2=护照,3=军官证,4=驾驶证,5=其他")
    private Integer cardtype;

    /**
     * 证件号
     */
    @Excel(name = "证件号")
    private String idcard;

    /**
     * 国籍
     */
    @Excel(name = "国籍")
    private String nationality;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String studentName;

    /**
     * 性别	1:男性;2:女性 dict_sex
     */
    @Excel(name = "性别",readConverterExp = "1=男性,2=女性")
    private Integer sex;

    /**
     * 手机号码
     */
    @Excel(name = "手机号码")
    private String phone;

    /**
     * 联系地址
     */
    @Excel(name = "联系地址")
    private String address;

    /**
     * 照片文件ID	成功上传的学员头像照片文件ID
     */
    private String photo;

    /**
     * 准许文件照片文件ID
     */
    private String photo1;

    @TableField(exist = false)
    private String photourl;//照片文件地址
    /**
     * 指纹图片ID
     */
    private String fingerprint;

    /**
     * 业务类型	0:初领 1:增领 9:其他 dict_business_type
     */
    @Excel(name = "业务类型",readConverterExp = "0=初领,1=增领,9=其他")
    private Integer busitype;

    /**
     * 驾驶证号
     */
    @Excel(name = "驾驶证号")
    private String drilicnum;

    /**
     * 驾驶证初领日期	YYYYMMDD
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "驾驶证初领日期", width = 30, dateFormat = "yyyy-MM-dd")
    private String fstdrilicdate;

    /**
     * 原准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "原准驾车型")
    private String perdritype;

    /**
     * 培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "培训车型")
    private String traintype;

    /**
     * 报名时间	YYYYMMDD
     */
    @Excel(name = "报名时间")
    private String applydate;

    /**
     * 排序
     */
    @Excel(name = "排序")
    private Integer sort;

    /**
     * 总培训学时
     */
    @Excel(name = "总培训学时")
    private Integer totalStudyTime;

    /**
     * 当前已完成的培训学时
     */
    @Excel(name = "当前已完成的培训学时")
    private Integer nowStudyTime;

    /**
     * 总培训里程
     */
    @Excel(name = "总培训里程")
    private Integer totalStudyKm;

    /**
     * 当前已完成的培训里程
     */
    @Excel(name = "当前已完成的培训里程")
    private Integer nowStudyKm;

    /**
     * 报名金额
     */
    @Excel(name = "报名金额")
    private Integer applyFee;

    /**
     * 银行账户
     */
    @Excel(name = "银行账户")
    private String bankAccount;

    /**
     * 余额
     */
    @Excel(name = "余额")
    private BigDecimal balance;

    /**
     * 是否评价：0 未评价 1已评价
     */
    @Excel(name = "是否评价",readConverterExp = "0=未评价,1=已评价")
    private Integer isComment;

    /**
     * 学员类型：1-首次学车学员 2-其他驾校转学学员
     */
    @Excel(name = "学员类型",readConverterExp = "1=首次学车学员,2=其他驾校转学学员")
    private Integer type;

    /**
     * 学员状态：1-正在学习，2-正在申请退学，3-正在申请转学中，4-已退学，5-已结业
     */
    @Excel(name = "学员状态",readConverterExp = "1=正在学习,2=正在申请退学,3=正在申请转学中,4=已退学,5=已结业")
    private Integer status;

    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    /**
     * 学员来源：1-监管平台，2-计时平台
     */
    @Excel(name = "学员来源",readConverterExp = "1=监管平台,2=计时平台")
    private Integer sourcesType;

    /**
     * 删除时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deletedAt;

    @TableField(exist = false)
    private String[] ids;

    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    @TableField(exist = false)
    private String district;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @Override
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    @Override
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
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

    public List<Long> getSchoolids() {
        return schoolids;
    }

    public void setSchoolids(List<Long> schoolids) {
        this.schoolids = schoolids;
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

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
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

    public Integer getCardtype() {
        return cardtype;
    }

    public void setCardtype(Integer cardtype) {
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

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
    }

    public Integer getBusitype() {
        return busitype;
    }

    public void setBusitype(Integer busitype) {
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

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getTotalStudyTime() {
        return totalStudyTime;
    }

    public void setTotalStudyTime(Integer totalStudyTime) {
        this.totalStudyTime = totalStudyTime;
    }

    public Integer getNowStudyTime() {
        return nowStudyTime;
    }

    public void setNowStudyTime(Integer nowStudyTime) {
        this.nowStudyTime = nowStudyTime;
    }

    public Integer getTotalStudyKm() {
        return totalStudyKm;
    }

    public void setTotalStudyKm(Integer totalStudyKm) {
        this.totalStudyKm = totalStudyKm;
    }

    public Integer getNowStudyKm() {
        return nowStudyKm;
    }

    public void setNowStudyKm(Integer nowStudyKm) {
        this.nowStudyKm = nowStudyKm;
    }

    public Integer getApplyFee() {
        return applyFee;
    }

    public void setApplyFee(Integer applyFee) {
        this.applyFee = applyFee;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Integer getIsComment() {
        return isComment;
    }

    public void setIsComment(Integer isComment) {
        this.isComment = isComment;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(Integer syncStatus) {
        this.syncStatus = syncStatus;
    }

    public Integer getSourcesType() {
        return sourcesType;
    }

    public void setSourcesType(Integer sourcesType) {
        this.sourcesType = sourcesType;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("stunum", getStunum())
                .append("inscode", getInscode())
                .append("schoolName", getSchoolName())
                .append("cardtype", getCardtype())
                .append("idcard", getIdcard())
                .append("nationality", getNationality())
                .append("studentName", getStudentName())
                .append("sex", getSex())
                .append("phone", getPhone())
                .append("address", getAddress())
                .append("photo", getPhoto())
                .append("fingerprint", getFingerprint())
                .append("busitype", getBusitype())
                .append("drilicnum", getDrilicnum())
                .append("fstdrilicdate", getFstdrilicdate())
                .append("perdritype", getPerdritype())
                .append("traintype", getTraintype())
                .append("applydate", getApplydate())
                .append("sort", getSort())
                .append("totalStudyTime", getTotalStudyTime())
                .append("nowStudyTime", getNowStudyTime())
                .append("totalStudyKm", getTotalStudyKm())
                .append("nowStudyKm", getNowStudyKm())
                .append("applyFee", getApplyFee())
                .append("bankAccount", getBankAccount())
                .append("balance", getBalance())
                .append("isComment", getIsComment())
                .append("type", getType())
                .append("status", getStatus())
                .append("syncStatus", getSyncStatus())
                .append("sourcesType", getSourcesType())
                .append("deletedAt", getDeletedAt())
                .toString();
    }
}
