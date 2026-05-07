package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 平台登录记录对象 dt_tcp_plat_logins
 * 
 * @author sh
 * @date 2024-07-23
 */
@TableName("dt_tcp_plat_logins")
public class DtTcpPlatLogins extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 平台编号 */
    @Excel(name = "平台编号")
    private String platNum;

    /** 类型：1登录 2退出 */
    @Excel(name = "类型：1登录 2退出")
    private Long type;

    /** 错误码：0：成功；
1：IP地址不正确；
2：接入码不正确；
3：该平台没有注册；
4：密码错误；
5：资源紧张，稍后再连接（已经占用）；
9：其他。 */
    @Excel(name = "错误码", readConverterExp = "已经占用")
    private Long errorCode;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deletedAt;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPlatNum(String platNum) 
    {
        this.platNum = platNum;
    }

    public String getPlatNum() 
    {
        return platNum;
    }
    public void setType(Long type) 
    {
        this.type = type;
    }

    public Long getType() 
    {
        return type;
    }
    public void setErrorCode(Long errorCode) 
    {
        this.errorCode = errorCode;
    }

    public Long getErrorCode() 
    {
        return errorCode;
    }
    public void setDeletedAt(Date deletedAt) 
    {
        this.deletedAt = deletedAt;
    }

    public Date getDeletedAt() 
    {
        return deletedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("platNum", getPlatNum())
            .append("type", getType())
            .append("errorCode", getErrorCode())
            .append("deletedAt", getDeletedAt())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
