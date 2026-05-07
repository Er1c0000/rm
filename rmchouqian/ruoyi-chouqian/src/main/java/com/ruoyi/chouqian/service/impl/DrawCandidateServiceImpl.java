package com.ruoyi.chouqian.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.chouqian.mapper.DrawCandidateMapper;
import com.ruoyi.chouqian.domain.DrawCandidate;
import com.ruoyi.chouqian.service.IDrawCandidateService;

/**
 * 已抽中候选人Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-09-17
 */
@Service
public class DrawCandidateServiceImpl implements IDrawCandidateService 
{
    @Autowired
    private DrawCandidateMapper drawCandidateMapper;

    /**
     * 查询已抽中候选人
     * 
     * @param id 已抽中候选人主键
     * @return 已抽中候选人
     */
    @Override
    public DrawCandidate selectDrawCandidateById(Long id)
    {
        return drawCandidateMapper.selectDrawCandidateById(id);
    }

    /**
     * 查询已抽中候选人列表
     * 
     * @param drawCandidate 已抽中候选人
     * @return 已抽中候选人
     */
    @Override
    public List<DrawCandidate> selectDrawCandidateList(DrawCandidate drawCandidate)
    {
        return drawCandidateMapper.selectDrawCandidateList(drawCandidate);
    }

    /**
     * 新增已抽中候选人
     * 
     * @param drawCandidate 已抽中候选人
     * @return 结果
     */
    @Override
    public int insertDrawCandidate(DrawCandidate drawCandidate)
    {
        return drawCandidateMapper.insertDrawCandidate(drawCandidate);
    }

    /**
     * 修改已抽中候选人
     * 
     * @param drawCandidate 已抽中候选人
     * @return 结果
     */
    @Override
    public int updateDrawCandidate(DrawCandidate drawCandidate)
    {
        return drawCandidateMapper.updateDrawCandidate(drawCandidate);
    }

    /**
     * 批量删除已抽中候选人
     * 
     * @param ids 需要删除的已抽中候选人主键
     * @return 结果
     */
    @Override
    public int deleteDrawCandidateByIds(Long[] ids)
    {
        return drawCandidateMapper.deleteDrawCandidateByIds(ids);
    }

    /**
     * 删除已抽中候选人信息
     * 
     * @param id 已抽中候选人主键
     * @return 结果
     */
    @Override
    public int deleteDrawCandidateById(Long id)
    {
        return drawCandidateMapper.deleteDrawCandidateById(id);
    }
}
