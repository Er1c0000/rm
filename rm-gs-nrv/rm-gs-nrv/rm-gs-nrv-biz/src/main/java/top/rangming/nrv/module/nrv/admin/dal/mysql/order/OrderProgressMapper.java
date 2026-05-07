package top.rangming.nrv.module.nrv.admin.dal.mysql.order;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderProgressDO;

@Mapper
@DS("nrvsp")
public interface OrderProgressMapper extends BaseMapperX<OrderProgressDO> {
}
