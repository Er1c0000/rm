package com.ruoyi.chouqian.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.chouqian.mapper.CandiCateMapper;
import com.ruoyi.chouqian.domain.CandiCate;
import com.ruoyi.chouqian.service.ICandiCateService;

/**
 * 候选人类别Service业务层处理
 * 
 * @author rena
 * @date 2025-09-17
 */
@Service
public class CandiCateServiceImpl implements ICandiCateService 
{
    @Autowired
    private CandiCateMapper candiCateMapper;

    /**
     * 查询候选人类别
     * 
     * @param id 候选人类别主键
     * @return 候选人类别
     */
    @Override
    public CandiCate selectCandiCateById(Long id)
    {
        return candiCateMapper.selectCandiCateById(id);
    }

    /**
     * 查询候选人类别列表
     * 
     * @param candiCate 候选人类别
     * @return 候选人类别
     */
    @Override
    public List<CandiCate> selectCandiCateList(CandiCate candiCate)
    {
        return candiCateMapper.selectCandiCateList(candiCate);
    }

    /**
     * 新增候选人类别
     * 
     * @param candiCate 候选人类别
     * @return 结果
     */
    @Override
    public int insertCandiCate(CandiCate candiCate)
    {
        return candiCateMapper.insertCandiCate(candiCate);
    }

    /**
     * 修改候选人类别
     * 
     * @param candiCate 候选人类别
     * @return 结果
     */
    @Override
    public int updateCandiCate(CandiCate candiCate)
    {
        return candiCateMapper.updateCandiCate(candiCate);
    }

    /**
     * 批量删除候选人类别
     * 
     * @param ids 需要删除的候选人类别主键
     * @return 结果
     */
    @Override
    public int deleteCandiCateByIds(Long[] ids)
    {
        return candiCateMapper.deleteCandiCateByIds(ids);
    }

    /**
     * 删除候选人类别信息
     * 
     * @param id 候选人类别主键
     * @return 结果
     */
    @Override
    public int deleteCandiCateById(Long id)
    {
        return candiCateMapper.deleteCandiCateById(id);
    }
}
