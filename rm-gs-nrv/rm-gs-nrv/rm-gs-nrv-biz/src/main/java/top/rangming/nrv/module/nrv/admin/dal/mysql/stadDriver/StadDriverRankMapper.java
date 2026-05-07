package top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRankDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;

/**
 * 从业人员月排名 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadDriverRankMapper extends BaseMapperX<StadDriverRankDO> {

    default PageResult<StadDriverRankDO> selectPage(StadDriverRankPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadDriverRankDO>()
                .betweenIfPresent(StadDriverRankDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadDriverRankDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(StadDriverRankDO::getName, reqVO.getName())
                .eqIfPresent(StadDriverRankDO::getOrderData, reqVO.getOrderData())
                .eqIfPresent(StadDriverRankDO::getType, reqVO.getType())
                .eqIfPresent(StadDriverRankDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadDriverRankDO::getLicenseId, reqVO.getLicenseId())
//                .betweenIfPresent(StadDriverRankDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadDriverRankDO::getId));
    }

}