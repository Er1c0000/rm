package top.rangming.nrv.module.nrv.admin.dal.mysql.order;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCancelDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCreateDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderMatchDO;

import java.util.Collection;
import java.util.List;

@Mapper
@DS("nrvsp")
public interface OrderMapper {


    OrderCancelDO selectCancelByOrderId (@Param("orderId") String orderId);

    OrderCreateDO selectCreateByOrderId(@Param("orderId") String orderId);

    OrderMatchDO selectMatchByOrderId(@Param("orderId") String orderId);

    /**
     * 批量查询订单创建信息
     */
    List<OrderCreateDO> selectCreateByOrderIds(@Param("orderIds") Collection<String> orderIds);
}
