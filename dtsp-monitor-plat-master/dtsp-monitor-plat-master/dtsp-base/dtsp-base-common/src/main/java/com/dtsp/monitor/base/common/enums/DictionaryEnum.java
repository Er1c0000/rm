package com.dtsp.monitor.base.common.enums;


/**
 * 字典
 * @Description: TODO
 * @Author: gjl
 * @Date: 2023/3/15 16:10
 */
public enum DictionaryEnum {

    sh_img_server_prex("sh_img_server_prex", "图片服务器相关配置"),
    sh_img_url_prex("sh_img_url_prex", "图片访问地址前缀"),
    sh_jx_qrcode_sm_prex("sh_jx_qrcode_sm_prex", "驾校二维码内容前缀"),
    sh_uni_prex_url("sh_uni_prex_url", "二维码内容前缀"),
    sh_pay_paytype_paytype("sh_pay_paytype_paytype", "支付方式名称"),
    sh_pay_callback("sh_pay_callback", "支付通知地址"),
    sh_wx_openplat_auth_callback("sh_wx_openplat_auth_callback", "第三方平台授权回调地址"),
    sh_jx_qrcode_prex("sh_jx_qrcode_prex", "驾校二维码内容前缀"),
    sh_rpt_make_unit("sh_rpt_make_unit", "报表制表单位"),
    sh_nottg_settle_time("sh_nottg_settle_time", "非托管金额结算时间间隔"),
    sh_js_url_prex("sh_js_url_prex", "计时平台接口前缀ip+端口"),
    sh_settle_add_time("sh_settle_add_time", "各科目学习阶段的结算间隔时间(天)"),
    sh_settle_next_time("sh_settle_next_time", "划拨后监管户到帐时间(天)"),
    sh_settle_is_asc("sh_settle_is_asc", "是否必须按科目学习阶段按顺序结算"),
    //--1千位取整、2百位取整、3十位取整、4个位取整、0不取整
    sh_settle_amt_decitype("sh_settle_amt_decitype", "按阶段结算-结算金额取值类型"),
    //--1千位取整、2百位取整、3十位取整、4保留个位、5、保留1位小数、6保留2位小数、0不取整
    sh_settle_amt_decitype_time("sh_settle_amt_decitype_time", "按学时结算-结算金额取值类型"),
    sh_studytime_minute("sh_studytime_minute", "每学时多少分钟"),
    sh_payfor_maxcnt("sh_payfor_maxcnt", "单个用户代付最大笔数"),
    sh_payfor_maxamt("sh_payfor_maxamt", "单个用户代付最大金额"),
    sh_order_exptime("sh_order_exptime", "订单过期时间（分钟）"),
    sh_enroll_tips("sh_enroll_tips", "报名弹窗提示"),
    sh_enroll_back_corpflg("sh.enroll.back.corpflg", "是否回填报名厂商标识：1-需要，0-不需要"),

    sh_settle_plan_special("sh.settle.plan.special", "需要单独结算的阶段，填写sh_hb_settle_setp的字典键值，多个以逗号隔开"),

    sh_auth_enter_settle_time("sh.auth.enter.settle.time", "自动结算确认周期(天)"),
    sh_pay_xy_open_url("sh_pay_xy_open_url", "兴业银行开户链接"),
    sh_pay_xy_recharge_url("sh_pay_xy_recharge_url", "兴业银行充值链接"),


    sh_tenc_loc_key("sh_tenc_loc_key", "腾讯定位key");






    private String type;
    private String name;

    DictionaryEnum(String type, String name) {
        this.type = type;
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
}
