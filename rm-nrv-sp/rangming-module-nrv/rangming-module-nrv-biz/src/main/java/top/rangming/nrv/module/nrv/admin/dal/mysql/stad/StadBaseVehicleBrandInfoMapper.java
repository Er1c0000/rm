package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadBase.StadBaseVehicleBrandInfoDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo.*;

/**
 * 平台车辆品牌统计分析月 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadBaseVehicleBrandInfoMapper extends BaseMapperX<StadBaseVehicleBrandInfoDO> {

    default PageResult<StadBaseVehicleBrandInfoDO> selectPage(StadBaseVehicleBrandInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadBaseVehicleBrandInfoDO>()
                .betweenIfPresent(StadBaseVehicleBrandInfoDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadBaseVehicleBrandInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadBaseVehicleBrandInfoDO::getType, reqVO.getType())
                .eqIfPresent(StadBaseVehicleBrandInfoDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadBaseVehicleBrandInfoDO::getBrandName, reqVO.getBrandName())
                .eqIfPresent(StadBaseVehicleBrandInfoDO::getBrandCount, reqVO.getBrandCount())
//                .betweenIfPresent(StadBaseVehicleBrandInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadBaseVehicleBrandInfoDO::getId));
    }

    List<StadBaseVehicleBrandInfoDO> selectByTypeAndAddress(@Param("type") Integer type, @Param("address") String address);
}