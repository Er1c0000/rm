package com.dtsp.monitor.data.system.pub.enums;

/**
 * @Author lzy
 * @Date: 2022-09-02
 * @Description:审批结果
 */
public enum Chgtypes {
    /**
     * 场地数据
     */
    REGIONS("reg","场地数据"),
    /**
     * 教练数据
     */
    COACH("coa","教练数据"),
    /**
     * 考核员数据
     */
    EXAMINER("exa","考核员数据"),
    /**
     * 安全员数据
     */
    SECURITY("sec","安全员数据"),
    /**
     * 教练车数据
     */
    CAR("car","教练车数据"),
    /**
     * 学员数据
     */
    STUDENT("stu","学员数据"),
    /**
     * 终端设备数据
     */
    DEVICE("dev","终端设备数据"),
    /**
     * 收费标准数据
     */
    FEERULES("FEE","收费标准数据");

    private String code;

    private String msg;

    Chgtypes(String code, String msg) {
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
