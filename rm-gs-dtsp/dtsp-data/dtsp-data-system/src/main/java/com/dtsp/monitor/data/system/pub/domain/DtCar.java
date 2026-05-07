package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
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
@Data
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

    /** delstatus  0-正常   1.删除*/
    @Excel(name = "删除状态",readConverterExp = "0=正常,1=删除")
    private Integer deleted;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    @Excel(name = "拉黑状态",readConverterExp = "0=未拉黑,1=已拉黑")
    private Integer blackStatus;

//    /** delstatus  0-正常   1.删除*/
//    @Excel(name = "删除状态",readConverterExp = "0=正常,1=删除")
//    private Integer delstatus;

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
