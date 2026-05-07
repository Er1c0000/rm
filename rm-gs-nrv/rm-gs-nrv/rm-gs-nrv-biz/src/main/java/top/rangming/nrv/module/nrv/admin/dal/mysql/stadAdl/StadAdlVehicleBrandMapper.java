package top.rangming.nrv.module.nrv.admin.dal.mysql.stadAdl;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlVehicleBrandDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;

/**
 * 新增审批车辆品牌数量 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadAdlVehicleBrandMapper extends BaseMapperX<StadAdlVehicleBrandDO> {

    default PageResult<StadAdlVehicleBrandDO> selectPage(StadAdlVehicleBrandPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadAdlVehicleBrandDO>()
                .betweenIfPresent(StadAdlVehicleBrandDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadAdlVehicleBrandDO::getBrand, reqVO.getBrand())
                .eqIfPresent(StadAdlVehicleBrandDO::getBrandCount, reqVO.getBrandCount())
//                .betweenIfPresent(StadAdlVehicleBrandDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadAdlVehicleBrandDO::getId));
    }

}