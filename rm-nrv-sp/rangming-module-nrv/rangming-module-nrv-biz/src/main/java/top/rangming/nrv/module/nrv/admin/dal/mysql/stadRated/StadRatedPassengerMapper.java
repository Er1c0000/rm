package top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;

/**
 * 乘客评价信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadRatedPassengerMapper extends BaseMapperX<StadRatedPassengerDO> {

    default PageResult<StadRatedPassengerDO> selectPage(StadRatedPassengerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadRatedPassengerDO>()
                .eqIfPresent(StadRatedPassengerDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadRatedPassengerDO::getOrderId, reqVO.getOrderId())
                .betweenIfPresent(StadRatedPassengerDO::getEvaluateTime, reqVO.getEvaluateTime())
                .eqIfPresent(StadRatedPassengerDO::getServiceScore, reqVO.getServiceScore())
                .eqIfPresent(StadRatedPassengerDO::getDriverScore, reqVO.getDriverScore())
                .eqIfPresent(StadRatedPassengerDO::getVehicleScore, reqVO.getVehicleScore())
                .eqIfPresent(StadRatedPassengerDO::getDetail, reqVO.getDetail())
                .eqIfPresent(StadRatedPassengerDO::getReserved, reqVO.getReserved())
                .betweenIfPresent(StadRatedPassengerDO::getInsertTime, reqVO.getInsertTime())
                .betweenIfPresent(StadRatedPassengerDO::getModifyTime, reqVO.getModifyTime())
                .eqIfPresent(StadRatedPassengerDO::getOnArea, reqVO.getOnArea())
                .likeIfPresent(StadRatedPassengerDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadRatedPassengerDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(StadRatedPassengerDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadRatedPassengerDO::getCertificate, reqVO.getCertificate())
                .eqIfPresent(StadRatedPassengerDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(StadRatedPassengerDO::getCertificateNo, reqVO.getCertificateNo())
                .orderByDesc(StadRatedPassengerDO::getId));
    }

}