package top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverOrderSumMonthDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;

/**
 * 驾驶员均运营情况月报 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadDriverOrderSumMonthMapper extends BaseMapperX<StadDriverOrderSumMonthDO> {

    default PageResult<StadDriverOrderSumMonthDO> selectPage(StadDriverOrderSumMonthPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadDriverOrderSumMonthDO>()
                .eqIfPresent(StadDriverOrderSumMonthDO::getShowMonth, reqVO.getShowMonth())
                .eqIfPresent(StadDriverOrderSumMonthDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(StadDriverOrderSumMonthDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadDriverOrderSumMonthDO::getAllOrderCount, reqVO.getAllOrderCount())
                .eqIfPresent(StadDriverOrderSumMonthDO::getAllDriverMile, reqVO.getAllDriverMile())
                .eqIfPresent(StadDriverOrderSumMonthDO::getAllFactPrice, reqVO.getAllFactPrice())
                .eqIfPresent(StadDriverOrderSumMonthDO::getOrderDay, reqVO.getOrderDay())
//                .betweenIfPresent(StadDriverOrderSumMonthDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(StadDriverOrderSumMonthDO::getAllowOrderCount, reqVO.getAllowOrderCount())
                .eqIfPresent(StadDriverOrderSumMonthDO::getNoAllowOrderCount, reqVO.getNoAllowOrderCount())
                .eqIfPresent(StadDriverOrderSumMonthDO::getAllowFactPrice, reqVO.getAllowFactPrice())
                .eqIfPresent(StadDriverOrderSumMonthDO::getNoAllowFactPrice, reqVO.getNoAllowFactPrice())
                .orderByDesc(StadDriverOrderSumMonthDO::getId));
    }

}