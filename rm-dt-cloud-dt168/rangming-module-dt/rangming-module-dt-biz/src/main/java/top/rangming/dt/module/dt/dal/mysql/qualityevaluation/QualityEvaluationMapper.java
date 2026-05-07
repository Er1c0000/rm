package top.rangming.dt.module.dt.dal.mysql.qualityevaluation;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.qualityevaluation.QualityEvaluationDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo.*;

/**
 * 质量信誉考核 Mapper
 *
 * @author adminRm01
 */
@Mapper
public interface QualityEvaluationMapper extends BaseMapperX<QualityEvaluationDO> {

    default PageResult<QualityEvaluationDO> selectPage(QualityEvaluationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<QualityEvaluationDO>()
                .likeIfPresent(QualityEvaluationDO::getSchoolShortName, reqVO.getSchoolShortName())
                .eqIfPresent(QualityEvaluationDO::getMonth, reqVO.getMonth())
                .eqIfPresent(QualityEvaluationDO::getNumOfExaminer, reqVO.getNumOfExaminer())
                .eqIfPresent(QualityEvaluationDO::getNumOfPasser, reqVO.getNumOfPasser())
                .eqIfPresent(QualityEvaluationDO::getPassRate, reqVO.getPassRate())
                .eqIfPresent(QualityEvaluationDO::getType, reqVO.getType())
                .eqIfPresent(QualityEvaluationDO::getSchoolId, reqVO.getSchoolId())
                // 新增：支持按多个schoolId查询
                .inIfPresent(QualityEvaluationDO::getSchoolId, reqVO.getSchoolIds())
                .orderByDesc(QualityEvaluationDO::getId));
    }

}