package top.rangming.nrv.module.nrv.admin.dal.mysql.stadAdl;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlCompanyVehicleDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;

/**
 * 平台许可车辆数汇总 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadAdlCompanyVehicleMapper extends BaseMapperX<StadAdlCompanyVehicleDO> {

    default PageResult<StadAdlCompanyVehicleDO> selectPage(StadAdlCompanyVehiclePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadAdlCompanyVehicleDO>()
                .betweenIfPresent(StadAdlCompanyVehicleDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadAdlCompanyVehicleDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadAdlCompanyVehicleDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadAdlCompanyVehicleDO::getVehicleCount, reqVO.getVehicleCount())
//                .betweenIfPresent(StadAdlCompanyVehicleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadAdlCompanyVehicleDO::getId));
    }

}