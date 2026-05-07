package top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverMonthRevenueDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;

/**
 * 驾驶员月营收情况统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadDriverMonthRevenueMapper extends BaseMapperX<StadDriverMonthRevenueDO> {

    default PageResult<StadDriverMonthRevenueDO> selectPage(StadDriverMonthRevenuePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadDriverMonthRevenueDO>()
                .betweenIfPresent(StadDriverMonthRevenueDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadDriverMonthRevenueDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadDriverMonthRevenueDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadDriverMonthRevenueDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadDriverMonthRevenueDO::getLicenseId, reqVO.getLicenseId())
                .eqIfPresent(StadDriverMonthRevenueDO::getIsAllowPerson, reqVO.getIsAllowPerson())
                .eqIfPresent(StadDriverMonthRevenueDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadDriverMonthRevenueDO::getDriveMile, reqVO.getDriveMile())
                .betweenIfPresent(StadDriverMonthRevenueDO::getDriveTime, reqVO.getDriveTime())
                .eqIfPresent(StadDriverMonthRevenueDO::getFactPrice, reqVO.getFactPrice()));
//                .betweenIfPresent(StadDriverMonthRevenueDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(StadDriverMonthRevenueDO::getId));
    }

}