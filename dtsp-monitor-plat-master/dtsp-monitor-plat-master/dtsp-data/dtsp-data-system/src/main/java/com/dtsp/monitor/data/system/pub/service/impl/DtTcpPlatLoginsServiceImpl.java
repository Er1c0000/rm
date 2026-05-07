package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlatLogins;
import com.dtsp.monitor.data.system.pub.mapper.DtTcpPlatLoginsMapper;
import com.dtsp.monitor.data.system.pub.service.IDtTcpPlatLoginsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 平台登录记录Service业务层处理
 * 
 * @author sh
 * @date 2024-07-23
 */
@Service
public class DtTcpPlatLoginsServiceImpl extends ServiceImpl<DtTcpPlatLoginsMapper, DtTcpPlatLogins> implements IDtTcpPlatLoginsService
{
    @Autowired
    private DtTcpPlatLoginsMapper dtTcpPlatLoginsMapper;

    /**
     * 查询平台登录记录
     * 
     * @param id 平台登录记录主键
     * @return 平台登录记录
     */
    @Override
    public DtTcpPlatLogins selectDtTcpPlatLoginsById(Long id)
    {
        return dtTcpPlatLoginsMapper.selectDtTcpPlatLoginsById(id);
    }

    /**
     * 查询平台登录记录列表
     * 
     * @param dtTcpPlatLogins 平台登录记录
     * @return 平台登录记录
     */
    @Override
    public List<DtTcpPlatLogins> selectDtTcpPlatLoginsList(DtTcpPlatLogins dtTcpPlatLogins)
    {
        return dtTcpPlatLoginsMapper.selectDtTcpPlatLoginsList(dtTcpPlatLogins);
    }

    /**
     * 新增平台登录记录
     * 
     * @param dtTcpPlatLogins 平台登录记录
     * @return 结果
     */
    @Override
    public int insertDtTcpPlatLogins(DtTcpPlatLogins dtTcpPlatLogins)
    {
        dtTcpPlatLogins.setCreateTime(LocalDateTime.now());
        return dtTcpPlatLoginsMapper.insertDtTcpPlatLogins(dtTcpPlatLogins);
    }

    /**
     * 修改平台登录记录
     * 
     * @param dtTcpPlatLogins 平台登录记录
     * @return 结果
     */
    @Override
    public int updateDtTcpPlatLogins(DtTcpPlatLogins dtTcpPlatLogins)
    {
        dtTcpPlatLogins.setUpdateTime(LocalDateTime.now());
        return dtTcpPlatLoginsMapper.updateDtTcpPlatLogins(dtTcpPlatLogins);
    }

    /**
     * 批量删除平台登录记录
     * 
     * @param ids 需要删除的平台登录记录主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpPlatLoginsByIds(String ids)
    {
        return dtTcpPlatLoginsMapper.deleteDtTcpPlatLoginsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除平台登录记录信息
     * 
     * @param id 平台登录记录主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpPlatLoginsById(Long id)
    {
        return dtTcpPlatLoginsMapper.deleteDtTcpPlatLoginsById(id);
    }
}
