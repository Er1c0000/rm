package top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;

/**
 * 驾驶员信誉信息统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadRatedDriverMapper extends BaseMapperX<StadRatedDriverDO> {

    default PageResult<StadRatedDriverDO> selectPage(StadRatedDriverPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadRatedDriverDO>()
                .eqIfPresent(StadRatedDriverDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadRatedDriverDO::getLicenseId, reqVO.getLicenseId())
                .eqIfPresent(StadRatedDriverDO::getLevel, reqVO.getLevel())
                .betweenIfPresent(StadRatedDriverDO::getTestDate, reqVO.getTestDate())
                .eqIfPresent(StadRatedDriverDO::getTestDepartment, reqVO.getTestDepartment())
                .eqIfPresent(StadRatedDriverDO::getReserved, reqVO.getReserved())
                .betweenIfPresent(StadRatedDriverDO::getInsertTime, reqVO.getInsertTime())
                .betweenIfPresent(StadRatedDriverDO::getModifyTime, reqVO.getModifyTime())
                .likeIfPresent(StadRatedDriverDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadRatedDriverDO::getOnArea, reqVO.getOnArea())
                .likeIfPresent(StadRatedDriverDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadRatedDriverDO::getCertificateNo, reqVO.getCertificateNo())
                .orderByDesc(StadRatedDriverDO::getId));
    }

}