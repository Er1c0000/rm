package top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver;


import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverDayRevenueDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;

/**
 * 驾驶员日营收情况统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadDriverDayRevenueMapper extends BaseMapperX<StadDriverDayRevenueDO> {

    default PageResult<StadDriverDayRevenueDO> selectPage(StadDriverDayRevenuePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadDriverDayRevenueDO>()
                .betweenIfPresent(StadDriverDayRevenueDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadDriverDayRevenueDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadDriverDayRevenueDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadDriverDayRevenueDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadDriverDayRevenueDO::getLicenseId, reqVO.getLicenseId())
                .eqIfPresent(StadDriverDayRevenueDO::getIsAllowPerson, reqVO.getIsAllowPerson())
                .eqIfPresent(StadDriverDayRevenueDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadDriverDayRevenueDO::getDriveMile, reqVO.getDriveMile())
                .betweenIfPresent(StadDriverDayRevenueDO::getDriveTime, reqVO.getDriveTime())
                .eqIfPresent(StadDriverDayRevenueDO::getFactPrice, reqVO.getFactPrice())
                .eqIfPresent(StadDriverDayRevenueDO::getOrderCount7, reqVO.getOrderCount7())
                .eqIfPresent(StadDriverDayRevenueDO::getDriveMile7, reqVO.getDriveMile7())
                .eqIfPresent(StadDriverDayRevenueDO::getDriveTime7, reqVO.getDriveTime7())
                .eqIfPresent(StadDriverDayRevenueDO::getFactPrice7, reqVO.getFactPrice7())
                .eqIfPresent(StadDriverDayRevenueDO::getOrderCount30, reqVO.getOrderCount30())
                .eqIfPresent(StadDriverDayRevenueDO::getDriveMile30, reqVO.getDriveMile30())
                .eqIfPresent(StadDriverDayRevenueDO::getDriveTime30, reqVO.getDriveTime30())
                .eqIfPresent(StadDriverDayRevenueDO::getFactPrice30, reqVO.getFactPrice30())
        );
//                .betweenIfPresent(StadDriverDayRevenueDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(StadDriverDayRevenueDO::getId));
    }

}