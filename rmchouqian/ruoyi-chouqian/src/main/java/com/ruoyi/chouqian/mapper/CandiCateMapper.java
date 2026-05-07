package com.ruoyi.chouqian.mapper;

import java.util.List;
import com.ruoyi.chouqian.domain.CandiCate;
import org.apache.ibatis.annotations.Mapper;

/**
 * 候选人类别Mapper接口
 * 
 * @author rena
 * @date 2025-09-17
 */
@Mapper
public interface CandiCateMapper 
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
     * 删除候选人类别
     * 
     * @param id 候选人类别主键
     * @return 结果
     */
    public int deleteCandiCateById(Long id);

    /**
     * 批量删除候选人类别
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCandiCateByIds(Long[] ids);
}
