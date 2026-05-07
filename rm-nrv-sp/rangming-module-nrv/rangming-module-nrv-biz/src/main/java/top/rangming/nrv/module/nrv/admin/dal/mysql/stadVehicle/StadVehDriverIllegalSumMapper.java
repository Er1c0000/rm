package top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehDriverIllegalSumDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;

/**
 * 非法驾驶员数和车辆数统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadVehDriverIllegalSumMapper extends BaseMapperX<StadVehDriverIllegalSumDO> {

    default PageResult<StadVehDriverIllegalSumDO> selectPage(StadVehDriverIllegalSumPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadVehDriverIllegalSumDO>()
                .betweenIfPresent(StadVehDriverIllegalSumDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadVehDriverIllegalSumDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadVehDriverIllegalSumDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadVehDriverIllegalSumDO::getVehicleCount, reqVO.getVehicleCount())
                .eqIfPresent(StadVehDriverIllegalSumDO::getDriverCount, reqVO.getDriverCount())
//                .betweenIfPresent(StadVehDriverIllegalSumDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadVehDriverIllegalSumDO::getId));
    }

}