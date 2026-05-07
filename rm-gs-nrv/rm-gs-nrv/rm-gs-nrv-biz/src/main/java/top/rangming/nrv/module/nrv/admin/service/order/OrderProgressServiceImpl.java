package top.rangming.nrv.module.nrv.admin.service.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderProgressDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.order.OrderProgressMapper;

import javax.annotation.Resource;

@Service
public class OrderProgressServiceImpl implements OrderProgressService {

    @Resource
    private OrderProgressMapper orderProgressMapper;

    @Override
    @TenantIgnore
    public Long getOrderProgressNum(String licenseId) {
        return orderProgressMapper.selectCount(
                new LambdaQueryWrapper<OrderProgressDO>()
                        .eq(OrderProgressDO::getLicenseId, licenseId)
                        .eq(OrderProgressDO::getIsOrderCreate, 1)
                        .eq(OrderProgressDO::getIsOperateArrive, 1)
                        .eq(OrderProgressDO::getIsOperatePay, 1)
        );
    }

    @Override
    @TenantIgnore
    public String getLicenseIdByPlateNo(String plateNo) {
        OrderProgressDO record = orderProgressMapper.selectList(
                        new LambdaQueryWrapper<OrderProgressDO>()
                                .eq(OrderProgressDO::getVehicleNo, plateNo)
                )
                .stream().findFirst().orElse(null);

        return record != null ? record.getLicenseId() : null;
    }

    @Override
    @TenantIgnore
    public String getPlateNoByLicenseId(String licenseId) {
        OrderProgressDO record = orderProgressMapper.selectList(
                        new LambdaQueryWrapper<OrderProgressDO>()
                                .eq(OrderProgressDO::getLicenseId, licenseId)
                )
                .stream().findFirst().orElse(null);

        return record != null ? record.getVehicleNo() : null;
    }

}
