package com.ruoyi.chouqian.service;

import com.ruoyi.chouqian.domain.DrawCandidate;

import java.util.List;

/**
 * 已抽中候选人Service接口
 * 
 * @author ruoyi
 * @date 2025-09-17
 */
public interface IDrawCandidateService 
{
    /**
     * 查询已抽中候选人
     * 
     * @param id 已抽中候选人主键
     * @return 已抽中候选人
     */
    public DrawCandidate selectDrawCandidateById(Long id);

    /**
     * 查询已抽中候选人列表
     * 
     * @param drawCandidate 已抽中候选人
     * @return 已抽中候选人集合
     */
    public List<DrawCandidate> selectDrawCandidateList(DrawCandidate drawCandidate);

    /**
     * 新增已抽中候选人
     * 
     * @param drawCandidate 已抽中候选人
     * @return 结果
     */
    public int insertDrawCandidate(DrawCandidate drawCandidate);

    /**
     * 修改已抽中候选人
     * 
     * @param drawCandidate 已抽中候选人
     * @return 结果
     */
    public int updateDrawCandidate(DrawCandidate drawCandidate);

    /**
     * 批量删除已抽中候选人
     * 
     * @param ids 需要删除的已抽中候选人主键集合
     * @return 结果
     */
    public int deleteDrawCandidateByIds(Long[] ids);

    /**
     * 删除已抽中候选人信息
     * 
     * @param id 已抽中候选人主键
     * @return 结果
     */
    public int deleteDrawCandidateById(Long id);
}
