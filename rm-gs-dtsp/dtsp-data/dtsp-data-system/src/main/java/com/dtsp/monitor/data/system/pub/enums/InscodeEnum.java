package com.dtsp.monitor.data.system.pub.enums;

public enum InscodeEnum {
    SCHOOL("10","机构"),
    COACH("11","教练员"),
    EXAMINE("12","考核员"),
    SECURITY("13","安全员"),
    CAR("14","教练车"),
    DEVICE("15","计时终端"),
    STUDENT("16","学员");
    private String code;

    private String msg;

    InscodeEnum(String code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
