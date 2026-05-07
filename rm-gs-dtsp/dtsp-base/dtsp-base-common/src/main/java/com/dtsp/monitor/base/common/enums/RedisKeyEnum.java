package com.dtsp.monitor.base.common.enums;


/**
 * redis key
 * @Description: TODO
 * @Author: gjl
 * @Date: 2024/03/06 16:10
 */
public enum RedisKeyEnum {

    pingan_pay_msgcode("pingan_pay_msgcode_", "平安支付验证码"),
    pay_order_repeat("pay_order_repeat_", "订单支付去重");


    private String prex;
    private String name;

    RedisKeyEnum(String prex, String name) {
        this.prex = prex;
        this.name = name;
    }

    public String getPrex() {
        return prex;
    }

    public void setPrex(String prex) {
        this.prex = prex;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
