package top.rangming.dt.module.system.service.logger;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.biz.system.logger.dto.OperateLogCreateReqDTO;
import top.rangming.dt.module.system.api.logger.dto.OperateLogPageReqDTO;
import top.rangming.dt.module.system.controller.admin.logger.vo.operatelog.OperateLogPageReqVO;
import top.rangming.dt.module.system.dal.dataobject.logger.OperateLogDO;

/**
 * 操作日志 Service 接口
 *
 * @author 芋道源码
 */
public interface OperateLogService {

    /**
     * 记录操作日志
     *
     * @param createReqDTO 创建请求
     */
    void createOperateLog(OperateLogCreateReqDTO createReqDTO);

    /**
     * 获得操作日志分页列表
     *
     * @param pageReqVO 分页条件
     * @return 操作日志分页列表
     */
    PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqVO pageReqVO);

    /**
     * 获得操作日志分页列表
     *
     * @param pageReqVO 分页条件
     * @return 操作日志分页列表
     */
    PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqDTO pageReqVO);

}
