package com.dtsp.monitor.base.common.exception.user;

/**
 * 用户不存在异常类
 * 
 * @author sh
 */
public class UserNotExistsException extends UserException
{
    private static final long serialVersionUID = 1L;

    public UserNotExistsException()
    {
        super("user.not.exists", null);
    }
}
