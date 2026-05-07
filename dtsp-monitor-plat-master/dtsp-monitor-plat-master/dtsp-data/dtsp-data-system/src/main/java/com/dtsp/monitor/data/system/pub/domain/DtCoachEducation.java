package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.time.LocalDateTime;

/**
 * 教练员年度再教育汇总对象 dt_coach_education
 * 
 * @author sh
 * @date 2024-12-29
 */
@TableName("dt_coach_education")
public class DtCoachEducation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 再教育序号 */
    @TableId(type = IdType.AUTO)
    private Long eduid;

    /** 身份类型 */
    @Excel(name = "身份类型",readConverterExp = "1=身份证,2=护照,3=军官证,4=其他")
    private Long idtype;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String idcard;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 所属驾校id，与sh_drive表一致，是否可以考虑不要？ */
    @Excel(name = "所属驾校id，与sh_drive表一致，是否可以考虑不要？")
    private Long driveId;

    /** 再教育年度，如：2024，从接口中开始学习时间取年份保存 */
    @Excel(name = "再教育年度")
    private String eduyear;

    /** 课件编号 */
    @Excel(name = "课件编号")
    private String tbCode;

    /** 课件名称 */
    @Excel(name = "课件名称")
    private String tbName;

    /** 课件类型,1=从业资格证 2=岗前教育 3=安全教育 4=继续教育 5=违规教育 6=专项培训 */
    @Excel(name = "课件类型",readConverterExp = "1=从业资格证,2=岗前教育,3=安全教育,4=继续教育,5=违规教育,6=专项培训")
    private Long businessType;

    /** 课件时长 */
    @Excel(name = "课件时长")
    private Long tbDuration;

    /** 学习时长 */
    @Excel(name = "学习时长")
    private Long studyDuration;

    /** 线下培训时长 */
    @Excel(name = "线下培训时长")
    private Long offlineDuration;

    /** 是否完成培训：1=未完成 2=已完成 */
    @Excel(name = "是否完成培训",readConverterExp = "1=未完成,2=已完成")
    private Long isFinish;

    /** 开始学习时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始学习时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /** 结束学习时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束学习时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    public void setEduid(Long eduid) 
    {
        this.eduid = eduid;
    }

    public Long getEduid() 
    {
        return eduid;
    }
    public void setIdtype(Long idtype) 
    {
        this.idtype = idtype;
    }

    public Long getIdtype() 
    {
        return idtype;
    }
    public void setIdcard(String idcard) 
    {
        this.idcard = idcard;
    }

    public String getIdcard() 
    {
        return idcard;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setDriveId(Long driveId) 
    {
        this.driveId = driveId;
    }

    public Long getDriveId() 
    {
        return driveId;
    }
    public void setEduyear(String eduyear) 
    {
        this.eduyear = eduyear;
    }

    public String getEduyear() 
    {
        return eduyear;
    }
    public void setTbCode(String tbCode) 
    {
        this.tbCode = tbCode;
    }

    public String getTbCode() 
    {
        return tbCode;
    }
    public void setTbName(String tbName) 
    {
        this.tbName = tbName;
    }

    public String getTbName() 
    {
        return tbName;
    }
    public void setBusinessType(Long businessType) 
    {
        this.businessType = businessType;
    }

    public Long getBusinessType() 
    {
        return businessType;
    }
    public void setTbDuration(Long tbDuration) 
    {
        this.tbDuration = tbDuration;
    }

    public Long getTbDuration() 
    {
        return tbDuration;
    }
    public void setStudyDuration(Long studyDuration) 
    {
        this.studyDuration = studyDuration;
    }

    public Long getStudyDuration() 
    {
        return studyDuration;
    }
    public void setOfflineDuration(Long offlineDuration) 
    {
        this.offlineDuration = offlineDuration;
    }

    public Long getOfflineDuration() 
    {
        return offlineDuration;
    }
    public void setIsFinish(Long isFinish) 
    {
        this.isFinish = isFinish;
    }

    public Long getIsFinish() 
    {
        return isFinish;
    }
    public void setStartTime(LocalDateTime startTime)
    {
        this.startTime = startTime;
    }

    public LocalDateTime getStartTime()
    {
        return startTime;
    }
    public void setEndTime(LocalDateTime endTime)
    {
        this.endTime = endTime;
    }

    public LocalDateTime getEndTime()
    {
        return endTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("eduid", getEduid())
            .append("idtype", getIdtype())
            .append("idcard", getIdcard())
            .append("name", getName())
            .append("driveId", getDriveId())
            .append("eduyear", getEduyear())
            .append("tbCode", getTbCode())
            .append("tbName", getTbName())
            .append("businessType", getBusinessType())
            .append("tbDuration", getTbDuration())
            .append("studyDuration", getStudyDuration())
            .append("offlineDuration", getOfflineDuration())
            .append("isFinish", getIsFinish())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("updateTime", getUpdateTime())
            .append("createTime", getCreateTime())
            .toString();
    }
}
