package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 用户和管辖机构关联 dt_user_jurisdiction
 * 
 * @author sh
 */
@TableName("DT_USER_JURISDICTION")
public class DtUserJurisdiction
{
    /** 用户ID */
    @TableField("USER_ID")
    private Long userId;
    
    /** 角色ID */
    @TableField("JURID")
    private Long jurid;

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getJurid() {
        return jurid;
    }

    public void setJurid(Long jurid) {
        this.jurid = jurid;
    }
}
