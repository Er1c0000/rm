package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTerminalAuthsMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalAuths;
import com.dtsp.monitor.data.system.pub.service.IDtTerminalAuthsService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp终端鉴权数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-29
 */
@Service
public class DtTerminalAuthsServiceImpl extends ServiceImpl<DtTerminalAuthsMapper, DtTerminalAuths> implements IDtTerminalAuthsService
{
    @Autowired
    private DtTerminalAuthsMapper dtTerminalAuthsMapper;

    /**
     * 查询tcp终端鉴权数据
     * 
     * @param id tcp终端鉴权数据主键
     * @return tcp终端鉴权数据
     */
    @Override
    public DtTerminalAuths selectDtTerminalAuthsById(Long id)
    {
        return dtTerminalAuthsMapper.selectDtTerminalAuthsById(id);
    }

    /**
     * 查询tcp终端鉴权数据列表
     * 
     * @param dtTerminalAuths tcp终端鉴权数据
     * @return tcp终端鉴权数据
     */
    @Override
    public List<DtTerminalAuths> selectDtTerminalAuthsList(DtTerminalAuths dtTerminalAuths)
    {
        return dtTerminalAuthsMapper.selectDtTerminalAuthsList(dtTerminalAuths);
    }

    /**
     * 新增tcp终端鉴权数据
     * 
     * @param dtTerminalAuths tcp终端鉴权数据
     * @return 结果
     */
    @Override
    public int insertDtTerminalAuths(DtTerminalAuths dtTerminalAuths)
    {
        return dtTerminalAuthsMapper.insertDtTerminalAuths(dtTerminalAuths);
    }

    /**
     * 修改tcp终端鉴权数据
     * 
     * @param dtTerminalAuths tcp终端鉴权数据
     * @return 结果
     */
    @Override
    public int updateDtTerminalAuths(DtTerminalAuths dtTerminalAuths)
    {
        return dtTerminalAuthsMapper.updateDtTerminalAuths(dtTerminalAuths);
    }

    /**
     * 批量删除tcp终端鉴权数据
     * 
     * @param ids 需要删除的tcp终端鉴权数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTerminalAuthsByIds(String ids)
    {
        return dtTerminalAuthsMapper.deleteDtTerminalAuthsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp终端鉴权数据信息
     * 
     * @param id tcp终端鉴权数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTerminalAuthsById(Long id)
    {
        return dtTerminalAuthsMapper.deleteDtTerminalAuthsById(id);
    }
}
