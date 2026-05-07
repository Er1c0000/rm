package com.dtsp.monitor.server.web.common.enums;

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
     * 培训机构审核状态不是审核通过
     */
    SCHOO_NOT_CHECKED_STATUS("100003", "培训机构审核状态不是审核通过"),

    /**
     * 培训机构审核状态不是审核通过
     */
    SCHOO_NOT_COMPLETE_STATUS("100003", "培训机构未备案"),

    /**
     *  教练员审核状态不是审核通过
     */
    COACH_NOT_COMPLETE_STATUS("100003", "教练员信息未备案"),

    /**
     * 培训机构非正常营业状态
     */
    SCHOO_NOT_OPEN_STATUS("100003", "培训机构非正常营业状态"),

    /**
     * 教学区域不存在
     */
    REGIONS_NOT_EXIST("100003", "教学区域不存在"),
    /**
     * 教练员不存在
     */
    COACH_NOT_EXIST("100003", "教练员不存在"),
    /**
     * 教练员不存在
     */
    COACH_NOT_OPEN_STATUS("100003", "教练员带教状态非正常"),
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
     * 收费标准数据不存在
     */
    FEERULES_NOT_EXIST("100003", "收费标准数据不存在"),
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
     * 教练员重复提交
     */
    TRANSFER_COACH_REPEAT("100004", "教练员转入重复提交"),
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
    CAR_EXIST("100007", "教练车已在其他驾校备案"),

    /**
     * 教练车重复提交
     */
    DEVICE_REPEAT("100007", "计时终端重复备案"),
    /**
     * 学员重复提交
     */
    STUDENT_REPEAT("100007", "学员重复提交"),

    /**
     *  教练车审核状态不是审核通过
     */
    CAR_NOT_COMPLETE_STATUS("100007", "教练车信息未备案"),

    /**
     * 阶段上报重复提交
     */
    STAGE_REPEAT("100005", "阶段上报重复提交"),
    /**
     * 阶段上报信息不存在
     */
    STAGE_NOT_EXIST("100003", "阶段上报信息不存在"),
    /**
     * 阶段上报信息不存在
     */
    CLASS_DURATION_NOT_EQU("100003", "培训学时与实际上送时间不符合"),
    /**
     * 无需补件
     */
    PATCH_NOT_NEED("100005", "无需补件");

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
