package top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle;


import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleOrderSumMonthDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;

/**
 * 车辆日均运营情况月报 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadVehicleOrderSumMonthMapper extends BaseMapperX<StadVehicleOrderSumMonthDO> {

    default PageResult<StadVehicleOrderSumMonthDO> selectPage(StadVehicleOrderSumMonthPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadVehicleOrderSumMonthDO>()
                .eqIfPresent(StadVehicleOrderSumMonthDO::getShowMonth, reqVO.getShowMonth())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getAllOrderCount, reqVO.getAllOrderCount())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getAllDriverMile, reqVO.getAllDriverMile())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getAllFactPrice, reqVO.getAllFactPrice())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getOrderDay, reqVO.getOrderDay())
//                .betweenIfPresent(StadVehicleOrderSumMonthDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getAllowDriverMile, reqVO.getAllowDriverMile())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getNoAllowDriverMile, reqVO.getNoAllowDriverMile())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getAllowFactPrice, reqVO.getAllowFactPrice())
                .eqIfPresent(StadVehicleOrderSumMonthDO::getNoAllowFactPrice, reqVO.getNoAllowFactPrice())
                .apply(reqVO.getCompanyId() != null, "EXISTS (SELECT 1 FROM base_info_vehicle v WHERE v.vehicle_no = vehicle_no AND v.company_id = {0})", reqVO.getCompanyId())
                .orderByDesc(StadVehicleOrderSumMonthDO::getId));
    }

}