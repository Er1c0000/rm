package com.dtsp.monitor.data.system.pub.enums;


/**
 * @Author tzy
 * @Date: 2024-6-23
 * @Description:备案状态
 */
public enum BindStatus {
    WAIT(0,"待绑定"),
    COMPLETE(1,"已绑定"),
    CANCEL(2,"已解绑");
    private Integer code;

    private String msg;

    BindStatus(Integer code, String msg){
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
