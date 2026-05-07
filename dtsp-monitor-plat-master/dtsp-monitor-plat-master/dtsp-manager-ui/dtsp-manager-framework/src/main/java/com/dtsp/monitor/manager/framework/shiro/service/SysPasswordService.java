package com.dtsp.monitor.manager.framework.shiro.service;

import com.dtsp.monitor.base.common.constant.Constants;
import com.dtsp.monitor.base.common.constant.ShiroConstants;
import com.dtsp.monitor.base.common.core.domain.entity.SysUser;
import com.dtsp.monitor.base.common.exception.user.UserPasswordNotMatchException;
import com.dtsp.monitor.base.common.exception.user.UserPasswordRetryLimitExceedException;
import com.dtsp.monitor.base.common.utils.MessageUtils;
import com.dtsp.monitor.manager.framework.manager.AsyncManager;
import com.dtsp.monitor.manager.framework.manager.factory.AsyncFactory;
import org.apache.shiro.cache.Cache;
import org.apache.shiro.cache.CacheManager;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 登录密码方法
 * 
 * @author sh
 */
@Component
public class SysPasswordService
{
    @Autowired
    private CacheManager cacheManager;

    private Cache<String, AtomicInteger> loginRecordCache;

    @Value(value = "${user.password.maxRetryCount}")
    private String maxRetryCount;

    @PostConstruct
    public void init()
    {
        loginRecordCache = cacheManager.getCache(ShiroConstants.LOGINRECORDCACHE);
    }

    public void validate(SysUser user, String password, boolean bool)
    {
        String loginName = user.getLoginName();

        AtomicInteger retryCount = loginRecordCache.get(loginName);

        if (retryCount == null)
        {
            retryCount = new AtomicInteger(0);
            loginRecordCache.put(loginName, retryCount);
        }
        if (retryCount.incrementAndGet() > Integer.valueOf(maxRetryCount).intValue())
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(loginName, Constants.LOGIN_FAIL, MessageUtils.message("user.password.retry.limit.exceed", maxRetryCount)));
            throw new UserPasswordRetryLimitExceedException(Integer.valueOf(maxRetryCount).intValue());
        }

        if (!matches(user, password, bool))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(loginName, Constants.LOGIN_FAIL, MessageUtils.message("user.password.retry.limit.count", retryCount)));
            loginRecordCache.put(loginName, retryCount);
            throw new UserPasswordNotMatchException();
        }
        else
        {
            clearLoginRecordCache(loginName);
        }
    }
    public boolean matches(SysUser user, String newPassword)
    {
        return matches(user, newPassword, true);

    }


    public boolean matches(SysUser user, String newPassword, boolean bool)
    {
        if(bool){
            return user.getPassword().equals(encryptPassword(user.getLoginName(), newPassword, user.getSalt()));
        }else{
            return user.getPassword().equals(newPassword);
        }

    }

    public void clearLoginRecordCache(String loginName)
    {
        loginRecordCache.remove(loginName);
    }

    public String encryptPassword(String loginName, String password, String salt)
    {
        return new Md5Hash(loginName + password + salt).toHex();
    }
}
