package top.rangming.gs.dt169.dal.mysql.accident;

import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.dt169.controller.admin.accident.vo.AccidentPageReqVO;
import top.rangming.gs.dt169.dal.dataobject.accident.AccidentDO;
import org.apache.ibatis.annotations.Mapper;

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