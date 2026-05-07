package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.dtsp.monitor.base.common.core.domain.TreeEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 城市代码对象 dt_city
 * 
 * @author sh
 * @date 2024-06-25
 */
@TableName("dt_city")
public class DtCity extends TreeEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 地区编码 */
    @Excel(name = "地区编码")
    private String code;

    /** 地区名称 */
    @Excel(name = "地区名称")
    private String name;

    /** 所属上级地区code */
    @Excel(name = "所属上级地区code")
    private String parentCode;

    /** 首字母 */
    @Excel(name = "首字母")
    private String letter;

    /** 区域等级，1-省级  2-市  3-区县  4-镇*/
    @Excel(name = "区域等级")
    private Long citylevel;

    /** 是否有子节点（0无 1有） */
    @TableField(exist = false)
    private Integer isTreeLeaf = 1;

    public Integer getIsTreeLeaf() {
        return isTreeLeaf;
    }

    public void setIsTreeLeaf(Integer isTreeLeaf) {
        this.isTreeLeaf = isTreeLeaf;
    }

    public Long getCitylevel() {
        return citylevel;
    }

    public void setCitylevel(Long citylevel) {
        this.citylevel = citylevel;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setParentCode(String parentCode) 
    {
        this.parentCode = parentCode;
    }

    public String getParentCode() 
    {
        return parentCode;
    }
    public void setLetter(String letter) 
    {
        this.letter = letter;
    }

    public String getLetter() 
    {
        return letter;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("parentCode", getParentCode())
            .append("letter", getLetter())
            .toString();
    }
}
