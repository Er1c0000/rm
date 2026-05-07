package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlats;
import com.dtsp.monitor.data.system.pub.mapper.DtTcpPlatsMapper;
import com.dtsp.monitor.data.system.pub.service.IDtTcpPlatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 平台信息Service业务层处理
 * 
 * @author sh
 * @date 2024-07-23
 */
@Service
public class DtTcpPlatsServiceImpl extends ServiceImpl<DtTcpPlatsMapper, DtTcpPlats> implements IDtTcpPlatsService
{
    @Autowired
    private DtTcpPlatsMapper dtTcpPlatsMapper;

    /**
     * 查询平台信息
     * 
     * @param id 平台信息主键
     * @return 平台信息
     */
    @Override
    public DtTcpPlats selectDtTcpPlatsById(Long id)
    {
        return dtTcpPlatsMapper.selectDtTcpPlatsById(id);
    }

    /**
     * 查询平台信息列表
     * 
     * @param dtTcpPlats 平台信息
     * @return 平台信息
     */
    @Override
    public List<DtTcpPlats> selectDtTcpPlatsList(DtTcpPlats dtTcpPlats)
    {
        return dtTcpPlatsMapper.selectDtTcpPlatsList(dtTcpPlats);
    }

    /**
     * 新增平台信息
     * 
     * @param dtTcpPlats 平台信息
     * @return 结果
     */
    @Override
    public int insertDtTcpPlats(DtTcpPlats dtTcpPlats)
    {
        dtTcpPlats.setCreateTime(LocalDateTime.now());
        return dtTcpPlatsMapper.insertDtTcpPlats(dtTcpPlats);
    }

    /**
     * 修改平台信息
     * 
     * @param dtTcpPlats 平台信息
     * @return 结果
     */
    @Override
    public int updateDtTcpPlats(DtTcpPlats dtTcpPlats)
    {
        dtTcpPlats.setUpdateTime(LocalDateTime.now());
        return dtTcpPlatsMapper.updateDtTcpPlats(dtTcpPlats);
    }

    /**
     * 批量删除平台信息
     * 
     * @param ids 需要删除的平台信息主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpPlatsByIds(String ids)
    {
        return dtTcpPlatsMapper.deleteDtTcpPlatsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除平台信息信息
     * 
     * @param id 平台信息主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpPlatsById(Long id)
    {
        return dtTcpPlatsMapper.deleteDtTcpPlatsById(id);
    }
}
