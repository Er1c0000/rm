package top.rangming.nrv.module.nrv.admin.dal.mysql.stadCompany;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyOrderAllowMonthDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;

/**
 * 订单许可情况月报 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadCompanyOrderAllowMonthMapper extends BaseMapperX<StadCompanyOrderAllowMonthDO> {

    default PageResult<StadCompanyOrderAllowMonthDO> selectPage(StadCompanyOrderAllowMonthPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadCompanyOrderAllowMonthDO>()
                .eqIfPresent(StadCompanyOrderAllowMonthDO::getShowMonth, reqVO.getShowMonth())
                .eqIfPresent(StadCompanyOrderAllowMonthDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadCompanyOrderAllowMonthDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadCompanyOrderAllowMonthDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadCompanyOrderAllowMonthDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadCompanyOrderAllowMonthDO::getVehicleAllowOrderCount, reqVO.getVehicleAllowOrderCount())
                .eqIfPresent(StadCompanyOrderAllowMonthDO::getDriverAllowOrderCount, reqVO.getDriverAllowOrderCount())
                .eqIfPresent(StadCompanyOrderAllowMonthDO::getAllAllowOrderCount, reqVO.getAllAllowOrderCount())
                .betweenIfPresent(StadCompanyOrderAllowMonthDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadCompanyOrderAllowMonthDO::getId));
    }

}