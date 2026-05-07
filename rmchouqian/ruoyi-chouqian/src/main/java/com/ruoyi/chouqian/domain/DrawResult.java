package com.ruoyi.chouqian.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 抽签结果记录对象 draw_result
 * 
 * @author rena
 * @date 2025-09-17
 */
public class DrawResult extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    private String projectId;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 操作人ID */
    @Excel(name = "操作人ID")
    private Long userId;

    /** 抽签时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "抽签时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date drawTime;

    /** 是否补抽（0-否，1-是） */
    @Excel(name = "是否补抽", readConverterExp = "0=-否，1-是")
    private Long isSupplement;

    /** 删除标志（0-存在，1-删除）被补抽后标记为删除，当前轮次抽取忽略此人 */
    private Long delFlag;

    /** 抽中人数 */
    @Excel(name = "抽中人数")
    private Long drawCount;

    /** 抽中人员 */
    @Excel(name = "抽中人员")
    private String drawCandidate;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setProjectId(String projectId) 
    {
        this.projectId = projectId;
    }

    public String getProjectId() 
    {
        return projectId;
    }

    public void setProjectName(String projectName) 
    {
        this.projectName = projectName;
    }

    public String getProjectName() 
    {
        return projectName;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setDrawTime(Date drawTime) 
    {
        this.drawTime = drawTime;
    }

    public Date getDrawTime() 
    {
        return drawTime;
    }

    public void setIsSupplement(Long isSupplement) 
    {
        this.isSupplement = isSupplement;
    }

    public Long getIsSupplement() 
    {
        return isSupplement;
    }

    public void setDelFlag(Long delFlag) 
    {
        this.delFlag = delFlag;
    }

    public Long getDelFlag() 
    {
        return delFlag;
    }

    public void setDrawCount(Long drawCount) 
    {
        this.drawCount = drawCount;
    }

    public Long getDrawCount() 
    {
        return drawCount;
    }

    public void setDrawCandidate(String drawCandidate) 
    {
        this.drawCandidate = drawCandidate;
    }

    public String getDrawCandidate() 
    {
        return drawCandidate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("projectName", getProjectName())
            .append("userId", getUserId())
            .append("drawTime", getDrawTime())
            .append("isSupplement", getIsSupplement())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("delFlag", getDelFlag())
            .append("drawCount", getDrawCount())
            .append("drawCandidate", getDrawCandidate())
            .toString();
    }
}
