package top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverCompanyOrderSumMonthDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;

/**
 * 以企业维度的驾驶员均运营情况月报 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadDriverCompanyOrderSumMonthMapper extends BaseMapperX<StadDriverCompanyOrderSumMonthDO> {

    default PageResult<StadDriverCompanyOrderSumMonthDO> selectPage(StadDriverCompanyOrderSumMonthPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadDriverCompanyOrderSumMonthDO>()
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getShowMonth, reqVO.getShowMonth())
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(StadDriverCompanyOrderSumMonthDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getAllOrderCount, reqVO.getAllOrderCount())
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getAllDriverMile, reqVO.getAllDriverMile())
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getAllFactPrice, reqVO.getAllFactPrice())
                .eqIfPresent(StadDriverCompanyOrderSumMonthDO::getOrderDay, reqVO.getOrderDay())
//                .betweenIfPresent(StadDriverCompanyOrderSumMonthDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadDriverCompanyOrderSumMonthDO::getId));
    }

}