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
public class PhoneToken extends UsernamePasswordToken implements Serializable {

    private String phoneNum;
    public PhoneToken(){}

    @Override
    public Object getCredentials() {
        if(phoneNum == null){
            return getUsername();
        }else{
            return getPhoneNum();
        }
    }

    @Override
    public Object getPrincipal() {
        if(phoneNum == null){
            return getPassword();
        }else{
            return "";
        }
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }
    public PhoneToken(String phoneNum) {
        this.phoneNum = phoneNum;
    }
    public PhoneToken(String phoneNum, String password) {
        super(phoneNum, password);
    }
}
