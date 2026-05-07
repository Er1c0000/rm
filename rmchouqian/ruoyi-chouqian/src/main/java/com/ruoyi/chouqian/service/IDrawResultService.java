package com.ruoyi.chouqian.service;

import java.util.List;
import com.ruoyi.chouqian.domain.DrawResult;

/**
 * 抽签结果记录Service接口
 * 
 * @author rena
 * @date 2025-09-17
 */
public interface IDrawResultService 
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
     * 批量删除抽签结果记录
     * 
     * @param ids 需要删除的抽签结果记录主键集合
     * @return 结果
     */
    public int deleteDrawResultByIds(Long[] ids);

    /**
     * 删除抽签结果记录信息
     * 
     * @param id 抽签结果记录主键
     * @return 结果
     */
    public int deleteDrawResultById(Long id);
}
