package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalLogouts;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * tcp终端注销数据Service接口
 * 
 * @author sh
 * @date 2024-07-29
 */
public interface IDtTerminalLogoutsService extends IService<DtTerminalLogouts>
{
    /**
     * 查询tcp终端注销数据
     * 
     * @param id tcp终端注销数据主键
     * @return tcp终端注销数据
     */
    public DtTerminalLogouts selectDtTerminalLogoutsById(Long id);

    /**
     * 查询tcp终端注销数据列表
     * 
     * @param dtTerminalLogouts tcp终端注销数据
     * @return tcp终端注销数据集合
     */
    public List<DtTerminalLogouts> selectDtTerminalLogoutsList(DtTerminalLogouts dtTerminalLogouts);

    /**
     * 新增tcp终端注销数据
     * 
     * @param dtTerminalLogouts tcp终端注销数据
     * @return 结果
     */
    public int insertDtTerminalLogouts(DtTerminalLogouts dtTerminalLogouts);

    /**
     * 修改tcp终端注销数据
     * 
     * @param dtTerminalLogouts tcp终端注销数据
     * @return 结果
     */
    public int updateDtTerminalLogouts(DtTerminalLogouts dtTerminalLogouts);

    /**
     * 批量删除tcp终端注销数据
     * 
     * @param ids 需要删除的tcp终端注销数据主键集合
     * @return 结果
     */
    public int deleteDtTerminalLogoutsByIds(String ids);

    /**
     * 删除tcp终端注销数据信息
     * 
     * @param id tcp终端注销数据主键
     * @return 结果
     */
    public int deleteDtTerminalLogoutsById(Long id);
}
