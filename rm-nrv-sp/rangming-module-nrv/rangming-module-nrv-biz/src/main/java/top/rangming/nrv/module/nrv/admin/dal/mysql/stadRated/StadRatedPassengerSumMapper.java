package top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerSumDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;

/**
 * 乘客服务满意度统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadRatedPassengerSumMapper extends BaseMapperX<StadRatedPassengerSumDO> {

    default PageResult<StadRatedPassengerSumDO> selectPage(StadRatedPassengerSumPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadRatedPassengerSumDO>()
                .eqIfPresent(StadRatedPassengerSumDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadRatedPassengerSumDO::getCompanyId, reqVO.getCompanyId())
                .betweenIfPresent(StadRatedPassengerSumDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadRatedPassengerSumDO::getServiceScore0, reqVO.getServiceScore0())
                .eqIfPresent(StadRatedPassengerSumDO::getServiceScore1, reqVO.getServiceScore1())
                .eqIfPresent(StadRatedPassengerSumDO::getServiceScore2, reqVO.getServiceScore2())
                .eqIfPresent(StadRatedPassengerSumDO::getDriverScore0, reqVO.getDriverScore0())
                .eqIfPresent(StadRatedPassengerSumDO::getDriverScore1, reqVO.getDriverScore1())
                .eqIfPresent(StadRatedPassengerSumDO::getDriverScore2, reqVO.getDriverScore2())
                .eqIfPresent(StadRatedPassengerSumDO::getVehicleScore0, reqVO.getVehicleScore0())
                .eqIfPresent(StadRatedPassengerSumDO::getVehicleScore1, reqVO.getVehicleScore1())
                .eqIfPresent(StadRatedPassengerSumDO::getVehicleScore2, reqVO.getVehicleScore2())
//                .betweenIfPresent(StadRatedPassengerSumDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadRatedPassengerSumDO::getId));
    }

}