package top.rangming.nrv.module.nrv.admin.service.operate;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OrderCompareVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.UnifiedOrderRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperatePayDO;

import java.util.List;
import java.util.Map;

public interface OperatePayService {

    PageResult<OperatePayRespVO> getOperatePayPage(OperatePayPageReqVO reqVO);

    Map<String, Object> getOperatePay(String id);

    List<Map<String, Object>> getDayOrderSort();

    OperatePayDO getOperatePayByOrderId(String orderId);

    PageResult<OperatePayRespVO> getOperateDepPage(OperatePayPageReqVO reqVO);

    PageResult<UnifiedOrderRespVO> getUnifiedOrderPage(OperatePayPageReqVO reqVO);

    Map<String, Map<String, Map<String, List<OrderCompareVO>>>> getComparePage(OperatePayPageReqVO reqVO);
}
