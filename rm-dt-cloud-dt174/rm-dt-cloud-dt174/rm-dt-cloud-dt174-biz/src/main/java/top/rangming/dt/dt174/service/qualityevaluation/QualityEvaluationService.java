package top.rangming.dt.dt174.service.qualityevaluation;

import javax.validation.*;
import top.rangming.dt.dt174.controller.admin.qualityevaluation.vo.PassRateReqVO;
import top.rangming.dt.dt174.controller.admin.qualityevaluation.vo.PassRateRespVO;
import top.rangming.dt.dt174.controller.admin.qualityevaluation.vo.QualityEvaluationPageReqVO;
import top.rangming.dt.dt174.controller.admin.qualityevaluation.vo.QualityEvaluationSaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.qualityevaluation.QualityEvaluationDO;
import top.rangming.dt.framework.common.pojo.PageResult;

/**
 * 质量信誉考核 Service 接口
 *
 * @author adminRm01
 */
public interface QualityEvaluationService {

    /**
     * 创建质量信誉考核
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createQualityEvaluation(@Valid QualityEvaluationSaveReqVO createReqVO);

    /**
     * 更新质量信誉考核
     *
     * @param updateReqVO 更新信息
     */
    void updateQualityEvaluation(@Valid QualityEvaluationSaveReqVO updateReqVO);

    /**
     * 删除质量信誉考核
     *
     * @param id 编号
     */
    void deleteQualityEvaluation(Integer id);

    /**
     * 获得质量信誉考核
     *
     * @param id 编号
     * @return 质量信誉考核
     */
    QualityEvaluationDO getQualityEvaluation(Integer id);

    /**
     * 获得质量信誉考核分页
     *
     * @param pageReqVO 分页查询
     * @return 质量信誉考核分页
     */
    PageResult<QualityEvaluationDO> getQualityEvaluationPage(QualityEvaluationPageReqVO pageReqVO);


    // 新增方法：按驾校和月份查询通过率
    PassRateRespVO getPassRateBySchoolAndMonths(PassRateReqVO reqVO);

}