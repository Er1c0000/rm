package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDailyReportRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo.*;

/**
 * 支付日表以天，域和企业为维度统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadOperatePayDayMapper extends BaseMapperX<StadOperatePayDayDO> {

    default PageResult<StadOperatePayDayDO> selectPage(StadOperatePayDayPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadOperatePayDayDO>()
                .betweenIfPresent(StadOperatePayDayDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadOperatePayDayDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadOperatePayDayDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadOperatePayDayDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadOperatePayDayDO::getIsAllowCompany, reqVO.getIsAllowCompany())
                .eqIfPresent(StadOperatePayDayDO::getAllSumVehicleCount, reqVO.getAllSumVehicleCount())
                .eqIfPresent(StadOperatePayDayDO::getAllowVehicleCount, reqVO.getAllowVehicleCount())
                .eqIfPresent(StadOperatePayDayDO::getNoAllowVehicleCount, reqVO.getNoAllowVehicleCount())
                .eqIfPresent(StadOperatePayDayDO::getAllSumDriverCount, reqVO.getAllSumDriverCount())
                .eqIfPresent(StadOperatePayDayDO::getAllowDriverCount, reqVO.getAllowDriverCount())
                .eqIfPresent(StadOperatePayDayDO::getNoAllowDriverCount, reqVO.getNoAllowDriverCount())
                .eqIfPresent(StadOperatePayDayDO::getAllOrderCount, reqVO.getAllOrderCount())
                .eqIfPresent(StadOperatePayDayDO::getAllowAllOrderCount, reqVO.getAllowAllOrderCount())
                .eqIfPresent(StadOperatePayDayDO::getAllNoAllowOrderCount, reqVO.getAllNoAllowOrderCount())
                .eqIfPresent(StadOperatePayDayDO::getAllowDriverOrderCount, reqVO.getAllowDriverOrderCount())
                .eqIfPresent(StadOperatePayDayDO::getAllowVehicleOrderCount, reqVO.getAllowVehicleOrderCount())
                .eqIfPresent(StadOperatePayDayDO::getAllFactPrice, reqVO.getAllFactPrice())
                .eqIfPresent(StadOperatePayDayDO::getAllWaitMile, reqVO.getAllWaitMile())
                .eqIfPresent(StadOperatePayDayDO::getAllDriveMile, reqVO.getAllDriveMile())
                .betweenIfPresent(StadOperatePayDayDO::getAllDriveTime, reqVO.getAllDriveTime())
                .eqIfPresent(StadOperatePayDayDO::getAllBaseVehicleCount, reqVO.getAllBaseVehicleCount())
                .eqIfPresent(StadOperatePayDayDO::getAllCancelOrderCount, reqVO.getAllCancelOrderCount())
                .eqIfPresent(StadOperatePayDayDO::getAllDayVehicleCount, reqVO.getAllDayVehicleCount())
                .eqIfPresent(StadOperatePayDayDO::getAllowVehicleFactPrice, reqVO.getAllowVehicleFactPrice())
                .eqIfPresent(StadOperatePayDayDO::getNoAllowVehicleFactPrice, reqVO.getNoAllowVehicleFactPrice())
                .betweenIfPresent(StadOperatePayDayDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadOperatePayDayDO::getId));
    }

    List<StadOperatePayDayDO> selectByDistrictAndDateRange(@Param("distractCodes") String distractCodes, @Param("dateRange") List<String> dateRange);

    /**
     * 查询企业运营数据日报
     */
    List<StadDailyReportRespVO> selectDailyReport(@Param("distractCodes") String distractCodes, @Param("date") String date);}