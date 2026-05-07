package top.rangming.nrv.module.nrv.admin.dal.mysql.stadOrder;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderOperateDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;

/**
 * 营运订单数据统计分析 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadOrderOperateMapper extends BaseMapperX<StadOrderOperateDO> {

    /**
     * 获取订单数大于零的企业id
     */

    List<HashMap<String, String>> getCompanyIdWithOrder();

    default PageResult<StadOrderOperateDO> selectPage(StadOrderOperatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadOrderOperateDO>()
                .betweenIfPresent(StadOrderOperateDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadOrderOperateDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadOrderOperateDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadOrderOperateDO::getCompanyAllowType, reqVO.getCompanyAllowType())
                .eqIfPresent(StadOrderOperateDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadOrderOperateDO::getFactPrice, reqVO.getFactPrice())
                .eqIfPresent(StadOrderOperateDO::getDriveMile, reqVO.getDriveMile())
                .betweenIfPresent(StadOrderOperateDO::getDriveTime, reqVO.getDriveTime())
                .eqIfPresent(StadOrderOperateDO::getWaitMile, reqVO.getWaitMile())
                .eqIfPresent(StadOrderOperateDO::getAllowVehicleOrderCount, reqVO.getAllowVehicleOrderCount())
                .eqIfPresent(StadOrderOperateDO::getAllowVehicleFactPrice, reqVO.getAllowVehicleFactPrice())
                .eqIfPresent(StadOrderOperateDO::getAllowVehicleDriveMile, reqVO.getAllowVehicleDriveMile())
                .betweenIfPresent(StadOrderOperateDO::getAllowVehicleDriveTime, reqVO.getAllowVehicleDriveTime())
                .eqIfPresent(StadOrderOperateDO::getAllowVehicleWaitMile, reqVO.getAllowVehicleWaitMile())
                .eqIfPresent(StadOrderOperateDO::getAllowDriverOrderCount, reqVO.getAllowDriverOrderCount())
                .eqIfPresent(StadOrderOperateDO::getAllowDriverFactPrice, reqVO.getAllowDriverFactPrice())
                .eqIfPresent(StadOrderOperateDO::getAllowDriverDriveMile, reqVO.getAllowDriverDriveMile())
                .betweenIfPresent(StadOrderOperateDO::getAllowDriverDriveTime, reqVO.getAllowDriverDriveTime())
                .eqIfPresent(StadOrderOperateDO::getAllowDriverWaitMile, reqVO.getAllowDriverWaitMile())
                .eqIfPresent(StadOrderOperateDO::getAllAllowOrderCount, reqVO.getAllAllowOrderCount())
                .eqIfPresent(StadOrderOperateDO::getAllAllowFactPrice, reqVO.getAllAllowFactPrice())
                .eqIfPresent(StadOrderOperateDO::getAllAllowDriveMile, reqVO.getAllAllowDriveMile())
                .betweenIfPresent(StadOrderOperateDO::getAllAllowDriveTime, reqVO.getAllAllowDriveTime())
                .eqIfPresent(StadOrderOperateDO::getAllAllowWaitMile, reqVO.getAllAllowWaitMile())
                .eqIfPresent(StadOrderOperateDO::getNoAllowVehicleOrderCount, reqVO.getNoAllowVehicleOrderCount())
                .eqIfPresent(StadOrderOperateDO::getNoAllowVehicleFactPrice, reqVO.getNoAllowVehicleFactPrice())
                .eqIfPresent(StadOrderOperateDO::getNoAllowVehicleDriveMile, reqVO.getNoAllowVehicleDriveMile())
                .betweenIfPresent(StadOrderOperateDO::getNoAllowVehicleDriveTime, reqVO.getNoAllowVehicleDriveTime())
                .eqIfPresent(StadOrderOperateDO::getNoAllowVehicleWaitMile, reqVO.getNoAllowVehicleWaitMile())
                .eqIfPresent(StadOrderOperateDO::getNoAllowDriverOrderCount, reqVO.getNoAllowDriverOrderCount())
                .eqIfPresent(StadOrderOperateDO::getNoAllowDriverFactPrice, reqVO.getNoAllowDriverFactPrice())
                .eqIfPresent(StadOrderOperateDO::getNoAllowDriverDriveMile, reqVO.getNoAllowDriverDriveMile())
                .betweenIfPresent(StadOrderOperateDO::getNoAllowDriverDriveTime, reqVO.getNoAllowDriverDriveTime())
                .eqIfPresent(StadOrderOperateDO::getNoAllowDriverWaitMile, reqVO.getNoAllowDriverWaitMile())
                .eqIfPresent(StadOrderOperateDO::getNoAllAllowOrderCount, reqVO.getNoAllAllowOrderCount())
                .eqIfPresent(StadOrderOperateDO::getNoAllAllowFactPrice, reqVO.getNoAllAllowFactPrice())
                .eqIfPresent(StadOrderOperateDO::getNoAllAllowDriveMile, reqVO.getNoAllAllowDriveMile())
                .betweenIfPresent(StadOrderOperateDO::getNoAllAllowDriveTime, reqVO.getNoAllAllowDriveTime())
                .eqIfPresent(StadOrderOperateDO::getNoAllAllowWaitMile, reqVO.getNoAllAllowWaitMile())
                .eqIfPresent(StadOrderOperateDO::getDriverCount, reqVO.getDriverCount())
                .eqIfPresent(StadOrderOperateDO::getVehicleCount, reqVO.getVehicleCount())
                .eqIfPresent(StadOrderOperateDO::getAllowDriverCount, reqVO.getAllowDriverCount())
                .eqIfPresent(StadOrderOperateDO::getAllowVehicleCount, reqVO.getAllowVehicleCount())
//                .betweenIfPresent(StadOrderOperateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadOrderOperateDO::getId));
    }
}