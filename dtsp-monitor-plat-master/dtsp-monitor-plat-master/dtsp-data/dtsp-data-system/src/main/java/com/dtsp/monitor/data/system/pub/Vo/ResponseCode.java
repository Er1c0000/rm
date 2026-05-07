package com.dtsp.monitor.data.system.pub.Vo;

/**
 * 返回状态码
 *
 * @author linjie
 */
public enum ResponseCode {

    /**
     * 成功
     */
    SUCCESS("000000", "操作成功"),

    /**
     * 失败
     */
    FAILED("100001", "操作失败"),

    /**
     * 培训机构重复提交
     */
    SCHOOL_REPEAT("100002", "培训机构重复提交"),

    /**
     * 培训机构不存在
     */
    SCHOO_NOT_EXIST("100003", "培训机构不存在"),

    /**
     * 教学区域不存在
     */
    REGIONS_NOT_EXIST("100003", "教学区域不存在"),
    /**
     * 教练员不存在
     */
    COACH_NOT_EXIST("100003", "教练员不存在"),
    /**
     * 考核员不存在
     */
    EXAMINER_NOT_EXIST("100003", "考核员不存在"),
    /**
     * 安全员不存在
     */
    SECURITY_NOT_EXIST("100003", "安全员不存在"),
    /**
     * 教练员不存在
     */
    EXAMINE_NOT_EXIST("100003", "安全员不存在"),
    /**
     * 教练车不存在
     */
    CAR_NOT_EXIST("100003", "教练车不存在"),
    /**
     * 计时终端不存在
     */
    DEVICE_NOT_EXIST("100003", "计时终端不存在"),
    /**
     * 学员不存在
     */
    STUDENT_NOT_EXIST("100003", "学员不存在"),
    /**
     * 计时终端不存在
     */
    DEVICE_CAR_NOT_EXIST("100003", "车载计程计时终端未绑定"),
    /**
     * 车载计程计时终端已经绑定
     */
    DEVICE_CAR_EXIST("100003", "车载计程计时终端已经绑定"),
    /**
     * 教练员重复提交
     */
    COACH_REPEAT("100004", "教练员重复提交"),
    /**
     * 教练员已在其他驾校备案
     */
    COACH_EXIST("100004", "教练员已在其他驾校备案"),
    /**
     * 考核员重复提交
     */
    EXAMINE_REPEAT("100005", "考核员重复提交"),

    /**
     * 考核员已在其他驾校备案
     */
    EXAMINE_EXIST("100004", "考核员已在其他驾校备案"),
    /**
     * 安全员重复提交
     */
    SECURITY_REPEAT("100006", "安全员重复提交"),
    /**
     * 安全员已在其他驾校备案
     */
    SECURITY_EXIST("100004", "安全员已在其他驾校备案"),
    /**
     * 教练车重复提交
     */
    CAR_REPEAT("100007", "教练车重复提交"),

    /**
     * 教练车重复提交
     */
    DEVICE_REPEAT("100007", "计时终端重复备案"),
    /**
     * 学员重复提交
     */
    STUDENT_REPEAT("100007", "学员重复提交"),
    /**
     * 无需补件
     */
    PATCH_NOT_NEED("100005", "无需补件"),

    /**
     * 授信未完成
     */
    QUOTA_NOT_COMPLETE("100006", "授信未完成"),

    RECORD_EXISTS("100007", "配置重复，请确认"),

    RECORD_UPDATE_ADD_FAIL("100008", "更新或新增配置失败"),

    RECORD_DELETE_FAIL("100009", "删除配置失败"),

    VERIFY_FAIL("100010", "保存查证信息失败"),

    CASE_ENTRY_ERROR("100011", "进件失败"),

    CALCULATE_FAIL("100012", "试算失败"),

    PAY_ENTRY_ERROR("100013", "放款进件失败"),

    PRE_NOT_FOUND_HANLER("100050", "未配置预审加工模块"),

    NOT_FOUND_PARAM("100054", "没有找到对应参数"),

    NOT_COMPLETE("100055", "案件未完成,不能发起重审"),

    CANT_REPEAT("100056", "案件正在重审,不能再发起重审"),

    UPDATE_FAIL("100057", "更新失败"),

    NOT_FOUND("100058", "找不到对应数据"),

    SYSTEM_EXCEPTION("999999", "系统异常"),

    FIND_NOT_AUDIT("100013", "找不到该审批员的配置信息"),
    CASE_PROCESSING("100014", "案件处理中"),
    CASE_MORTGAGE_EXIST("100101", "抵押合同已生成，无法重审"),
    CASE_NOT_QYQR("100102", "案件不在签约确认，不能进行提交落实抵押"),
    CASE_ANEW_AUDITING("100104", "案件重审中, 不能取消"),
    CASE_ANEW_COMPLETED("100104", "案件已经重审提交,不要重复提交"),
    CASE_EXIST_ANEW_COMPLETED("100105", "不允许重复提交"),
    MORT_END_DATE_WHRONG("100106", "NGI系统押品期限输入与消金系统借款期限不符，请联系客经输入正确期限后重新提交"),
    RECEIVE_REPAY_EQUAL("100107", "受托支付，收还款卡不同为同一张卡"),
    MORT_END_DATE_ERR("100108", "押品系统的权证到期日不合规，mortgageEndDate="),
    BAIHANG_FAIL("100108", "百行数据查询失败"),
    BAIHANG_REPORT_GENERATION("100109", "百行报告生成中"),
    BAIHANG_QUERY_FAILURE("100110", "百行报告查询中"),
    BAIHANG_AUTH_FAILURE("100111", "百行客户端验证失败"),
    NATIONAL_FUND_AUTH_FAILURE("100112", "公积金获取授权编码失败"),
    NATIONAL_FUND_FAILURE("100112", "公积金获取数据失败"),

    ;
    private String code;

    private String msg;

    ResponseCode(String code, String msg) {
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
