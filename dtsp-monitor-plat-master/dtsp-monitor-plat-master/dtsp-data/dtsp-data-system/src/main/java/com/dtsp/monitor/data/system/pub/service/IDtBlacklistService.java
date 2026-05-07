package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtBlacklist;

/**
 * 黑名单列Service接口
 * 
 * @author sh
 * @date 2024-07-09
 */
public interface IDtBlacklistService extends IService<DtBlacklist>
{
    /**
     * 查询黑名单列
     * 
     * @param id 黑名单列主键
     * @return 黑名单列
     */
    public DtBlacklist selectDtBlacklistById(Long id);

    /**
     * 查询黑名单列列表
     * 
     * @param dtBlacklist 黑名单列
     * @return 黑名单列集合
     */
    public List<DtBlacklist> selectDtBlacklistList(DtBlacklist dtBlacklist);

    /**
     * 新增黑名单列
     * 
     * @param dtBlacklist 黑名单列
     * @return 结果
     */
    public int insertDtBlacklist(DtBlacklist dtBlacklist);

    /**
     * 修改黑名单列
     * 
     * @param dtBlacklist 黑名单列
     * @return 结果
     */
    public int updateDtBlacklist(DtBlacklist dtBlacklist);

    /**
     * 批量删除黑名单列
     * 
     * @param ids 需要删除的黑名单列主键集合
     * @return 结果
     */
    public int deleteDtBlacklistByIds(String ids);

    /**
     * 删除黑名单列信息
     * 
     * @param id 黑名单列主键
     * @return 结果
     */
    public int deleteDtBlacklistById(Long id);
}
