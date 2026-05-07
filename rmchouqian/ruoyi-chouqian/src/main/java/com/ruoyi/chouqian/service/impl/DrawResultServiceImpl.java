package com.ruoyi.chouqian.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.chouqian.mapper.DrawResultMapper;
import com.ruoyi.chouqian.domain.DrawResult;
import com.ruoyi.chouqian.service.IDrawResultService;

/**
 * 抽签结果记录Service业务层处理
 * 
 * @author rena
 * @date 2025-09-17
 */
@Service
public class DrawResultServiceImpl implements IDrawResultService 
{
    @Autowired
    private DrawResultMapper drawResultMapper;

    /**
     * 查询抽签结果记录
     * 
     * @param id 抽签结果记录主键
     * @return 抽签结果记录
     */
    @Override
    public DrawResult selectDrawResultById(Long id)
    {
        return drawResultMapper.selectDrawResultById(id);
    }

    /**
     * 查询抽签结果记录列表
     * 
     * @param drawResult 抽签结果记录
     * @return 抽签结果记录
     */
    @Override
    public List<DrawResult> selectDrawResultList(DrawResult drawResult)
    {
        return drawResultMapper.selectDrawResultList(drawResult);
    }

    /**
     * 新增抽签结果记录
     * 
     * @param drawResult 抽签结果记录
     * @return 结果
     */
    @Override
    public int insertDrawResult(DrawResult drawResult)
    {
        drawResult.setCreateTime(DateUtils.getNowDate());
        return drawResultMapper.insertDrawResult(drawResult);
    }

    /**
     * 修改抽签结果记录
     * 
     * @param drawResult 抽签结果记录
     * @return 结果
     */
    @Override
    public int updateDrawResult(DrawResult drawResult)
    {
        return drawResultMapper.updateDrawResult(drawResult);
    }

    /**
     * 批量删除抽签结果记录
     * 
     * @param ids 需要删除的抽签结果记录主键
     * @return 结果
     */
    @Override
    public int deleteDrawResultByIds(Long[] ids)
    {
        return drawResultMapper.deleteDrawResultByIds(ids);
    }

    /**
     * 删除抽签结果记录信息
     * 
     * @param id 抽签结果记录主键
     * @return 结果
     */
    @Override
    public int deleteDrawResultById(Long id)
    {
        return drawResultMapper.deleteDrawResultById(id);
    }
}
