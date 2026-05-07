package top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRankMiddleDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;

/**
 * 从业人员月排名中间处理 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadDriverRankMiddleMapper extends BaseMapperX<StadDriverRankMiddleDO> {

    default PageResult<StadDriverRankMiddleDO> selectPage(StadDriverRankMiddlePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadDriverRankMiddleDO>()
                .betweenIfPresent(StadDriverRankMiddleDO::getPayDate, reqVO.getPayDate())
                .eqIfPresent(StadDriverRankMiddleDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadDriverRankMiddleDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadDriverRankMiddleDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(StadDriverRankMiddleDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadDriverRankMiddleDO::getOrderCount, reqVO.getOrderCount())
                .eqIfPresent(StadDriverRankMiddleDO::getDriveMile, reqVO.getDriveMile())
                .eqIfPresent(StadDriverRankMiddleDO::getFactPrice, reqVO.getFactPrice())
//                .betweenIfPresent(StadDriverRankMiddleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadDriverRankMiddleDO::getId));
    }

}