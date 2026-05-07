package top.rangming.gs.dt169.dal.mysql.qualityevaluation;

import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.dt169.controller.admin.qualityevaluation.vo.QualityEvaluationPageReqVO;
import top.rangming.gs.dt169.dal.dataobject.qualityevaluation.QualityEvaluationDO;
import org.apache.ibatis.annotations.Mapper;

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