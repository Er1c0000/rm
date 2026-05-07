package com.dtsp.monitor.base.common.exception.user;

/**
 * 角色锁定异常类
 * 
 * @author sh
 */
public class RoleBlockedException extends UserException
{
    private static final long serialVersionUID = 1L;

    public RoleBlockedException()
    {
        super("role.blocked", null);
    }
}
