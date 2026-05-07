package com.ruoyi.chouqian.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.chouqian.mapper.CandidateMapper;
import com.ruoyi.chouqian.domain.Candidate;
import com.ruoyi.chouqian.service.ICandidateService;

/**
 * 候选人Service业务层处理
 * 
 * @author rena
 * @date 2025-09-17
 */
@Service
public class CandidateServiceImpl implements ICandidateService 
{
    @Autowired
    private CandidateMapper candidateMapper;

    /**
     * 查询候选人
     * 
     * @param id 候选人主键
     * @return 候选人
     */
    @Override
    public Candidate selectCandidateById(Long id)
    {
        return candidateMapper.selectCandidateById(id);
    }

    /**
     * 查询候选人列表
     * 
     * @param candidate 候选人
     * @return 候选人
     */
    @Override
    public List<Candidate> selectCandidateList(Candidate candidate)
    {
        return candidateMapper.selectCandidateList(candidate);
    }

    /**
     * 新增候选人
     * 
     * @param candidate 候选人
     * @return 结果
     */
    @Override
    public int insertCandidate(Candidate candidate)
    {
        return candidateMapper.insertCandidate(candidate);
    }

    /**
     * 修改候选人
     * 
     * @param candidate 候选人
     * @return 结果
     */
    @Override
    public int updateCandidate(Candidate candidate)
    {
        return candidateMapper.updateCandidate(candidate);
    }

    /**
     * 批量删除候选人
     * 
     * @param ids 需要删除的候选人主键
     * @return 结果
     */
    @Override
    public int deleteCandidateByIds(Long[] ids)
    {
        return candidateMapper.deleteCandidateByIds(ids);
    }

    /**
     * 删除候选人信息
     * 
     * @param id 候选人主键
     * @return 结果
     */
    @Override
    public int deleteCandidateById(Long id)
    {
        return candidateMapper.deleteCandidateById(id);
    }
}
