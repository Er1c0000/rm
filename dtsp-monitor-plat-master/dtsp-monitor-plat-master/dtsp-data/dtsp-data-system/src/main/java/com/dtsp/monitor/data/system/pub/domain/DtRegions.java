package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 驾校教学区域对象 dt_regions
 *
 * @author sh
 * @date 2024-06-25
 */
@TableName("dt_regions")
public class DtRegions extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    private Integer id;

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
     * 教学区域编号	计时平台顺序编号
     */
    @Excel(name = "教学区域编号")
    private String seq;

    /**
     * 教学区域名称
     */
    @Excel(name = "教学区域名称")
    private String regionsName;

    /**
     * 场地图片
     */
    private String album;

    @TableField(exist = false)
    private String photourl;//照片文件地址
    /**
     * 教学区域地址
     */
    @Excel(name = "教学区域地址")
    private String address;

    /**
     * 教学区域面积	单位:m2
     */
    @Excel(name = "教学区域面积")
    private String area;

    /**
     * 教学区域类型	1：第二部分； 2：第三部分 dict_region_teach_type
     */
    @Excel(name = "教学区域类型",readConverterExp = "1=科目二,2=科目三")
    private Integer type;

    @TableField(exist = false)
    private String typevalue;

    /**
     * 培训车型	下列编码可多选，以英文逗号分隔 A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "培训车型")
    private String vehicletype;

    /**
     * 多边形坐标序列	经度1，纬度1；经度2，纬度2；经度3，纬度3； ……
     */
    @Excel(name = "多边形坐标序列")
    private String polygon;

    /**
     * 可容纳车辆数
     */
    @Excel(name = "可容纳车辆数")
    private String totalvehnum;

    /**
     * 已投放车辆数
     */
    @Excel(name = "已投放车辆数")
    private String curvehnum;

    /**
     * 类型：1主训练场  2分训场
     */
    @Excel(name = "类型",readConverterExp = "1=主训练场,2=分训场")
    private Integer siteType;

    @TableField(exist = false)
    private String siteTypevalue;

    /**
     * 排序
     */
    @Excel(name = "排序")
    private Integer sort;

    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    @TableField(exist = false)
    private String syncStatusvalue;

    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核
     */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    @TableField(exist = false)
    private String checkStatusvalue;

    /**
     * 信息来源 1:驾校,2:计时首次提交,3:计时
     */
    @Excel(name = "信息来源",readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    @TableField(exist = false)
    private String sourceTypevalue;

    /**
     * 评论数量
     */
    @Excel(name = "评论数量")
    private Integer commentNum;

    /**
     * 综合评分
     */
    @Excel(name = "综合评分")
    private Integer commentScore;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /**
     * delstatus  0-正常   1.删除
     */
    @Excel(name = "删除状态", readConverterExp = "0=正常,1=删除")
    private Integer delstatus;
    /**
     * 文件ID
     */
    @Excel(name = "文件ID")
    private String fileId;

    @TableField(exist = false)
    private String delstatusvalue;

    /** 管辖机构ID */
    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    @TableField(exist = false)
    private String district;

    /** 管辖机构名称 */
    @TableField(exist = false)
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
    private String regions;//坐标组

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

    public String getRegions() {
        return regions;
    }

    public void setRegions(String regions) {
        this.regions = regions;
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

    public String getTypevalue() {
        return typevalue;
    }

    public void setTypevalue(String typevalue) {
        this.typevalue = typevalue;
    }

    public String getSiteTypevalue() {
        return siteTypevalue;
    }

    public void setSiteTypevalue(String siteTypevalue) {
        this.siteTypevalue = siteTypevalue;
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

    @TableField(exist = false)
    private String[] ids;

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

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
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

    public String getSeq() {
        return seq;
    }

    public void setSeq(String seq) {
        this.seq = seq;
    }

    public String getRegionsName() {
        return regionsName;
    }

    public void setRegionsName(String regionsName) {
        this.regionsName = regionsName;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getVehicletype() {
        return vehicletype;
    }

    public void setVehicletype(String vehicletype) {
        this.vehicletype = vehicletype;
    }

    public String getPolygon() {
        return polygon;
    }

    public void setPolygon(String polygon) {
        this.polygon = polygon;
    }

    public String getTotalvehnum() {
        return totalvehnum;
    }

    public void setTotalvehnum(String totalvehnum) {
        this.totalvehnum = totalvehnum;
    }

    public String getCurvehnum() {
        return curvehnum;
    }

    public void setCurvehnum(String curvehnum) {
        this.curvehnum = curvehnum;
    }

    public Integer getSiteType() {
        return siteType;
    }

    public void setSiteType(Integer siteType) {
        this.siteType = siteType;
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

    public Integer getCommentNum() {
        return commentNum;
    }

    public void setCommentNum(Integer commentNum) {
        this.commentNum = commentNum;
    }

    public Integer getCommentScore() {
        return commentScore;
    }

    public void setCommentScore(Integer commentScore) {
        this.commentScore = commentScore;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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
                .append("inscode", getInscode())
                .append("schoolName", getSchoolName())
                .append("seq", getSeq())
                .append("regionsName", getRegionsName())
                .append("album", getAlbum())
                .append("address", getAddress())
                .append("area", getArea())
                .append("type", getType())
                .append("vehicletype", getVehicletype())
                .append("polygon", getPolygon())
                .append("totalvehnum", getTotalvehnum())
                .append("curvehnum", getCurvehnum())
                .append("siteType", getSiteType())
                .append("sort", getSort())
                .append("syncStatus", getSyncStatus())
                .append("checkStatus", getCheckStatus())
                .append("sourceType", getSourceType())
                .append("commentNum", getCommentNum())
                .append("commentScore", getCommentScore())
                .append("deletedAt", getDeletedAt())
                .toString();
    }
}


