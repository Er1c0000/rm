package top.rangming.dt.module.dt.dal.mysql.accident;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.accident.AccidentDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.accident.vo.*;

/**
 * 交通违法和事故 Mapper
 *
 * @author adminRm01
 */
@Mapper
public interface AccidentMapper extends BaseMapperX<AccidentDO> {

    default PageResult<AccidentDO> selectPage(AccidentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AccidentDO>()
                .likeIfPresent(AccidentDO::getSchoolShortName, reqVO.getSchoolShortName())
                .eqIfPresent(AccidentDO::getNumOfPeople, reqVO.getNumOfPeople())
                .eqIfPresent(AccidentDO::getNumOfViolation, reqVO.getNumOfViolation())
                .eqIfPresent(AccidentDO::getNumOfAccident, reqVO.getNumOfAccident())
                .eqIfPresent(AccidentDO::getRateOfViolation, reqVO.getRateOfViolation())
                .eqIfPresent(AccidentDO::getRateOfAccident, reqVO.getRateOfAccident())
                .eqIfPresent(AccidentDO::getMonth, reqVO.getMonth())
                .orderByDesc(AccidentDO::getId));
    }

}