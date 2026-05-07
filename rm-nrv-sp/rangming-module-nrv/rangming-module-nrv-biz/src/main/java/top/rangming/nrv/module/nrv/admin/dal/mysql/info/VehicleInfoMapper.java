package top.rangming.nrv.module.nrv.admin.dal.mysql.info;

import java.util.*;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo.VehicleInfoPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.DetailBaseDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.DetailInsuranceDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.DetailMileDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.VehicleInfoDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 网约车车辆基本信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface VehicleInfoMapper extends BaseMapperX<VehicleInfoDO> {

    default PageResult<VehicleInfoDO> selectPage(VehicleInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VehicleInfoDO>()
                .eqIfPresent(VehicleInfoDO::getId, reqVO.getId())
                .inIfPresent(VehicleInfoDO::getCompanyId, reqVO.getCompanyIds())
                .eqIfPresent(VehicleInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(VehicleInfoDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(VehicleInfoDO::getPlateColor, reqVO.getPlateColor())
                .eqIfPresent(VehicleInfoDO::getSeats, reqVO.getSeats())
                .eqIfPresent(VehicleInfoDO::getBrand, reqVO.getBrand())
                .eqIfPresent(VehicleInfoDO::getModel, reqVO.getModel())
                .eqIfPresent(VehicleInfoDO::getVehicleType, reqVO.getVehicleType())
                .likeIfPresent(VehicleInfoDO::getOwnerName, reqVO.getOwnerName())
                .eqIfPresent(VehicleInfoDO::getVehicleColor, reqVO.getVehicleColor())
                .eqIfPresent(VehicleInfoDO::getEngineId, reqVO.getEngineId())
                .eqIfPresent(VehicleInfoDO::getVin, reqVO.getVin())
                .eqIfPresent(VehicleInfoDO::getCertifyDateA, reqVO.getCertifyDateA())
                .eqIfPresent(VehicleInfoDO::getFuelType, reqVO.getFuelType())
                .eqIfPresent(VehicleInfoDO::getEngineDisplace, reqVO.getEngineDisplace())
                .eqIfPresent(VehicleInfoDO::getPhotoId, reqVO.getPhotoId())
                .eqIfPresent(VehicleInfoDO::getCertificate, reqVO.getCertificate())
                .eqIfPresent(VehicleInfoDO::getTransAgency, reqVO.getTransAgency())
                .eqIfPresent(VehicleInfoDO::getTransArea, reqVO.getTransArea())
                .eqIfPresent(VehicleInfoDO::getTransDateStart, reqVO.getTransDateStart())
                .eqIfPresent(VehicleInfoDO::getTransDateStop, reqVO.getTransDateStop())
                .eqIfPresent(VehicleInfoDO::getCertifyDateB, reqVO.getCertifyDateB())
                .eqIfPresent(VehicleInfoDO::getFixState, reqVO.getFixState())
                .eqIfPresent(VehicleInfoDO::getNextFixDate, reqVO.getNextFixDate())
                .eqIfPresent(VehicleInfoDO::getCheckState, reqVO.getCheckState())
                .eqIfPresent(VehicleInfoDO::getFeePrintId, reqVO.getFeePrintId())
                .eqIfPresent(VehicleInfoDO::getGpsBrand, reqVO.getGpsBrand())
                .eqIfPresent(VehicleInfoDO::getGpsModel, reqVO.getGpsModel())
                .eqIfPresent(VehicleInfoDO::getGpsImei, reqVO.getGpsImei())
                .eqIfPresent(VehicleInfoDO::getGpsInstallDate, reqVO.getGpsInstallDate())
                .eqIfPresent(VehicleInfoDO::getRegisterDate, reqVO.getRegisterDate())
                .eqIfPresent(VehicleInfoDO::getCommercialType, reqVO.getCommercialType())
                .eqIfPresent(VehicleInfoDO::getFareType, reqVO.getFareType())
                .eqIfPresent(VehicleInfoDO::getState, reqVO.getState())
                .eqIfPresent(VehicleInfoDO::getFlag, reqVO.getFlag())
                .eqIfPresent(VehicleInfoDO::getIsAllow, reqVO.getIsAllow())
                .eqIfPresent(VehicleInfoDO::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(VehicleInfoDO::getReserved, reqVO.getReserved())
                .eqIfPresent(VehicleInfoDO::getInsertTime, reqVO.getInsertTime())
                .eqIfPresent(VehicleInfoDO::getModifyTime, reqVO.getModifyTime())
                .orderByDesc(VehicleInfoDO::getId));
    }
    @Select("select * from base_info_vehicle where company_id = #{companyId} and vehicle_no = #{vehicleNo}")
    DetailBaseDO selDB(@Param("companyId") String companyId, @Param("vehicleNo") String vehicleNo);

    @Select("select * from base_info_vehicle_insurance where company_id = #{companyId} and vehicle_no = #{vehicleNo}")
    List<DetailInsuranceDO> selDI(@Param("companyId") String companyId, @Param("vehicleNo") String vehicleNo);

    @Select("select * from base_info_vehicle_total_mile where company_id = #{companyId} and vehicle_no = #{vehicleNo}")
    List<DetailMileDO> selDm(@Param("companyId") String companyId, @Param("vehicleNo") String vehicleNo);

}