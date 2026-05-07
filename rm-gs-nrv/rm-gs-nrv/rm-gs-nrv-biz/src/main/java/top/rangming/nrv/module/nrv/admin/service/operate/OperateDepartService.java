package top.rangming.nrv.module.nrv.admin.service.operate;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;

import java.time.LocalDateTime;
import java.util.List;

public interface OperateDepartService {

    List<OperateDepartDO> getListByInsertTime(LocalDateTime startTime, LocalDateTime endTime );


    OperateDepartDO selectDepartByOrderId(String orderId);

    PageResult<OperateDepartDO> pageByOperatePayReqVO(OperatePayPageReqVO operatePayPageReqVO);

    PageResult<OperateDepartDO> pageByOperatePayReqVOCurrent(OperatePayPageReqVO operatePayPageReqVO);

    /**
     * 根据条件查询 operate_depart 列表（用于对比页面）
     */
    List<OperateDepartDO> selectDepartsByConditions(OperatePayPageReqVO reqVO);
}
