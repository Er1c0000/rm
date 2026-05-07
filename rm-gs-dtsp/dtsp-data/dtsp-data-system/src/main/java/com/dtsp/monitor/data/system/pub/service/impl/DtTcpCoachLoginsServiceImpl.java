package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTcpCoachLoginsMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTcpCoachLogins;
import com.dtsp.monitor.data.system.pub.service.IDtTcpCoachLoginsService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp教练登录数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-13
 */
@Service
public class DtTcpCoachLoginsServiceImpl extends ServiceImpl<DtTcpCoachLoginsMapper, DtTcpCoachLogins> implements IDtTcpCoachLoginsService
{
    @Autowired
    private DtTcpCoachLoginsMapper dtTcpCoachLoginsMapper;

    /**
     * 查询tcp教练登录数据
     * 
     * @param id tcp教练登录数据主键
     * @return tcp教练登录数据
     */
    @Override
    public DtTcpCoachLogins selectDtTcpCoachLoginsById(Long id)
    {
        return dtTcpCoachLoginsMapper.selectDtTcpCoachLoginsById(id);
    }

    /**
     * 查询tcp教练登录数据列表
     * 
     * @param dtTcpCoachLogins tcp教练登录数据
     * @return tcp教练登录数据
     */
    @Override
    public List<DtTcpCoachLogins> selectDtTcpCoachLoginsList(DtTcpCoachLogins dtTcpCoachLogins)
    {
        return dtTcpCoachLoginsMapper.selectDtTcpCoachLoginsList(dtTcpCoachLogins);
    }

    /**
     * 新增tcp教练登录数据
     * 
     * @param dtTcpCoachLogins tcp教练登录数据
     * @return 结果
     */
    @Override
    public int insertDtTcpCoachLogins(DtTcpCoachLogins dtTcpCoachLogins)
    {
        //dtTcpCoachLogins.setCreateTime(DateUtils.getNowDate());
        return dtTcpCoachLoginsMapper.insertDtTcpCoachLogins(dtTcpCoachLogins);
    }

    /**
     * 修改tcp教练登录数据
     * 
     * @param dtTcpCoachLogins tcp教练登录数据
     * @return 结果
     */
    @Override
    public int updateDtTcpCoachLogins(DtTcpCoachLogins dtTcpCoachLogins)
    {
        //dtTcpCoachLogins.setUpdateTime(DateUtils.getNowDate());
        return dtTcpCoachLoginsMapper.updateDtTcpCoachLogins(dtTcpCoachLogins);
    }

    /**
     * 批量删除tcp教练登录数据
     * 
     * @param ids 需要删除的tcp教练登录数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpCoachLoginsByIds(String ids)
    {
        return dtTcpCoachLoginsMapper.deleteDtTcpCoachLoginsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp教练登录数据信息
     * 
     * @param id tcp教练登录数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpCoachLoginsById(Long id)
    {
        return dtTcpCoachLoginsMapper.deleteDtTcpCoachLoginsById(id);
    }
}
