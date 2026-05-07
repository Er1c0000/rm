package com.dtsp.monitor.data.system.pub.enums;

/**
 * @Author lzy
 * @Date: 2022-09-02
 * @Description:审批结果
 */
public enum Datatypes {
    /**
     * 普通数据
     */
    DATA(1,"普通数据"),

    /**
     * 图片数据链接
     */
    FILE(2,"图片数据链接");

    private Integer code;

    private String msg;

    Datatypes(Integer code, String msg) {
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
