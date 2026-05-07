package com.dtsp.monitor.manager.framework.shiro.service;

import com.dtsp.monitor.base.common.constant.Constants;
import com.dtsp.monitor.base.common.constant.ShiroConstants;
import com.dtsp.monitor.base.common.core.domain.entity.SysRole;
import com.dtsp.monitor.base.common.core.domain.entity.SysUser;
import com.dtsp.monitor.base.common.enums.UserStatus;
import com.dtsp.monitor.base.common.exception.user.CaptchaException;
import com.dtsp.monitor.base.common.exception.user.UserBlockedException;
import com.dtsp.monitor.base.common.exception.user.UserDeleteException;
import com.dtsp.monitor.base.common.exception.user.UserNotExistsException;
import com.dtsp.monitor.base.common.utils.DateUtils;
import com.dtsp.monitor.base.common.utils.MessageUtils;
import com.dtsp.monitor.base.common.utils.ServletUtils;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.service.ISmsVerificationCodeService;
import com.dtsp.monitor.manager.framework.manager.AsyncManager;
import com.dtsp.monitor.manager.framework.manager.factory.AsyncFactory;
import com.dtsp.monitor.manager.system.service.ISysMenuService;
import com.dtsp.monitor.manager.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

/**
 * 登录校验方法
 * 
 * @author sh
 */
@Component
public class SysLoginService
{
    @Autowired
    private SysPasswordService passwordService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysMenuService menuService;
    @Autowired
    private ISmsVerificationCodeService smsVerificationCodeService;

    public SysUser smsCodeLogin(String phoneNum, String smsCode)
    {

        // 查询用户信息
        SysUser user = userService.selectUserByPhoneNumber(phoneNum);

        if (user == null)
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(phoneNum, Constants.LOGIN_FAIL, MessageUtils.message("user.not.exists")));
            throw new UserNotExistsException();
        }

        if (UserStatus.DELETED.getCode().equals(user.getDelFlag()))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(phoneNum, Constants.LOGIN_FAIL, MessageUtils.message("user.password.delete")));
            throw new UserDeleteException();
        }

        if (UserStatus.DISABLE.getCode().equals(user.getStatus()))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(phoneNum, Constants.LOGIN_FAIL, MessageUtils.message("user.blocked", user.getRemark())));
            throw new UserBlockedException();
        }

        boolean bo = smsVerificationCodeService.verifySmsCode(phoneNum, smsCode);
        if(!bo){
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(phoneNum, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.error")));
            throw new CaptchaException();
        }
        passwordService.validate(user, user.getPassword(), false);

        AsyncManager.me().execute(AsyncFactory.recordLogininfor(phoneNum, Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
        setRolePermission(user);
        recordLoginInfo(user.getUserId());
        return user;
    }

    /**
     * 登录
     */
    public SysUser login(String username, String password)
    {

        // 验证码校验
        if (ShiroConstants.CAPTCHA_ERROR.equals(ServletUtils.getRequest().getAttribute(ShiroConstants.CURRENT_CAPTCHA)))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.error")));
            throw new CaptchaException();
        }
        // 查询用户信息
        SysUser user = userService.selectUserByLoginName(username);

        /**
        if (user == null && maybeMobilePhoneNumber(username))
        {
            user = userService.selectUserByPhoneNumber(username);
        }

        if (user == null && maybeEmail(username))
        {
            user = userService.selectUserByEmail(username);
        }
        */

        if (user == null)
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.not.exists")));
            throw new UserNotExistsException();
        }
        
        if (UserStatus.DELETED.getCode().equals(user.getDelFlag()))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.delete")));
            throw new UserDeleteException();
        }
        
        if (UserStatus.DISABLE.getCode().equals(user.getStatus()))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.blocked", user.getRemark())));
            throw new UserBlockedException();
        }

        passwordService.validate(user, password, true);

        AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
        setRolePermission(user);
        recordLoginInfo(user.getUserId());
        return user;
    }

    /**
    private boolean maybeEmail(String username)
    {
        if (!username.matches(UserConstants.EMAIL_PATTERN))
        {
            return false;
        }
        return true;
    }

    private boolean maybeMobilePhoneNumber(String username)
    {
        if (!username.matches(UserConstants.MOBILE_PHONE_NUMBER_PATTERN))
        {
            return false;
        }
        return true;
    }
    */

    /**
     * 设置角色权限
     *
     * @param user 用户信息
     */
    public void setRolePermission(SysUser user)
    {
        List<SysRole> roles = user.getRoles();
        if (!roles.isEmpty() && roles.size() > 1)
        {
            // 多角色设置permissions属性，以便数据权限匹配权限
            for (SysRole role : roles)
            {
                Set<String> rolePerms = menuService.selectPermsByRoleId(role.getRoleId());
                role.setPermissions(rolePerms);
            }
        }
    }

    /**
     * 记录登录信息
     *
     * @param userId 用户ID
     */
    public void recordLoginInfo(Long userId)
    {
        SysUser user = new SysUser();
        user.setUserId(userId);
        user.setLoginIp(ShiroUtils.getIp());
        user.setLoginDate(DateUtils.getNowDate());
        userService.updateUserInfo(user);
    }
}
