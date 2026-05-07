package top.rangming.dt.dt174.service.evaluation;

import javax.validation.*;
import top.rangming.dt.dt174.controller.admin.evaluation.vo.EvaluationPageReqVO;
import top.rangming.dt.dt174.controller.admin.evaluation.vo.EvaluationSaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.evaluation.EvaluationDO;
import top.rangming.dt.framework.common.pojo.PageResult;

/**
 * 评价信息 Service 接口
 *
 * @author adminRm01
 */
public interface EvaluationService {

    /**
     * 创建评价信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEvaluation(@Valid EvaluationSaveReqVO createReqVO);

    /**
     * 更新评价信息
     *
     * @param updateReqVO 更新信息
     */
    void updateEvaluation(@Valid EvaluationSaveReqVO updateReqVO);

    /**
     * 删除评价信息
     *
     * @param id 编号
     */
    void deleteEvaluation(Long id);

    /**
     * 获得评价信息
     *
     * @param id 编号
     * @return 评价信息
     */
    EvaluationDO getEvaluation(Long id);

    /**
     * 获得评价信息分页
     *
     * @param pageReqVO 分页查询
     * @return 评价信息分页
     */
    PageResult<EvaluationDO> getEvaluationPage(EvaluationPageReqVO pageReqVO);

}