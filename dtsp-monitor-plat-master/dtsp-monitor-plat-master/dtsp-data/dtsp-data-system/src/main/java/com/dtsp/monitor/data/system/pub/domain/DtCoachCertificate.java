package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 教练员执教卡对象 dt_coach_certificate
 * 
 * @author sh
 * @date 2024-12-29
 */
@Data
@TableName("dt_coach_certificate")
public class DtCoachCertificate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 身份类型 */
    @Excel(name = "身份类型",readConverterExp = "1=身份证,2=护照,3=军官证,4=驾驶证,5=其他")
    private Long idtype;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String idcard;

    /** 证书编码 */
    @Excel(name = "证书编码")
    private String certificateCode;

    /** 证书编码二维码 */
    @Excel(name = "证书编码二维码")
    private String certificateQrCode;

    /** 培训机构名称 */
    @Excel(name = "培训机构名称")
    private String orgName;

    /** 申请类别，1=理论教练员 2=实操教练员 */
    @Excel(name = "申请类别",readConverterExp = "1=理论教练员,2=实操教练员")
    private String applyType;

    /** 教练员理论考试成绩是否合格，0 合格 1 不合格 */
    @Excel(name = "教练员理论考试成绩",readConverterExp = "0=合格,1=不合格")
    private String statusCt;

    /** 教练员实操考试成绩是否合格 0 合格1 不合格 */
    @Excel(name = "教练员实操考试成绩",readConverterExp = "0=合格,1=不合格")
    private String statusAr;

    /** 教练员模拟考试成绩是否合格 0 合格1 不合格 */
    @Excel(name = "教练员模拟考试成绩",readConverterExp = "0=合格,1=不合格")
    private String statusAll;

    /** 总成绩1=合格 2=不合格 */
    @Excel(name = "总成绩",readConverterExp = "0=合格,1=不合格")
    private String totalScore;

    /** 有效开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "有效开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /** 有效结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "有效结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /** 制证时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "制证时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime makeTime;

    /**
     * 报名日期
     */
    private LocalDateTime stuDate;
    /**
     * 考点
     */
    private LocalDateTime site;
    /**
     * 考试时间
     */
    private LocalDateTime examTime;
    /** 头像 */
    @TableField(exist = false)
    private String photourl;

    /** 教练名称 */
    @TableField(exist = false)
    private String coachName;

    /** 性别 */
    @TableField(exist = false)
    private String sex;

    /**
     * 是否参加考试
     */
    private String examType;

}
