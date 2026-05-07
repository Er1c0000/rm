package top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverPunishDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;

/**
 * 驾驶员处罚信息统计 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadRatedDriverPunishMapper extends BaseMapperX<StadRatedDriverPunishDO> {

    default PageResult<StadRatedDriverPunishDO> selectPage(StadRatedDriverPunishPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadRatedDriverPunishDO>()
                .eqIfPresent(StadRatedDriverPunishDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadRatedDriverPunishDO::getLicenseId, reqVO.getLicenseId())
                .betweenIfPresent(StadRatedDriverPunishDO::getPunishTime, reqVO.getPunishTime())
                .eqIfPresent(StadRatedDriverPunishDO::getPunishReason, reqVO.getPunishReason())
                .eqIfPresent(StadRatedDriverPunishDO::getPunishResult, reqVO.getPunishResult())
                .eqIfPresent(StadRatedDriverPunishDO::getReserved, reqVO.getReserved())
                .betweenIfPresent(StadRatedDriverPunishDO::getInsertTime, reqVO.getInsertTime())
                .betweenIfPresent(StadRatedDriverPunishDO::getModifyTime, reqVO.getModifyTime())
                .likeIfPresent(StadRatedDriverPunishDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadRatedDriverPunishDO::getOnArea, reqVO.getOnArea())
                .likeIfPresent(StadRatedDriverPunishDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadRatedDriverPunishDO::getCertificateNo, reqVO.getCertificateNo())
                .orderByDesc(StadRatedDriverPunishDO::getId));
    }

}