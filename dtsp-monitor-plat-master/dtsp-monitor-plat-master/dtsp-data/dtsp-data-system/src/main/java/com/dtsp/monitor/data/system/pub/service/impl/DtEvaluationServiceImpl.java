package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtEvaluation;
import com.dtsp.monitor.data.system.pub.mapper.DtEvaluationMapper;
import com.dtsp.monitor.data.system.pub.service.IDtEvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @version 1.8
 * @注释  评价信息Service业务层处理
 * @Author liuchuanping
 * @Date 2024-07-18 10:45
 */
@Service
public class DtEvaluationServiceImpl extends ServiceImpl<DtEvaluationMapper,DtEvaluation> implements IDtEvaluationService {

    @Autowired
    private DtEvaluationMapper dtEvaluationMapper;


    /**
     * @Author liuchuanping
     * @Date 2024/07/18 10:42
     * @Param id 评价信息主键
     * @return 评价信息列
     **/
    @Override
    public DtEvaluation selectDtEvaluationById(Long id) {
        return dtEvaluationMapper.selectDtEvaluationById(id);
    }


    /**
     * @Author liuchuanping
     * @Description //TODO 查询所有评价信息列表
     * @Date 2024/07/18 10:09
     **/
    @Override
    public List<DtEvaluation> selectDtEvaluationList(DtEvaluation dtEvaluation) {
        return dtEvaluationMapper.selectDtEvaluationList(dtEvaluation);
    }

    /**
     * 新增评价信息
     *
     * @param dtEvaluation 评价信息
     * @return 结果
     */
    @Override
    public int insertDtEvaluation(DtEvaluation dtEvaluation) {
        return dtEvaluationMapper.insertDtEvaluation(dtEvaluation);
    }

    /**
     * 修改评价信息
     *
     * @param dtEvaluation 评价信息
     * @return 结果
     */
    @Override
    public int updateDtEvaluation(DtEvaluation dtEvaluation) {
        return dtEvaluationMapper.updateDtEvaluation(dtEvaluation);
    }

    /**
     * 批量删除评价信息
     *
     * @param ids 需要删除的评价信息主键
     * @return 结果
     */
    @Override
    public int deleteDtEvaluationByIds(String ids) {
        return dtEvaluationMapper.deleteDtEvaluationByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除评价信息信息
     *
     * @param id 评价信息主键
     * @return 结果
     */
    @Override
    public int deleteDtEvaluationById(Long id) {
        return dtEvaluationMapper.deleteDtEvaluationById(id);
    }

    @Override
    public List<DtEvaluation> evaluationquery(String inscode, String startDate, String endDate) {
        return dtEvaluationMapper.evaluationquery(inscode,startDate,endDate);
    }
}
