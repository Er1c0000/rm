package com.dtsp.monitor.data.system.pub.enums;

/**
 * @Author lzy
 * @Date: 2022-09-02
 * @Description:审批结果
 */
public enum Delstatus {
    /**
     * 营业
     */
    NORMAL(0,"正常"),

    /**
     * 停业
     */
    DELETE(1,"删除");

    private Integer code;

    private String msg;

    Delstatus(Integer code, String msg) {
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
