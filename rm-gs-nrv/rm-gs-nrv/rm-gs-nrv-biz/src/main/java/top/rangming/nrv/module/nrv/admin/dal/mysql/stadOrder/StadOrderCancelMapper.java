package top.rangming.nrv.module.nrv.admin.dal.mysql.stadOrder;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderCancelDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;

/**
 * 删除订单统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadOrderCancelMapper extends BaseMapperX<StadOrderCancelDO> {

    default PageResult<StadOrderCancelDO> selectPage(StadOrderCancelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadOrderCancelDO>()
                .eqIfPresent(StadOrderCancelDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadOrderCancelDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadOrderCancelDO::getOrderId, reqVO.getOrderId())
                .betweenIfPresent(StadOrderCancelDO::getOrderTime, reqVO.getOrderTime())
                .betweenIfPresent(StadOrderCancelDO::getCancelTime, reqVO.getCancelTime())
                .eqIfPresent(StadOrderCancelDO::getOperator, reqVO.getOperator())
                .eqIfPresent(StadOrderCancelDO::getCancelTypeCode, reqVO.getCancelTypeCode())
                .eqIfPresent(StadOrderCancelDO::getCancelReason, reqVO.getCancelReason())
                .eqIfPresent(StadOrderCancelDO::getReserved, reqVO.getReserved())
                .betweenIfPresent(StadOrderCancelDO::getInsertTime, reqVO.getInsertTime())
                .likeIfPresent(StadOrderCancelDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadOrderCancelDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(StadOrderCancelDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadOrderCancelDO::getCertificate, reqVO.getCertificate())
                .eqIfPresent(StadOrderCancelDO::getVehicleNo, reqVO.getVehicleNo())
                .orderByDesc(StadOrderCancelDO::getId));
    }

}