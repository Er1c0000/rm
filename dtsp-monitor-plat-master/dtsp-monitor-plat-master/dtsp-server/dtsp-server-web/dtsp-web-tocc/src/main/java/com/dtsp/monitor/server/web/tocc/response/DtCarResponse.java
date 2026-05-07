package com.dtsp.monitor.server.web.tocc.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆信息对象 dt_car
 * 
 * @author sh
 * @date 2024-06-25
 */
@Data
public class DtCarResponse implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Integer id;

    /** 教练车编号	统一编号 */
    private String carnum;

    /** 培训机构编号统一编号 */
    private String inscode;

    /** 培训机构名称 */
    private String schoolName;

    /** 车架号 */
    private String franum;

    /** 发动机号 */
    private String engnum;

    /** 车辆牌号 */
    private String licnum;

    /** 车牌颜色	1:蓝色 2:黄色 3:黑色 4:白色 5:绿色 9:其他 */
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

    /** 生产厂家	如“上汽大众” */
    private String manufacture;

    /** 车辆品牌	如“桑塔纳” */
    private String brand;

    /** 车辆型号	如“普通桑塔纳”、“桑塔纳2000” */
    private String model;

    /** 培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    private String perdritype;

    /** 购买日期	YYYYMMDD */
    private String buydate;

    /** 车辆所属场地id */
    private String regionIds;

    /** 排序 */
    private Integer sort;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    private Integer syncStatus;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    private Integer checkStatus;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    private Integer sourceType;

    /** 车辆进出场地状态 0：未知 1：在围栏内 2：在围栏外 */
    private Integer isOut;

    /** 车辆位置信息；经纬度 lng,lat */
    private String location;

    /** 车辆留守状态 0:已使用 1:留守中 */
    private Integer isBehind;

    /** 综合评分 */
    private Integer commentScore;

    /** 评论数量 */
    private Integer commentNum;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    private Integer blackStatus;

    /** delstatus  0-正常   1.删除*/
    private Integer delstatus;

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

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

}
