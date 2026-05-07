package com.ruoyi.chouqian.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 候选人类别对象 candi_cate
 * 
 * @author rena
 * @date 2025-09-17
 */
public class CandiCate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 类别 */
    @Excel(name = "类别")
    private String cate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 人数 */
    @Excel(name = "人数")
    private Long count;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCate(String cate) 
    {
        this.cate = cate;
    }

    public String getCate() 
    {
        return cate;
    }

    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    public void setCount(Long count) 
    {
        this.count = count;
    }

    public Long getCount() 
    {
        return count;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("cate", getCate())
            .append("remarks", getRemarks())
            .append("count", getCount())
            .toString();
    }
}
