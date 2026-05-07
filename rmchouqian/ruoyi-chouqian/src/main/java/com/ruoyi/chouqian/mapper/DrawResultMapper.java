package com.ruoyi.chouqian.mapper;

import java.util.List;
import com.ruoyi.chouqian.domain.DrawResult;
import org.apache.ibatis.annotations.Mapper;

/**
 * 抽签结果记录Mapper接口
 * 
 * @author rena
 * @date 2025-09-17
 */
@Mapper
public interface DrawResultMapper 
{
    /**
     * 查询抽签结果记录
     * 
     * @param id 抽签结果记录主键
     * @return 抽签结果记录
     */
    public DrawResult selectDrawResultById(Long id);

    /**
     * 查询抽签结果记录列表
     * 
     * @param drawResult 抽签结果记录
     * @return 抽签结果记录集合
     */
    public List<DrawResult> selectDrawResultList(DrawResult drawResult);

    /**
     * 新增抽签结果记录
     * 
     * @param drawResult 抽签结果记录
     * @return 结果
     */
    public int insertDrawResult(DrawResult drawResult);

    /**
     * 修改抽签结果记录
     * 
     * @param drawResult 抽签结果记录
     * @return 结果
     */
    public int updateDrawResult(DrawResult drawResult);

    /**
     * 删除抽签结果记录
     * 
     * @param id 抽签结果记录主键
     * @return 结果
     */
    public int deleteDrawResultById(Long id);

    /**
     * 批量删除抽签结果记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrawResultByIds(Long[] ids);
}
