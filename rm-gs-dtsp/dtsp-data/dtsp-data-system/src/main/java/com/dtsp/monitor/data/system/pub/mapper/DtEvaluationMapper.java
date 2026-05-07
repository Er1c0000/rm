package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtEvaluation;
import feign.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @version 1.8
 * @注释 评价信息Mapper接口
 * @Author liuchuanping
 * @Date 2024-07-18 10:58
 */
@Repository
public interface DtEvaluationMapper extends BaseMapper<DtEvaluation> {
    /**
     * 查询评价信息
     *
     * @param id 评价信息主键
     * @return 评价信息
     */
    public DtEvaluation selectDtEvaluationById(Long id);

    /**
     * 查询评价信息列表
     *
     * @param dtEvaluation 评价信息
     * @return 评价信息集合
     */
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
     * 删除评价信息
     *
     * @param id 评价信息主键
     * @return 结果
     */
    public int deleteDtEvaluationById(Long id);

    /**
     * 批量删除评价信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtEvaluationByIds(String[] ids);

    List<DtEvaluation> evaluationquery(@Param("inscode")String inscode, @Param("startDate") String startDate, @Param("endDate") String endDate);
}
