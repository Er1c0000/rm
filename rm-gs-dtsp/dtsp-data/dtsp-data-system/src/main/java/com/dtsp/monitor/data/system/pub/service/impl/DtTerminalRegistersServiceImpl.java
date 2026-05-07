package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTerminalRegistersMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalRegisters;
import com.dtsp.monitor.data.system.pub.service.IDtTerminalRegistersService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp终端注册数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-29
 */
@Service
public class DtTerminalRegistersServiceImpl extends ServiceImpl<DtTerminalRegistersMapper, DtTerminalRegisters> implements IDtTerminalRegistersService
{
    @Autowired
    private DtTerminalRegistersMapper dtTerminalRegistersMapper;

    /**
     * 查询tcp终端注册数据
     * 
     * @param id tcp终端注册数据主键
     * @return tcp终端注册数据
     */
    @Override
    public DtTerminalRegisters selectDtTerminalRegistersById(Long id)
    {
        return dtTerminalRegistersMapper.selectDtTerminalRegistersById(id);
    }

    /**
     * 查询tcp终端注册数据列表
     * 
     * @param dtTerminalRegisters tcp终端注册数据
     * @return tcp终端注册数据
     */
    @Override
    public List<DtTerminalRegisters> selectDtTerminalRegistersList(DtTerminalRegisters dtTerminalRegisters)
    {
        return dtTerminalRegistersMapper.selectDtTerminalRegistersList(dtTerminalRegisters);
    }

    /**
     * 新增tcp终端注册数据
     * 
     * @param dtTerminalRegisters tcp终端注册数据
     * @return 结果
     */
    @Override
    public int insertDtTerminalRegisters(DtTerminalRegisters dtTerminalRegisters)
    {
        return dtTerminalRegistersMapper.insertDtTerminalRegisters(dtTerminalRegisters);
    }

    /**
     * 修改tcp终端注册数据
     * 
     * @param dtTerminalRegisters tcp终端注册数据
     * @return 结果
     */
    @Override
    public int updateDtTerminalRegisters(DtTerminalRegisters dtTerminalRegisters)
    {
        return dtTerminalRegistersMapper.updateDtTerminalRegisters(dtTerminalRegisters);
    }

    /**
     * 批量删除tcp终端注册数据
     * 
     * @param ids 需要删除的tcp终端注册数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTerminalRegistersByIds(String ids)
    {
        return dtTerminalRegistersMapper.deleteDtTerminalRegistersByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp终端注册数据信息
     * 
     * @param id tcp终端注册数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTerminalRegistersById(Long id)
    {
        return dtTerminalRegistersMapper.deleteDtTerminalRegistersById(id);
    }
}
