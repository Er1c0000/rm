package top.rangming.nrv.module.nrv.admin.dal.mysql.adl.vehicle;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Select;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle.vo.*;

/**
 * 营运车辆信息 Mapper
 *
 * @author adminRm01
 */
@DS("nrvgs")
@Mapper
public interface AdlVehicleMapper extends BaseMapperX<AdlVehicleDO> {

    default PageResult<AdlVehicleDO> selectPage(AdlVehiclePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AdlVehicleDO>()
                .eqIfPresent(AdlVehicleDO::getPlateNo, reqVO.getPlateNo())
                .eqIfPresent(AdlVehicleDO::getBusinessScope, reqVO.getBusinessScope())
                .eqIfPresent(AdlVehicleDO::getTransportCertNo, reqVO.getTransportCertNo())
                .geIfPresent(AdlVehicleDO::getValidFrom, reqVO.getValidFrom())
                .leIfPresent(AdlVehicleDO::getValidTo, reqVO.getValidTo())
                .eqIfPresent(AdlVehicleDO::getRegionCode, reqVO.getRegionCode())
                .eqIfPresent(AdlVehicleDO::getStatus, reqVO.getStatus()));
    }

    /**
     * 批量根据车牌号查询车辆
     */
    default List<AdlVehicleDO> selectListByPlateNos(Collection<String> plateNos) {
        return selectList(new LambdaQueryWrapperX<AdlVehicleDO>()
                .in(AdlVehicleDO::getPlateNo, plateNos));
    }

    /**
     * 车辆总数（未删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_vehicle_new WHERE deleted = 0")
    Long selectTotalCount();

    /**
     * 本月新增（未删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_vehicle_new " +
            "WHERE deleted = 0 AND DATE_FORMAT(create_time, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')")
    Long selectAddedCount();

    /**
     * 本月减少（逻辑删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_vehicle_new " +
            "WHERE deleted = 1 AND DATE_FORMAT(update_time, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')")
    Long selectRemovedCount();

}