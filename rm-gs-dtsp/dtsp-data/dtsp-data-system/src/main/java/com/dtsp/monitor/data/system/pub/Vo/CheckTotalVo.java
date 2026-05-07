package com.dtsp.monitor.data.system.pub.Vo;

import lombok.Data;

/**
 * 审核统计
 */
@Data
public class CheckTotalVo {
    /**
     * 驾校待审核
     */
    private Long schoolUnCheck;
    /**
     * 驾校今日审核
     */
    private Long schoolCheck;

    /**
     * 教学区域待审核
     */
    private Long regionsUnCheck;
    /**
     * 教学区域今日审核
     */
    private Long regionsCheck;

    /**
     * 教练员待审核
     */
    private Long coachUnCheck;
    /**
     * 教练员今日审核
     */
    private Long coachCheck;

    /**
     * 考核员待审核
     */
    private Long examineUnCheck;
    /**
     * 考核员今日审核
     */
    private Long examineCheck;

    /**
     * 安全员待审核
     */
    private Long securityUnCheck;
    /**
     * 安全员今日审核
     */
    private Long securityCheck;

    /**
     * 教练车待审核
     */
    private Long carUnCheck;
    /**
     * 教练车今日审核
     */
    private Long carCheck;
}
