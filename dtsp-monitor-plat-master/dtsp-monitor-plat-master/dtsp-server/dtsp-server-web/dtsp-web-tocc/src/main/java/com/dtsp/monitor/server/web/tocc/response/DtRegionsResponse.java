package com.dtsp.monitor.server.web.tocc.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 驾校教学区域对象 dt_regions
 *
 * @author sh
 * @date 2024-06-25
 */
@Data
public class DtRegionsResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    private Integer id;

    /**
     * 培训机构编号	统一编号
     */
    private String inscode;

    /**
     * 驾校名称
     */
    private String schoolName;

    /**
     * 教学区域编号	计时平台顺序编号
     */
    private String seq;

    /**
     * 教学区域名称
     */
    private String regionsName;

    /**
     * 场地图片
     */
    private String album;

    /**
     * 教学区域地址
     */
    private String address;

    /**
     * 教学区域面积	单位:m2
     */
    private String area;

    /**
     * 教学区域类型	1：第二部分； 2：第三部分 dict_region_teach_type
     */
    private Integer type;


    /**
     * 培训车型	下列编码可多选，以英文逗号分隔 A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String vehicletype;

    /**
     * 多边形坐标序列	经度1，纬度1；经度2，纬度2；经度3，纬度3； ……
     */
    private String polygon;

    /**
     * 可容纳车辆数
     */
    private String totalvehnum;

    /**
     * 已投放车辆数
     */
    private String curvehnum;

    /**
     * 类型：1主训练场  2分训场
     */
    private Integer siteType;


    /**
     * 排序
     */
    private Integer sort;

    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    private Integer syncStatus;


    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核
     */
    private Integer checkStatus;

    /**
     * 信息来源 1:驾校,2:计时首次提交,3:计时
     */
    private Integer sourceType;

    /**
     * 评论数量
     */
    private Integer commentNum;

    /**
     * 综合评分
     */
    private Integer commentScore;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /**
     * delstatus  0-正常   1.删除
     */
    private Integer delstatus;
    /**
     * 文件ID
     */
    private String fileId;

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


