package com.dtsp.monitor.data.system.pub.enums;


/**
 * @Author tzy
 * @Date: 2024-6-23
 * @Description:备案状态
 */
public enum Sexs {
    FEMALE(1,"男性"),
    MALE(2,"女性");
    private Integer code;

    private String msg;

    Sexs(Integer code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
