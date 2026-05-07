package top.rangming.nrv.module.nrv.admin.dal.mysql.stadCompany;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyBaseRunMonthDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;

/**
 * 平台基本运行情况月 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadCompanyBaseRunMonthMapper extends BaseMapperX<StadCompanyBaseRunMonthDO> {

    default PageResult<StadCompanyBaseRunMonthDO> selectPage(StadCompanyBaseRunMonthPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadCompanyBaseRunMonthDO>()
                .eqIfPresent(StadCompanyBaseRunMonthDO::getShowMonth, reqVO.getShowMonth())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getBusinessScope, reqVO.getBusinessScope())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllAllowCompanyCount, reqVO.getAllAllowCompanyCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAddAllowCompanyCount, reqVO.getAddAllowCompanyCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAddAllowCompanyNames, reqVO.getAddAllowCompanyNames())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllAllowDriverCount, reqVO.getAllAllowDriverCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getApplyingDriverCount, reqVO.getApplyingDriverCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllAllowVehicleCount, reqVO.getAllAllowVehicleCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getApplyingVehicleCount, reqVO.getApplyingVehicleCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getCompanyCount, reqVO.getCompanyCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getDriverCount, reqVO.getDriverCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getVehicleCount, reqVO.getVehicleCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllowDriverCount, reqVO.getAllowDriverCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllowVehicleCount, reqVO.getAllowVehicleCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllowDriverOrderCount, reqVO.getAllowDriverOrderCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllowVehicleOrderCount, reqVO.getAllowVehicleOrderCount())
                .eqIfPresent(StadCompanyBaseRunMonthDO::getAllAllowOrderCount, reqVO.getAllAllowOrderCount())
                .betweenIfPresent(StadCompanyBaseRunMonthDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadCompanyBaseRunMonthDO::getId));
    }

}