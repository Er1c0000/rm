package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTerminalLogoutsMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalLogouts;
import com.dtsp.monitor.data.system.pub.service.IDtTerminalLogoutsService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp终端注销数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-29
 */
@Service
public class DtTerminalLogoutsServiceImpl extends ServiceImpl<DtTerminalLogoutsMapper, DtTerminalLogouts> implements IDtTerminalLogoutsService
{
    @Autowired
    private DtTerminalLogoutsMapper dtTerminalLogoutsMapper;

    /**
     * 查询tcp终端注销数据
     * 
     * @param id tcp终端注销数据主键
     * @return tcp终端注销数据
     */
    @Override
    public DtTerminalLogouts selectDtTerminalLogoutsById(Long id)
    {
        return dtTerminalLogoutsMapper.selectDtTerminalLogoutsById(id);
    }

    /**
     * 查询tcp终端注销数据列表
     * 
     * @param dtTerminalLogouts tcp终端注销数据
     * @return tcp终端注销数据
     */
    @Override
    public List<DtTerminalLogouts> selectDtTerminalLogoutsList(DtTerminalLogouts dtTerminalLogouts)
    {
        return dtTerminalLogoutsMapper.selectDtTerminalLogoutsList(dtTerminalLogouts);
    }

    /**
     * 新增tcp终端注销数据
     * 
     * @param dtTerminalLogouts tcp终端注销数据
     * @return 结果
     */
    @Override
    public int insertDtTerminalLogouts(DtTerminalLogouts dtTerminalLogouts)
    {
        return dtTerminalLogoutsMapper.insertDtTerminalLogouts(dtTerminalLogouts);
    }

    /**
     * 修改tcp终端注销数据
     * 
     * @param dtTerminalLogouts tcp终端注销数据
     * @return 结果
     */
    @Override
    public int updateDtTerminalLogouts(DtTerminalLogouts dtTerminalLogouts)
    {
        return dtTerminalLogoutsMapper.updateDtTerminalLogouts(dtTerminalLogouts);
    }

    /**
     * 批量删除tcp终端注销数据
     * 
     * @param ids 需要删除的tcp终端注销数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTerminalLogoutsByIds(String ids)
    {
        return dtTerminalLogoutsMapper.deleteDtTerminalLogoutsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp终端注销数据信息
     * 
     * @param id tcp终端注销数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTerminalLogoutsById(Long id)
    {
        return dtTerminalLogoutsMapper.deleteDtTerminalLogoutsById(id);
    }
}
