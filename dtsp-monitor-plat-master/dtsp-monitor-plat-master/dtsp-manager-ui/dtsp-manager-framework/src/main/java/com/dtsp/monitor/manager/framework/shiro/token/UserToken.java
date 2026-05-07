package com.dtsp.monitor.manager.framework.shiro.token;

import org.apache.shiro.authc.UsernamePasswordToken;
import org.springframework.stereotype.Component;

import java.io.Serializable;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/12/13 下午5:35
 * @Version 1.0
 */
@Component
public class UserToken extends UsernamePasswordToken implements Serializable {


    public UserToken(){}

    public UserToken(String username, String password, boolean rememberMe) {
        super(username, password, rememberMe);
    }
}
