package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtEvaluation;

import java.util.List;

/**
 * @version 1.8
 * @注释  评价信息Service接口
 * @Author liuchuanping
 * @Date 2024-07-18 10:05
 */
public interface IDtEvaluationService extends IService<DtEvaluation> {

    /**
     * @Author liuchuanping
     * @Date 2024/07/18 10:42
     * @Param id 评价信息主键
     * @return 评价信息列
     **/
    public DtEvaluation selectDtEvaluationById(Long id);


    /**
     * @Author liuchuanping
     * @Description //TODO 查询所有评价信息列表
     * @Date 2024/07/18 10:09
     **/
    public List<DtEvaluation> selectDtEvaluationList(DtEvaluation dtEvaluation);

    /**
     * 新增评价信息
     *
     * @param dtEvaluation 评价信息
     * @return 结果
     */
    public int insertDtEvaluation(DtEvaluation dtEvaluation);

    /**
     * 修改评价信息
     *
     * @param dtEvaluation 评价信息
     * @return 结果
     */
    public int updateDtEvaluation(DtEvaluation dtEvaluation);

    /**
     * 批量删除评价信息
     *
     * @param ids 需要删除的评价信息主键集合
     * @return 结果
     */
    public int deleteDtEvaluationByIds(String ids);

    /**
     * 删除评价信息信息
     *
     * @param id 评价信息主键
     * @return 结果
     */
    public int deleteDtEvaluationById(Long id);


    List<DtEvaluation> evaluationquery(String inscode, String startDate, String endDate);

}
