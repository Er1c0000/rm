package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 角色和部门关联 sys_role_dept
 * 
 * @author sh
 */
@Data
@TableName("SYS_ROLE_AREA")
public class SysRoleArea
{
    /** 角色ID */
    @TableField("AREACODE")
    private Long areaId;
    @TableField("ROLE_ID")
    private Long roleId;

}
