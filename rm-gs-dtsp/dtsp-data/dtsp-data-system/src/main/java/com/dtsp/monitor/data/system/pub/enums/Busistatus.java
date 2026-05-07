package com.dtsp.monitor.data.system.pub.enums;

/**
 * @Author lzy
 * @Date: 2022-09-02
 * @Description:审批结果
 */
public enum Busistatus {
    /**
     * 营业
     */
    OPEN(1, "营业"),

    /**
     * 停业
     */
    STOP(2, "停业"),
    /**
     * 整改
     */
    UPDATE(3, "整改"),
    /**
     * 停业整顿
     */
    STOPUPDATE(4, "停业整顿"),
    /**
     * 歇业
     */
    WAIT(5, "歇业"),
    /**
     * 取消
     */
    CANCEL(6, "注销"),
    /**
     * 其他
     */
    OTHER(9, "其他");

    private Integer code;

    private String msg;

    Busistatus(Integer code, String msg) {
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
