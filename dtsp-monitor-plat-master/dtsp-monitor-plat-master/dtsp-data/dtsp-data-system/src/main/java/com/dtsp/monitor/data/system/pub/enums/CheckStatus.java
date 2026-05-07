package com.dtsp.monitor.data.system.pub.enums;


/**
 * @Author tzy
 * @Date: 2024-6-23
 * @Description:备案状态
 */
public enum CheckStatus {
    WAIT(0,"等待审核"),
    CHECKED(1,"审核通过"),
    FAIL(2,"审核不通过"),
    UPDATE(3,"修改待审核");
    private Integer code;

    private String msg;

    CheckStatus(Integer code, String msg){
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
