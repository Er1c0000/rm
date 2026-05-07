package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalAuths;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * tcp终端鉴权数据Service接口
 * 
 * @author sh
 * @date 2024-07-29
 */
public interface IDtTerminalAuthsService extends IService<DtTerminalAuths>
{
    /**
     * 查询tcp终端鉴权数据
     * 
     * @param id tcp终端鉴权数据主键
     * @return tcp终端鉴权数据
     */
    public DtTerminalAuths selectDtTerminalAuthsById(Long id);

    /**
     * 查询tcp终端鉴权数据列表
     * 
     * @param dtTerminalAuths tcp终端鉴权数据
     * @return tcp终端鉴权数据集合
     */
    public List<DtTerminalAuths> selectDtTerminalAuthsList(DtTerminalAuths dtTerminalAuths);

    /**
     * 新增tcp终端鉴权数据
     * 
     * @param dtTerminalAuths tcp终端鉴权数据
     * @return 结果
     */
    public int insertDtTerminalAuths(DtTerminalAuths dtTerminalAuths);

    /**
     * 修改tcp终端鉴权数据
     * 
     * @param dtTerminalAuths tcp终端鉴权数据
     * @return 结果
     */
    public int updateDtTerminalAuths(DtTerminalAuths dtTerminalAuths);

    /**
     * 批量删除tcp终端鉴权数据
     * 
     * @param ids 需要删除的tcp终端鉴权数据主键集合
     * @return 结果
     */
    public int deleteDtTerminalAuthsByIds(String ids);

    /**
     * 删除tcp终端鉴权数据信息
     * 
     * @param id tcp终端鉴权数据主键
     * @return 结果
     */
    public int deleteDtTerminalAuthsById(Long id);
}
