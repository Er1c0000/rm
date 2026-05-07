package com.ruoyi.chouqian.service;

import java.util.List;
import com.ruoyi.chouqian.domain.Candidate;

/**
 * 候选人Service接口
 * 
 * @author rena
 * @date 2025-09-17
 */
public interface ICandidateService 
{
    /**
     * 查询候选人
     * 
     * @param id 候选人主键
     * @return 候选人
     */
    public Candidate selectCandidateById(Long id);

    /**
     * 查询候选人列表
     * 
     * @param candidate 候选人
     * @return 候选人集合
     */
    public List<Candidate> selectCandidateList(Candidate candidate);

    /**
     * 新增候选人
     * 
     * @param candidate 候选人
     * @return 结果
     */
    public int insertCandidate(Candidate candidate);

    /**
     * 修改候选人
     * 
     * @param candidate 候选人
     * @return 结果
     */
    public int updateCandidate(Candidate candidate);

    /**
     * 批量删除候选人
     * 
     * @param ids 需要删除的候选人主键集合
     * @return 结果
     */
    public int deleteCandidateByIds(Long[] ids);

    /**
     * 删除候选人信息
     * 
     * @param id 候选人主键
     * @return 结果
     */
    public int deleteCandidateById(Long id);
}
