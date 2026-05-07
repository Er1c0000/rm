package com.dtsp.monitor.data.system.pub.enums;


/**
 * @Author tzy
 * @Date: 2024-6-23
 * @Description:备案状态
 */
public enum SourcesType {
    SCHOOL(1,"驾校"),
    JISHI_FIRST(2,"计时首次提交"),
    JISHI(2,"计时");
    private Integer code;
    private String msg;

    SourcesType(Integer code, String msg){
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
