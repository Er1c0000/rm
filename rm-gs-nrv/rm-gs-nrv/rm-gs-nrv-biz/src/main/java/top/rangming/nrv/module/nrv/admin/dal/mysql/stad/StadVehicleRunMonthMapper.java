package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleMonthRevenueDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;

import java.util.List;
import java.util.Map;

/**
 * 车辆月营收情况统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadVehicleRunMonthMapper extends BaseMapperX<StadVehicleMonthRevenueDO> {

    default PageResult<StadVehicleMonthRevenueDO> selectPage(StadVehicleMonthRevenuePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadVehicleMonthRevenueDO>()
                .betweenIfPresent(StadVehicleMonthRevenueDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadVehicleMonthRevenueDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadVehicleMonthRevenueDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadVehicleMonthRevenueDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(StadVehicleMonthRevenueDO::getIsAllowVehicle, reqVO.getIsAllowVehicle())
                .eqIfPresent(StadVehicleMonthRevenueDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadVehicleMonthRevenueDO::getDriveMile, reqVO.getDriveMile())
                .betweenIfPresent(StadVehicleMonthRevenueDO::getDriveTime, reqVO.getDriveTime())
                .eqIfPresent(StadVehicleMonthRevenueDO::getFactPrice, reqVO.getFactPrice()));
//                .betweenIfPresent(StadVehicleMonthRevenueDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(StadVehicleMonthRevenueDO::getId));
    }

    @MapKey("month")
    List<Map<String, Object>> selectByDistractCodeAndCompanyIdAndAllowType(@Param("distractCodes") String distractCodes,
                                                                           @Param("companyId") String companyId,
                                                                           @Param("allowType") Integer allowType,
                                                                           @Param("tableName") String tableName);
}