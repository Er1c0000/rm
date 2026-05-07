package top.rangming.nrv.module.nrv.admin.dal.mysql.stadOperate;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDailyReportRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayMonthDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo.*;

/**
 * 城市支付订单月数据统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadOperatePayMonthMapper extends BaseMapperX<StadOperatePayMonthDO> {

    default PageResult<StadOperatePayMonthDO> selectPage(StadOperatePayMonthPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadOperatePayMonthDO>()
                .betweenIfPresent(StadOperatePayMonthDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadOperatePayMonthDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadOperatePayMonthDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadOperatePayMonthDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadOperatePayMonthDO::getIsAllowCompany, reqVO.getIsAllowCompany())
                .eqIfPresent(StadOperatePayMonthDO::getAllSumVehicleCount, reqVO.getAllSumVehicleCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllowVehicleCount, reqVO.getAllowVehicleCount())
                .eqIfPresent(StadOperatePayMonthDO::getNoAllowVehicleCount, reqVO.getNoAllowVehicleCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllSumDriverCount, reqVO.getAllSumDriverCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllowDriverCount, reqVO.getAllowDriverCount())
                .eqIfPresent(StadOperatePayMonthDO::getNoAllowDriverCount, reqVO.getNoAllowDriverCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllOrderCount, reqVO.getAllOrderCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllowAllOrderCount, reqVO.getAllowAllOrderCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllNoAllowOrderCount, reqVO.getAllNoAllowOrderCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllowDriverOrderCount, reqVO.getAllowDriverOrderCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllowVehicleOrderCount, reqVO.getAllowVehicleOrderCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllFactPrice, reqVO.getAllFactPrice())
                .eqIfPresent(StadOperatePayMonthDO::getAllWaitMile, reqVO.getAllWaitMile())
                .eqIfPresent(StadOperatePayMonthDO::getAllDriveMile, reqVO.getAllDriveMile())
                .betweenIfPresent(StadOperatePayMonthDO::getAllDriveTime, reqVO.getAllDriveTime())
                .eqIfPresent(StadOperatePayMonthDO::getAllBaseVehicleCount, reqVO.getAllBaseVehicleCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllCancelOrderCount, reqVO.getAllCancelOrderCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllDayVehicleCount, reqVO.getAllDayVehicleCount())
                .eqIfPresent(StadOperatePayMonthDO::getAllowVehicleFactPrice, reqVO.getAllowVehicleFactPrice())
                .eqIfPresent(StadOperatePayMonthDO::getNoAllowVehicleFactPrice, reqVO.getNoAllowVehicleFactPrice())
                .betweenIfPresent(StadOperatePayMonthDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadOperatePayMonthDO::getId));
    }

    List<StadOperatePayDayDO> selectByDistrictAndDateRange(@Param("distractCodes") String distractCodes, @Param("dateRange") List<String> dateRange);


    List<StadDailyReportRespVO> selectMonthlyReport(@Param("distractCodes") String distractCodes, @Param("date") String date);

    List<StadDailyReportRespVO> selectYearlyReport(@Param("distractCodes") String distractCodes, @Param("date") String date);
}