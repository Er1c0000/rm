package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalRegisters;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * tcp终端注册数据Service接口
 * 
 * @author sh
 * @date 2024-07-29
 */
public interface IDtTerminalRegistersService extends IService<DtTerminalRegisters>
{
    /**
     * 查询tcp终端注册数据
     * 
     * @param id tcp终端注册数据主键
     * @return tcp终端注册数据
     */
    public DtTerminalRegisters selectDtTerminalRegistersById(Long id);

    /**
     * 查询tcp终端注册数据列表
     * 
     * @param dtTerminalRegisters tcp终端注册数据
     * @return tcp终端注册数据集合
     */
    public List<DtTerminalRegisters> selectDtTerminalRegistersList(DtTerminalRegisters dtTerminalRegisters);

    /**
     * 新增tcp终端注册数据
     * 
     * @param dtTerminalRegisters tcp终端注册数据
     * @return 结果
     */
    public int insertDtTerminalRegisters(DtTerminalRegisters dtTerminalRegisters);

    /**
     * 修改tcp终端注册数据
     * 
     * @param dtTerminalRegisters tcp终端注册数据
     * @return 结果
     */
    public int updateDtTerminalRegisters(DtTerminalRegisters dtTerminalRegisters);

    /**
     * 批量删除tcp终端注册数据
     * 
     * @param ids 需要删除的tcp终端注册数据主键集合
     * @return 结果
     */
    public int deleteDtTerminalRegistersByIds(String ids);

    /**
     * 删除tcp终端注册数据信息
     * 
     * @param id tcp终端注册数据主键
     * @return 结果
     */
    public int deleteDtTerminalRegistersById(Long id);
}
