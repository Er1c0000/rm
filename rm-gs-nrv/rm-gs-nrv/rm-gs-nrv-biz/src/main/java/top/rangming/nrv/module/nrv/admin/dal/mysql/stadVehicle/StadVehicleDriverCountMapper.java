package top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDriverCountDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;

/**
 * 接单车辆及驾驶员数量统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadVehicleDriverCountMapper extends BaseMapperX<StadVehicleDriverCountDO> {

    default PageResult<StadVehicleDriverCountDO> selectPage(StadVehicleDriverCountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadVehicleDriverCountDO>()
                .betweenIfPresent(StadVehicleDriverCountDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadVehicleDriverCountDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadVehicleDriverCountDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadVehicleDriverCountDO::getVehicleCount, reqVO.getVehicleCount())
                .eqIfPresent(StadVehicleDriverCountDO::getAllowVehicleCount, reqVO.getAllowVehicleCount())
                .eqIfPresent(StadVehicleDriverCountDO::getNoAllowVehicleCount, reqVO.getNoAllowVehicleCount())
                .eqIfPresent(StadVehicleDriverCountDO::getDirverCount, reqVO.getDirverCount())
                .eqIfPresent(StadVehicleDriverCountDO::getAllowDirverCount, reqVO.getAllowDirverCount())
                .eqIfPresent(StadVehicleDriverCountDO::getNoAllowDirverCount, reqVO.getNoAllowDirverCount())
//                .betweenIfPresent(StadVehicleDriverCountDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadVehicleDriverCountDO::getId));
    }

}