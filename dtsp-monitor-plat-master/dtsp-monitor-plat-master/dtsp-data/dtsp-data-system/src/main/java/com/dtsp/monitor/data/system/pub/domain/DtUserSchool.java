package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * 用户和培训机构关联 dt_user_school
 * 
 * @author sh
 */
@TableName("DT_USER_SCHOOL")
public class DtUserSchool
{
    /** 用户ID */
    @TableField("USER_ID")
    private Long userId;
    
    /** 角色ID */
    @TableField("SCHOOLID")
    private Long schoolid;

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getSchoolid() {
        return schoolid;
    }

    public void setSchoolid(Long schoolid) {
        this.schoolid = schoolid;
    }
}
