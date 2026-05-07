package com.dtsp.monitor.manager.web.controller.system;

import cn.hutool.core.util.StrUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.AESUtil;
import com.dtsp.monitor.base.common.utils.ServletUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.service.ISmsVerificationCodeService;
import com.dtsp.monitor.manager.framework.shiro.token.PhoneToken;
import com.dtsp.monitor.manager.framework.shiro.token.UserToken;
import com.dtsp.monitor.manager.framework.web.service.ConfigService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 登录验证
 * 
 * @author sh
 */
@Controller
public class SysLoginController extends BaseController
{
    /**
     * 是否开启记住我功能
     */
    @Value("${shiro.rememberMe.enabled: false}")
    private boolean rememberMe;

    @Autowired
    private ConfigService configService;

    @Autowired
    private ISmsVerificationCodeService smsVerificationCodeService;

    @PostMapping("/sms/sendSmsCode")
    @ResponseBody
    public AjaxResult sendSmsCode(String phone, HttpServletRequest request)
    {
        if(StrUtil.isEmpty(phone)){
            return error("手机号不能为空");
        }
        boolean bo = smsVerificationCodeService.sendSmsCode(phone);
        if(bo){
            return success("发送成功");
        }else {
            return error("发送失败");
        }
    }

    @PostMapping("/sms/smsLogin")
    @ResponseBody
    public AjaxResult smsLogin(String phone, String smsCode, HttpServletRequest request)
    {
        PhoneToken token = new PhoneToken(phone, smsCode);
        Subject subject = SecurityUtils.getSubject();
        try
        {
            subject.login(token);
            return success();
        }
        catch (AuthenticationException e)
        {
            String msg = "验证码错误或已失效";
            if (StringUtils.isNotEmpty(e.getMessage()))
            {
                System.out.println(e.getMessage());
                //msg = e.getMessage();
            }
            return error(msg);
        }
    }

    @GetMapping("/login")
    public String login(HttpServletRequest request, HttpServletResponse response, ModelMap mmap)
    {
        // 如果是Ajax请求，返回Json字符串。
        if (ServletUtils.isAjaxRequest(request))
        {
            return ServletUtils.renderString(response, "{\"code\":\"1\",\"msg\":\"未登录或登录超时。请重新登录\"}");
        }
        // 是否开启记住我
        mmap.put("isRemembered", rememberMe);
        // 是否开启用户注册
        mmap.put("isAllowRegister", Convert.toBool(configService.getKey("sys.account.registerUser"), false));
        return "login";
    }



    @PostMapping("/login")
    @ResponseBody
    public AjaxResult ajaxLogin(String username, String password, Boolean rememberMe,HttpServletRequest request)
    {
        //System.out.println(request.getHeader("Sign"));
        //System.out.println(password);
        String pwd = AESUtil.dencrypt(password,request.getHeader("Sign"));
        System.out.println(pwd);
        UserToken token = new UserToken(username, pwd, rememberMe);
        Subject subject = SecurityUtils.getSubject();
        try
        {
            subject.login(token);
            return success();
        }
        catch (AuthenticationException e)
        {
            String msg = "用户或密码错误";
            if (StringUtils.isNotEmpty(e.getMessage()))
            {
                System.out.println(e.getMessage());
                //msg = e.getMessage();
            }
            return error(msg);
        }
    }

    @GetMapping("/unauth")
    public String unauth()
    {
        return "error/unauth";
    }
}
