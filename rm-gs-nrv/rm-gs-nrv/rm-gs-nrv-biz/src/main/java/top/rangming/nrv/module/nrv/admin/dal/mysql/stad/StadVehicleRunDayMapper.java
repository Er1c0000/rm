package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadVehicleDayRevenueDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;

/**
 * 车辆日营收情况统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadVehicleRunDayMapper extends BaseMapperX<StadVehicleDayRevenueDO> {

    default PageResult<StadVehicleDayRevenueDO> selectPage(StadVehicleDayRevenuePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadVehicleDayRevenueDO>()
                .betweenIfPresent(StadVehicleDayRevenueDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadVehicleDayRevenueDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadVehicleDayRevenueDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadVehicleDayRevenueDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(StadVehicleDayRevenueDO::getIsAllowVehicle, reqVO.getIsAllowVehicle())
                .eqIfPresent(StadVehicleDayRevenueDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveMile, reqVO.getDriveMile())
                .betweenIfPresent(StadVehicleDayRevenueDO::getDriveTime, reqVO.getDriveTime())
                .eqIfPresent(StadVehicleDayRevenueDO::getFactPrice, reqVO.getFactPrice())
                .betweenIfPresent(StadVehicleDayRevenueDO::getOnLineTime, reqVO.getOnLineTime())
                .eqIfPresent(StadVehicleDayRevenueDO::getOrderCount7, reqVO.getOrderCount7())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveMile7, reqVO.getDriveMile7())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveTime7, reqVO.getDriveTime7())
                .eqIfPresent(StadVehicleDayRevenueDO::getFactPrice7, reqVO.getFactPrice7())
                .eqIfPresent(StadVehicleDayRevenueDO::getOrderCount30, reqVO.getOrderCount30())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveMile30, reqVO.getDriveMile30())
                .eqIfPresent(StadVehicleDayRevenueDO::getDriveTime30, reqVO.getDriveTime30())
                .eqIfPresent(StadVehicleDayRevenueDO::getFactPrice30, reqVO.getFactPrice30()));
//                .betweenIfPresent(StadVehicleDayRevenueDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(StadVehicleDayRevenueDO::getId));
    }

    @MapKey("date")
    List<Map<String, Object>> selectByDistractCodeAndCompanyIdAndAllowType(@Param("distractCodes") String distractCodes,
                                                                           @Param("companyId") String companyId,
                                                                           @Param("allowType") Integer allowType,
                                                                           @Param("currentMonthTable") String currentMonthTable,
                                                                           @Param("previousMonthTable") String previousMonthTable);
}