package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTcpCoachLogins;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * tcp教练登录数据Mapper接口
 * 
 * @author sh
 * @date 2024-07-13
 */
public interface DtTcpCoachLoginsMapper extends BaseMapper<DtTcpCoachLogins>
{
    /**
     * 查询tcp教练登录数据
     * 
     * @param id tcp教练登录数据主键
     * @return tcp教练登录数据
     */
    public DtTcpCoachLogins selectDtTcpCoachLoginsById(Long id);

    /**
     * 查询tcp教练登录数据列表
     * 
     * @param dtTcpCoachLogins tcp教练登录数据
     * @return tcp教练登录数据集合
     */
    public List<DtTcpCoachLogins> selectDtTcpCoachLoginsList(DtTcpCoachLogins dtTcpCoachLogins);

    /**
     * 新增tcp教练登录数据
     * 
     * @param dtTcpCoachLogins tcp教练登录数据
     * @return 结果
     */
    public int insertDtTcpCoachLogins(DtTcpCoachLogins dtTcpCoachLogins);

    /**
     * 修改tcp教练登录数据
     * 
     * @param dtTcpCoachLogins tcp教练登录数据
     * @return 结果
     */
    public int updateDtTcpCoachLogins(DtTcpCoachLogins dtTcpCoachLogins);

    /**
     * 删除tcp教练登录数据
     * 
     * @param id tcp教练登录数据主键
     * @return 结果
     */
    public int deleteDtTcpCoachLoginsById(Long id);

    /**
     * 批量删除tcp教练登录数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTcpCoachLoginsByIds(String[] ids);
}
