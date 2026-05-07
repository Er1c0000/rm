package com.dtsp.monitor.data.system.pub.domain;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.dtsp.monitor.base.common.core.domain.TreeEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 业务申请流水对象 dt_checkrec
 * 
 * @author sh
 * @date 2024-09-18
 */
public class DtCheckrec extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 申请号 */
    private Long applyId;

    @Excel(name = "管辖机构")
    private String jurname;

    @Excel(name = "驾校名称")
    private String schoolname;

    @Excel(name = "证件号")
    private String idcard;

    @Excel(name = "姓名")
    private String studentName;

    @Excel(name = "头像")
    private String avatar;

    @Excel(name = "培训车型")
    private String traintype;

    /** 报名流水号BM+日期+随机数 */
    private String enrollId;

    /** 业务单号-划拨单号或结算单号 */
    @Excel(name = "业务单号")
    private String busiId;

    /** 交易类型，和数据字典一致 */
    @Excel(name = "业务类型",readConverterExp = "1=手工划拨,2=手工结算,3=非托管申请,4=退学申请,5=转学,6=手工结业,7=变更车型")
    private Long transtype;

    /** 申请时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime applyDatetime;

    /** 申请人ID */
    private Long applyUserId;

    /** 申请人名称 */
    @Excel(name = "申请人名称")
    private String applyUserName;

    /** 申请原因描述 */
    @Excel(name = "申请原因描述")
    private String applyDesc;

    /** 状态 1-等待审核 2-审核通过  3-审核不通过 */
    @Excel(name = "状态",readConverterExp = "1=等待审核,2=审核通过,3=审核不通过")
    private Long status;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime chkDatetime;

    /** 审核人ID */
    private Long chkUserId;

    /** 审核人名称 */
    @Excel(name = "审核人名称")
    private String chkUserName;

    /** 审核意见 */
    @Excel(name = "审核意见")
    private String chkDesc;

    /** 照片，支持多张，逗号分隔 */
    private String pic;

    /** 备用1 */
    @Excel(name = "备用1")
    private String memo1;

    @TableField(exist = false)
    private String memo1View;

    /** 备用2 */
    @Excel(name = "备用2")
    private String memo2;

    @TableField(exist = false)
    private String memo2View;
    /** 备用3 */
    @Excel(name = "备用3")
    private String memo3;

    @TableField(exist = false)
    private String memo3View;
    /** 备用4 */
    @Excel(name = "备用4")
    private String memo4;

    @TableField(exist = false)
    private String memo4View;

    /** 备用5 */
    @Excel(name = "备用5")
    private String memo5;

    @TableField(exist = false)
    private String memo5View;

    /** 审核类型 1=业务类,2=驾校信息类,3=驾校课程类 */
    @Excel(name = "审核类型",readConverterExp = "1=业务类,2=驾校信息类,3=驾校课程类")
    private String checktype;

    /** 驾校序号 */
    private Long driveId;

    /** 照片2，支持多张，逗号分隔 */
    private String pic2;

    @TableField(exist = false)
    private String startApplyTime;

    @TableField(exist = false)
    private String endApplyTime;

    @TableField(exist = false)
    private String startCheckTime;

    @TableField(exist = false)
    private String endCheckTime;

    @TableField(exist = false)
    private String picurl;

    @TableField(exist = false)
    private String pic2url;

    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    @TableField(exist = false)
    private String district;

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getMemo1View() {
        return memo1View;
    }

    public void setMemo1View(String memo1View) {
        this.memo1View = memo1View;
    }

    public String getMemo2View() {
        return memo2View;
    }

    public void setMemo2View(String memo2View) {
        this.memo2View = memo2View;
    }

    public String getMemo3View() {
        return memo3View;
    }

    public void setMemo3View(String memo3View) {
        this.memo3View = memo3View;
    }

    public String getMemo4View() {
        return memo4View;
    }

    public void setMemo4View(String memo4View) {
        this.memo4View = memo4View;
    }

    public String getMemo5View() {
        return memo5View;
    }

    public void setMemo5View(String memo5View) {
        this.memo5View = memo5View;
    }

    public List<Long> getSchoolids() {
        return schoolids;
    }

    public void setSchoolids(List<Long> schoolids) {
        this.schoolids = schoolids;
    }

    public List<Long> getJurids() {
        return jurids;
    }

    public void setJurids(List<Long> jurids) {
        this.jurids = jurids;
    }

    public Long getJurid() {
        return jurid;
    }

    public void setJurid(Long jurid) {
        this.jurid = jurid;
    }

    public String getJurname() {
        return jurname;
    }

    public void setJurname(String jurname) {
        this.jurname = jurname;
    }

    public String getSchoolname() {
        return schoolname;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getTraintype() {
        return traintype;
    }

    public void setTraintype(String traintype) {
        this.traintype = traintype;
    }

    public String getPicurl() {
        return picurl;
    }

    public void setPicurl(String picurl) {
        this.picurl = picurl;
    }

    public String getPic2url() {
        return pic2url;
    }

    public void setPic2url(String pic2url) {
        this.pic2url = pic2url;
    }

    public String getStartApplyTime() {
        return startApplyTime;
    }

    public void setStartApplyTime(String startApplyTime) {
        this.startApplyTime = startApplyTime;
    }

    public String getEndApplyTime() {
        return endApplyTime;
    }

    public void setEndApplyTime(String endApplyTime) {
        this.endApplyTime = endApplyTime;
    }

    public String getStartCheckTime() {
        return startCheckTime;
    }

    public void setStartCheckTime(String startCheckTime) {
        this.startCheckTime = startCheckTime;
    }

    public String getEndCheckTime() {
        return endCheckTime;
    }

    public void setEndCheckTime(String endCheckTime) {
        this.endCheckTime = endCheckTime;
    }

    public void setApplyId(Long applyId)
    {
        this.applyId = applyId;
    }

    public Long getApplyId() 
    {
        return applyId;
    }
    public void setEnrollId(String enrollId) 
    {
        this.enrollId = enrollId;
    }

    public String getEnrollId() 
    {
        return enrollId;
    }
    public void setBusiId(String busiId) 
    {
        this.busiId = busiId;
    }

    public String getBusiId() 
    {
        return busiId;
    }
    public void setTranstype(Long transtype) 
    {
        this.transtype = transtype;
    }

    public Long getTranstype() 
    {
        return transtype;
    }

    public void setApplyUserId(Long applyUserId) 
    {
        this.applyUserId = applyUserId;
    }

    public Long getApplyUserId() 
    {
        return applyUserId;
    }
    public void setApplyUserName(String applyUserName) 
    {
        this.applyUserName = applyUserName;
    }

    public String getApplyUserName() 
    {
        return applyUserName;
    }
    public void setApplyDesc(String applyDesc) 
    {
        this.applyDesc = applyDesc;
    }

    public String getApplyDesc() 
    {
        return applyDesc;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }
    public void setChkUserId(Long chkUserId)
    {
        this.chkUserId = chkUserId;
    }

    public Long getChkUserId() 
    {
        return chkUserId;
    }
    public void setChkUserName(String chkUserName) 
    {
        this.chkUserName = chkUserName;
    }

    public String getChkUserName() 
    {
        return chkUserName;
    }
    public void setChkDesc(String chkDesc) 
    {
        this.chkDesc = chkDesc;
    }

    public String getChkDesc() 
    {
        return chkDesc;
    }
    public void setPic(String pic) 
    {
        this.pic = pic;
    }

    public String getPic() 
    {
        return pic;
    }
    public void setMemo1(String memo1) 
    {
        this.memo1 = memo1;
    }

    public String getMemo1() 
    {
        return memo1;
    }
    public void setMemo2(String memo2) 
    {
        this.memo2 = memo2;
    }

    public String getMemo2() 
    {
        return memo2;
    }
    public void setMemo3(String memo3) 
    {
        this.memo3 = memo3;
    }

    public String getMemo3() 
    {
        return memo3;
    }
    public void setMemo4(String memo4) 
    {
        this.memo4 = memo4;
    }

    public String getMemo4() 
    {
        return memo4;
    }
    public void setMemo5(String memo5) 
    {
        this.memo5 = memo5;
    }

    public String getMemo5() 
    {
        return memo5;
    }
    public void setChecktype(String checktype) 
    {
        this.checktype = checktype;
    }

    public String getChecktype() 
    {
        return checktype;
    }
    public void setDriveId(Long driveId) 
    {
        this.driveId = driveId;
    }

    public Long getDriveId() 
    {
        return driveId;
    }
    public void setPic2(String pic2) 
    {
        this.pic2 = pic2;
    }

    public String getPic2() 
    {
        return pic2;
    }

    public LocalDateTime getApplyDatetime() {
        return applyDatetime;
    }

    public void setApplyDatetime(LocalDateTime applyDatetime) {
        this.applyDatetime = applyDatetime;
    }

    public LocalDateTime getChkDatetime() {
        return chkDatetime;
    }

    public void setChkDatetime(LocalDateTime chkDatetime) {
        this.chkDatetime = chkDatetime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("applyId", getApplyId())
            .append("enrollId", getEnrollId())
            .append("busiId", getBusiId())
            .append("transtype", getTranstype())
            .append("applyDatetime", getApplyDatetime())
            .append("applyUserId", getApplyUserId())
            .append("applyUserName", getApplyUserName())
            .append("applyDesc", getApplyDesc())
            .append("status", getStatus())
            .append("chkDatetime", getChkDatetime())
            .append("chkUserId", getChkUserId())
            .append("chkUserName", getChkUserName())
            .append("chkDesc", getChkDesc())
            .append("pic", getPic())
            .append("memo1", getMemo1())
            .append("memo2", getMemo2())
            .append("memo3", getMemo3())
            .append("memo4", getMemo4())
            .append("memo5", getMemo5())
            .append("remark", getRemark())
            .append("checktype", getChecktype())
            .append("driveId", getDriveId())
            .append("pic2", getPic2())
            .toString();
    }
}
