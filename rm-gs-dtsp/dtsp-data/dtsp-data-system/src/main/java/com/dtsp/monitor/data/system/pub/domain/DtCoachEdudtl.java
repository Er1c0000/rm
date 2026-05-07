package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 教练员年度再教育明细对象 dt_coach_edudtl
 * 
 * @author sh
 * @date 2024-12-29
 */
@TableName("dt_coach_edudtl")
public class DtCoachEdudtl extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long eduid;

    /** 日志编号 */
    private String code;

    /** 视频资源名称 */
    @Excel(name = "视频资源名称")
    private String videoName;

    /** 视频总时长 */
    @Excel(name = "视频总时长")
    private Long videoLong;

    /** 学习时长(秒) */
    @Excel(name = "学习时长(秒)")
    private Long studyDuration;

    /** 开始学习时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始学习时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /** 结束学习时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束学习时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @TableField(exist = false)
    private List<Long> eduids;

    public List<Long> getEduids() {
        return eduids;
    }

    public void setEduids(List<Long> eduids) {
        this.eduids = eduids;
    }

    public void setEduid(Long eduid)
    {
        this.eduid = eduid;
    }

    public Long getEduid() 
    {
        return eduid;
    }
    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }
    public void setVideoName(String videoName) 
    {
        this.videoName = videoName;
    }

    public String getVideoName()
    {
        return videoName;
    }
    public void setVideoLong(Long videoLong) 
    {
        this.videoLong = videoLong;
    }

    public Long getVideoLong() 
    {
        return videoLong;
    }
    public void setStudyDuration(Long studyDuration) 
    {
        this.studyDuration = studyDuration;
    }

    public Long getStudyDuration() 
    {
        return studyDuration;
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
            .append("code", getCode())
            .append("videoName", getVideoName())
            .append("videoLong", getVideoLong())
            .append("studyDuration", getStudyDuration())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .toString();
    }
}
