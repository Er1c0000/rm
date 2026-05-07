package com.dtsp.monitor.base.common.enums;


/**
 * 系统参数字典
 * @Description: TODO
 * @Author: gjl
 * @Date: 2024/03/06 16:10
 */
public enum DictiTypeEnum {

    paysuc_msg_tempid("sh_msg_template","paysuc_msg_tempid", "支付成功消息模板"),
    sh_hb_settle_setp_sxf("sh_hb_settle_setp","-2", "手续费阶段");


    private String type;
    private String value;
    private String name;

    DictiTypeEnum(String type,String value, String name) {
        this.type = type;
        this.value = value;
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
