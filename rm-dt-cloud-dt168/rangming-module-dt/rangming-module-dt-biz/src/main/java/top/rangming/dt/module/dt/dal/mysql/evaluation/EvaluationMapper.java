package top.rangming.dt.module.dt.dal.mysql.evaluation;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.evaluation.EvaluationDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.evaluation.vo.*;

/**
 * 评价信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
public interface EvaluationMapper extends BaseMapperX<EvaluationDO> {

    default PageResult<EvaluationDO> selectPage(EvaluationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EvaluationDO>()
                .eqIfPresent(EvaluationDO::getInscode, reqVO.getInscode())
                .likeIfPresent(EvaluationDO::getSchoolName, reqVO.getSchoolName())
                .eqIfPresent(EvaluationDO::getStunum, reqVO.getStunum())
                .eqIfPresent(EvaluationDO::getEvalobject, reqVO.getEvalobject())
                .eqIfPresent(EvaluationDO::getType, reqVO.getType())
                .eqIfPresent(EvaluationDO::getOverall, reqVO.getOverall())
                .eqIfPresent(EvaluationDO::getPart, reqVO.getPart())
                .betweenIfPresent(EvaluationDO::getEvaluatetime, reqVO.getEvaluatetime())
                .eqIfPresent(EvaluationDO::getSrvmanner, reqVO.getSrvmanner())
                .eqIfPresent(EvaluationDO::getTeachlevel, reqVO.getTeachlevel())

                .eqIfPresent(EvaluationDO::getCreateBy, reqVO.getCreateBy())
                .eqIfPresent(EvaluationDO::getUpdateBy, reqVO.getUpdateBy())
                .orderByDesc(EvaluationDO::getId));
    }

}