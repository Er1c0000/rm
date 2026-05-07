package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtBlacklist;
import com.dtsp.monitor.data.system.pub.mapper.DtBlacklistMapper;
import com.dtsp.monitor.data.system.pub.service.IDtBlacklistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 黑名单列Service业务层处理
 * 
 * @author sh
 * @date 2024-07-09
 */
@Service
public class DtBlacklistServiceImpl extends ServiceImpl<DtBlacklistMapper, DtBlacklist> implements IDtBlacklistService
{
    @Autowired
    private DtBlacklistMapper dtBlacklistMapper;

    /**
     * 查询黑名单列
     * 
     * @param id 黑名单列主键
     * @return 黑名单列
     */
    @Override
    public DtBlacklist selectDtBlacklistById(Long id)
    {
        return dtBlacklistMapper.selectDtBlacklistById(id);
    }

    /**
     * 查询黑名单列列表
     * 
     * @param dtBlacklist 黑名单列
     * @return 黑名单列
     */
    @Override
    public List<DtBlacklist> selectDtBlacklistList(DtBlacklist dtBlacklist)
    {
        return dtBlacklistMapper.selectDtBlacklistList(dtBlacklist);
    }

    /**
     * 新增黑名单列
     * 
     * @param dtBlacklist 黑名单列
     * @return 结果
     */
    @Override
    public int insertDtBlacklist(DtBlacklist dtBlacklist)
    {
        //dtBlacklist.setCreateTime(DateUtils.getNowDate());
        return dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
    }

    /**
     * 修改黑名单列
     * 
     * @param dtBlacklist 黑名单列
     * @return 结果
     */
    @Override
    public int updateDtBlacklist(DtBlacklist dtBlacklist)
    {
        return dtBlacklistMapper.updateDtBlacklist(dtBlacklist);
    }

    /**
     * 批量删除黑名单列
     * 
     * @param ids 需要删除的黑名单列主键
     * @return 结果
     */
    @Override
    public int deleteDtBlacklistByIds(String ids)
    {
        return dtBlacklistMapper.deleteDtBlacklistByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除黑名单列信息
     * 
     * @param id 黑名单列主键
     * @return 结果
     */
    @Override
    public int deleteDtBlacklistById(Long id)
    {
        return dtBlacklistMapper.deleteDtBlacklistById(id);
    }
}
