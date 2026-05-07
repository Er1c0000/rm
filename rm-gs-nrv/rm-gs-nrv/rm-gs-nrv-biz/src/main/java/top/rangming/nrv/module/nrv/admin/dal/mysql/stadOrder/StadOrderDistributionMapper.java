package top.rangming.nrv.module.nrv.admin.dal.mysql.stadOrder;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderDistributionDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;

/**
 * 订单和时长维度统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadOrderDistributionMapper extends BaseMapperX<StadOrderDistributionDO> {

    default PageResult<StadOrderDistributionDO> selectPage(StadOrderDistributionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadOrderDistributionDO>()
                .betweenIfPresent(StadOrderDistributionDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadOrderDistributionDO::getVehicleOrder05, reqVO.getVehicleOrder05())
                .eqIfPresent(StadOrderDistributionDO::getVehicleOrder610, reqVO.getVehicleOrder610())
                .eqIfPresent(StadOrderDistributionDO::getVehicleOrder1115, reqVO.getVehicleOrder1115())
                .eqIfPresent(StadOrderDistributionDO::getVehicleOrder1620, reqVO.getVehicleOrder1620())
                .eqIfPresent(StadOrderDistributionDO::getVehicleOrder21, reqVO.getVehicleOrder21())
                .eqIfPresent(StadOrderDistributionDO::getDriverOrder05, reqVO.getDriverOrder05())
                .eqIfPresent(StadOrderDistributionDO::getDriverOrder610, reqVO.getDriverOrder610())
                .eqIfPresent(StadOrderDistributionDO::getDriverOrder1115, reqVO.getDriverOrder1115())
                .eqIfPresent(StadOrderDistributionDO::getDriverOrder1620, reqVO.getDriverOrder1620())
                .eqIfPresent(StadOrderDistributionDO::getDriverOrder21, reqVO.getDriverOrder21())
                .eqIfPresent(StadOrderDistributionDO::getVehicleCount, reqVO.getVehicleCount())
                .eqIfPresent(StadOrderDistributionDO::getVehicleTimeCount02, reqVO.getVehicleTimeCount02())
                .eqIfPresent(StadOrderDistributionDO::getVehicleTimeCount24, reqVO.getVehicleTimeCount24())
                .eqIfPresent(StadOrderDistributionDO::getVehicleTimeCount46, reqVO.getVehicleTimeCount46())
                .eqIfPresent(StadOrderDistributionDO::getVehicleTimeCount68, reqVO.getVehicleTimeCount68())
                .eqIfPresent(StadOrderDistributionDO::getVehicleTimeCount810, reqVO.getVehicleTimeCount810())
                .eqIfPresent(StadOrderDistributionDO::getVehicleTimeCount10, reqVO.getVehicleTimeCount10())
                .eqIfPresent(StadOrderDistributionDO::getDriverCount, reqVO.getDriverCount())
                .eqIfPresent(StadOrderDistributionDO::getDriverTimeCount02, reqVO.getDriverTimeCount02())
                .eqIfPresent(StadOrderDistributionDO::getDriverTimeCount24, reqVO.getDriverTimeCount24())
                .eqIfPresent(StadOrderDistributionDO::getDriverTimeCount46, reqVO.getDriverTimeCount46())
                .eqIfPresent(StadOrderDistributionDO::getDriverTimeCount68, reqVO.getDriverTimeCount68())
                .eqIfPresent(StadOrderDistributionDO::getDriverTimeCount810, reqVO.getDriverTimeCount810())
                .eqIfPresent(StadOrderDistributionDO::getDriverTimeCount10, reqVO.getDriverTimeCount10())
//                .betweenIfPresent(StadOrderDistributionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadOrderDistributionDO::getId));
    }

}