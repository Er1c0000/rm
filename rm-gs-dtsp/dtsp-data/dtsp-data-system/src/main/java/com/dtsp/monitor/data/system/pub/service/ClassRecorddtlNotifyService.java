package com.dtsp.monitor.data.system.pub.service;

import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.system.pub.Vo.NotifyClassRecordDtlVo;

import java.util.Map;

/**
 * @Description TODO    学时回调通知处理
 * @Author 闵立雄
 * @Date 2024/11/24 下午10:28
 * @Version 1.0
 */

public interface ClassRecorddtlNotifyService {
    /**
     * 审核结果消息通知
     * @param reviewtype    审核结果通知类型
     *              1：教学区域；
     *              2：阶段培训记录
     *              3：教练员转入
     *              4：车辆转入
     * @param map   审核结果参数
     * @return      通知结果报文
     */
    Result reviewNotify(String reviewtype, Map<String, Object> map);

    void callClassNotify(NotifyClassRecordDtlVo request);

    /**
     * 状态码
     * @param recorddtlId
     * @param status    成功-SUCCESS， 失败-FAIL
     */
    void callClassNotify(Long recorddtlId, String status, String errMsg);

}
