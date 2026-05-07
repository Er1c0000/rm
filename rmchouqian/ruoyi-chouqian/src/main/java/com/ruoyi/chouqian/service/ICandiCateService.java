package com.ruoyi.chouqian.service;

import java.util.List;
import com.ruoyi.chouqian.domain.CandiCate;

/**
 * 候选人类别Service接口
 * 
 * @author rena
 * @date 2025-09-17
 */
public interface ICandiCateService 
{
    /**
     * 查询候选人类别
     * 
     * @param id 候选人类别主键
     * @return 候选人类别
     */
    public CandiCate selectCandiCateById(Long id);

    /**
     * 查询候选人类别列表
     * 
     * @param candiCate 候选人类别
     * @return 候选人类别集合
     */
    public List<CandiCate> selectCandiCateList(CandiCate candiCate);

    /**
     * 新增候选人类别
     * 
     * @param candiCate 候选人类别
     * @return 结果
     */
    public int insertCandiCate(CandiCate candiCate);

    /**
     * 修改候选人类别
     * 
     * @param candiCate 候选人类别
     * @return 结果
     */
    public int updateCandiCate(CandiCate candiCate);

    /**
     * 批量删除候选人类别
     * 
     * @param ids 需要删除的候选人类别主键集合
     * @return 结果
     */
    public int deleteCandiCateByIds(Long[] ids);

    /**
     * 删除候选人类别信息
     * 
     * @param id 候选人类别主键
     * @return 结果
     */
    public int deleteCandiCateById(Long id);
}
