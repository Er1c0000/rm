package top.rangming.nrv.module.nrv.admin.service.operate;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.springframework.stereotype.Service;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.operate.OperateDepartMapper;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
@DS("nrvsp")
public class OperateDepartServiceImpl implements OperateDepartService {

    @Resource
    private OperateDepartMapper operateDepartMapper;


    @Override
    public List<OperateDepartDO> getListByInsertTime(LocalDateTime startTime, LocalDateTime endTime) {
        List<OperateDepartDO> operateDepartDOS = operateDepartMapper.selectListByInsertTime(startTime, endTime);
        if (CollUtil.isEmpty(operateDepartDOS))
            return Collections.emptyList();
        return operateDepartDOS;
    }

    @Override
    public OperateDepartDO selectDepartByOrderId(String orderId) {
        return operateDepartMapper.selectOne("order_id", orderId);
    }

    @Override
    public PageResult<OperateDepartDO> pageByOperatePayReqVO(OperatePayPageReqVO operatePayPageReqVO) {
        return operateDepartMapper.selectPage(operatePayPageReqVO);
    }

    @TenantIgnore
    @InterceptorIgnore(tenantLine = "1")
    @Override
    public PageResult<OperateDepartDO> pageByOperatePayReqVOCurrent(OperatePayPageReqVO operatePayPageReqVO) {
        return operateDepartMapper.selectCurrentOrders(operatePayPageReqVO);
    }

    @Override
    public List<OperateDepartDO> selectDepartsByConditions(OperatePayPageReqVO reqVO) {
        return operateDepartMapper.selectDepartsByConditions(reqVO);
    }

}
