package com.dtsp.monitor.base.common.enums;

/**
* @ClassName: BaseRes
* @Description: 返回码
* @Author: mlx99
* @Date: 2022/3/4 11:26
* @version v1.0
*/
public enum BaseRes {
    /**
     * 请求成功
     */
    BASE_SESSION("0", "请求成功"),
    /**
     * 请求异常
     */
    BASE_ERRORS("1", "请求异常"),
    /**
     * 没有权限
     */
    BASE_JURISDICTION("401", "没有权限"),

    /**
     * token失效
     */
    BASE_TOKEN("401", "token失效"),
    /**
     * 用户名密码错误
     */
    BASE_USER_PASSWORD_ERROR("401", "用户名或密码错误"),
    /**
     * 账户被禁用，请联系管理员
     */
    BASE_USER_FORBIDDEN("401", "账户被禁用，请联系管理员"),

    /**
     * 登录失败，其他内部错误
     */
    BASE_INTERNAL_ERRORS("401", "登录失败，其他内部错误"),
    /**
     * 内部异常 需要自己修改
     */
    BASE_INTERNAL_ABNORMAL("500", "内部异常");


    private String code;

    private String msg;

    BaseRes(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
