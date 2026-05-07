package top.rangming.gs.dttrr.service;

import top.rangming.gs.dttrr.dal.dataobject.DtTeachRecord;

/**
 * 电子教学日志服务接口
 *
 * @Author [您的名字]
 * @Date: [当前日期]
 * @Description: 电子教学日志服务接口
 */
public interface DtTeachRecorddtlService {

    /**
     * 检查电子教学日志的有效性
     *
     * @param record 电子教学日志
     */
    void checkValidity(DtTeachRecord record);

    /**
     * 更新电子教学日志的有效性状态
     *
     * @param id 电子教学日志ID
     * @param isValid 是否有效
     * @param auditComment 审核意见
     */
    void updateValidity(Long id, Boolean isValid, String auditComment);
}