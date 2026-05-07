package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * 车辆信息对象 dt_car
 * 
 * @author sh
 * @date 2024-06-25
 */
@TableName("dt_car")
public class DtCar extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    @TableId(value = "id")
    private Integer id;

    /** 教练车编号	统一编号 */
    @Excel(name = "教练车编号")
    private String carnum;

    /** 培训机构编号统一编号 */
    @Excel(name = "机构编号")
    private String inscode;

    /** 培训机构名称 */
    @Excel(name = "机构名称")
    private String schoolName;

    /** 车架号 */
    @Excel(name = "车架号")
    private String franum;

    /** 发动机号 */
    @Excel(name = "发动机号")
    private String engnum;

    /** 车辆牌号 */
    @Excel(name = "车辆牌号")
    private String licnum;

    /** 车牌颜色	1:蓝色 2:黄色 3:黑色 4:白色 5:绿色 9:其他 */
    @Excel(name = "车牌颜色",readConverterExp = "1=蓝色,2=黄色,3=黑色,4=白色,5=绿色,9=其他")
    private Integer platecolor;

    /** 照片文件ID	成功上传的教练车照片文件ID */
    private String photo;

    /**
     * 转入转出证明照片文件ID
     */
    private String photo1;

    /**
     * 转入转出证明照片文件ID
     */
    private String photo2;

    /**
     * 转入转出证明照片文件ID
     */
    private String photo3;
    /**
     * 行驶证文件照片文件ID
     */
    private String drilicenseprint;

    @TableField(exist = false)
    private String photourl;//照片文件地址

    /** 生产厂家	如“上汽大众” */
    @Excel(name = "生产厂家")
    private String manufacture;

    /** 车辆品牌	如“桑塔纳” */
    @Excel(name = "车辆品牌")
    private String brand;

    /** 车辆型号	如“普通桑塔纳”、“桑塔纳2000” */
    @Excel(name = "车辆型号")
    private String model;

    /** 培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "培训车型")
    private String perdritype;

    /** 购买日期	YYYYMMDD */
    @Excel(name = "购买日期")
    private String buydate;

    /** 车辆所属场地id */
    @Excel(name = "车辆所属场地")
    private String regionIds;

    /** 排序 */
    @Excel(name = "排序")
    private Integer sort;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    @Excel(name = "信息来源",readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    /** 车辆进出场地状态 0：未知 1：在围栏内 2：在围栏外 */
    @Excel(name = "车辆进出场地状态",readConverterExp = "0=未知,1=在围栏内,2=在围栏外")
    private Integer isOut;

    /** 车辆位置信息；经纬度 lng,lat */
    @Excel(name = "车辆位置信息")
    private String location;

    /** 车辆留守状态 0:已使用 1:留守中 */
    @Excel(name = "车辆留守状态",readConverterExp = "0=已使用,1=留守中")
    private Integer isBehind;

    /** 综合评分 */
    @Excel(name = "综合评分")
    private Integer commentScore;

    /** 评论数量 */
    @Excel(name = "评论数量")
    private Integer commentNum;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    @Excel(name = "拉黑状态",readConverterExp = "0=未拉黑,1=已拉黑")
    private Integer blackStatus;

    /** delstatus  0-正常   1.删除*/
    @Excel(name = "删除状态",readConverterExp = "0=正常,1=删除")
    private Integer delstatus;

    @Excel(name = "培训状态",readConverterExp = "1=正常,2=停训")
    private Integer busistatus;

    /**
     * 车辆状态：1-正常，0-报废
     */
    private Integer carStatus;
    /**
     * 最后在线时间
     */
    private LocalDateTime onlineTime;
    /**
     * 培训在线时间
     */
    private LocalDateTime pxOnlineTime;

    @TableField(exist = false)
    private String[] ids;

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

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @Excel(name = "注册时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registtime;

    @Excel(name = "报废时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime overtime;

    @Excel(name = "车辆类型",readConverterExp = "1=燃油车,2=柴油车,3=新能源车")
    private String cartype;


    public LocalDateTime getRegisttime() {
        return registtime;
    }

    public void setRegisttime(LocalDateTime registtime) {
        this.registtime = registtime;
    }

    public LocalDateTime getOvertime() {
        return overtime;
    }

    public void setOvertime(LocalDateTime overtime) {
        this.overtime = overtime;
    }

    public String getCartype() {
        return cartype;
    }

    public void setCartype(String cartype) {
        this.cartype = cartype;
    }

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

    public LocalDateTime getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(LocalDateTime checkTime) {
        this.checkTime = checkTime;
    }

    public LocalDateTime getPxOnlineTime() {
        return pxOnlineTime;
    }

    public void setPxOnlineTime(LocalDateTime pxOnlineTime) {
        this.pxOnlineTime = pxOnlineTime;
    }

    public LocalDateTime getOnlineTime() {
        return onlineTime;
    }

    public void setOnlineTime(LocalDateTime onlineTime) {
        this.onlineTime = onlineTime;
    }

    public Integer getCarStatus() {
        return carStatus;
    }

    public void setCarStatus(Integer carStatus) {
        this.carStatus = carStatus;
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

    public String getCarnum() {
        return carnum;
    }

    public void setCarnum(String carnum) {
        this.carnum = carnum;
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

    public String getFranum() {
        return franum;
    }

    public void setFranum(String franum) {
        this.franum = franum;
    }

    public String getEngnum() {
        return engnum;
    }

    public void setEngnum(String engnum) {
        this.engnum = engnum;
    }

    public String getLicnum() {
        return licnum;
    }

    public void setLicnum(String licnum) {
        this.licnum = licnum;
    }

    public Integer getPlatecolor() {
        return platecolor;
    }

    public void setPlatecolor(Integer platecolor) {
        this.platecolor = platecolor;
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

    public String getDrilicenseprint() {
        return drilicenseprint;
    }

    public void setDrilicenseprint(String drilicenseprint) {
        this.drilicenseprint = drilicenseprint;
    }

    public String getManufacture() {
        return manufacture;
    }

    public void setManufacture(String manufacture) {
        this.manufacture = manufacture;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getPerdritype() {
        return perdritype;
    }

    public void setPerdritype(String perdritype) {
        this.perdritype = perdritype;
    }

    public String getBuydate() {
        return buydate;
    }

    public void setBuydate(String buydate) {
        this.buydate = buydate;
    }

    public String getRegionIds() {
        return regionIds;
    }

    public void setRegionIds(String regionIds) {
        this.regionIds = regionIds;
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

    public Integer getIsOut() {
        return isOut;
    }

    public void setIsOut(Integer isOut) {
        this.isOut = isOut;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getIsBehind() {
        return isBehind;
    }

    public void setIsBehind(Integer isBehind) {
        this.isBehind = isBehind;
    }

    public Integer getCommentScore() {
        return commentScore;
    }

    public void setCommentScore(Integer commentScore) {
        this.commentScore = commentScore;
    }

    public Integer getCommentNum() {
        return commentNum;
    }

    public void setCommentNum(Integer commentNum) {
        this.commentNum = commentNum;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("carnum", getCarnum())
            .append("inscode", getInscode())
            .append("schoolName", getSchoolName())
            .append("franum", getFranum())
            .append("engnum", getEngnum())
            .append("licnum", getLicnum())
            .append("platecolor", getPlatecolor())
            .append("photo", getPhoto())
            .append("manufacture", getManufacture())
            .append("brand", getBrand())
            .append("model", getModel())
            .append("perdritype", getPerdritype())
            .append("buydate", getBuydate())
            .append("regionIds", getRegionIds())
            .append("sort", getSort())
            .append("syncStatus", getSyncStatus())
            .append("checkStatus", getCheckStatus())
            .append("sourceType", getSourceType())
            .append("isOut", getIsOut())
            .append("location", getLocation())
            .append("isBehind", getIsBehind())
            .append("commentScore", getCommentScore())
            .append("commentNum", getCommentNum())
            .append("deletedAt", getDeletedAt())
            .append("blackStatus", getBlackStatus())
            .toString();
    }
}
