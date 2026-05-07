package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlatLogins;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 平台登录记录Mapper接口
 * 
 * @author sh
 * @date 2024-07-23
 */
public interface DtTcpPlatLoginsMapper extends BaseMapper<DtTcpPlatLogins>
{
    /**
     * 查询平台登录记录
     * 
     * @param id 平台登录记录主键
     * @return 平台登录记录
     */
    public DtTcpPlatLogins selectDtTcpPlatLoginsById(Long id);

    /**
     * 查询平台登录记录列表
     * 
     * @param dtTcpPlatLogins 平台登录记录
     * @return 平台登录记录集合
     */
    public List<DtTcpPlatLogins> selectDtTcpPlatLoginsList(DtTcpPlatLogins dtTcpPlatLogins);

    /**
     * 新增平台登录记录
     * 
     * @param dtTcpPlatLogins 平台登录记录
     * @return 结果
     */
    public int insertDtTcpPlatLogins(DtTcpPlatLogins dtTcpPlatLogins);

    /**
     * 修改平台登录记录
     * 
     * @param dtTcpPlatLogins 平台登录记录
     * @return 结果
     */
    public int updateDtTcpPlatLogins(DtTcpPlatLogins dtTcpPlatLogins);

    /**
     * 删除平台登录记录
     * 
     * @param id 平台登录记录主键
     * @return 结果
     */
    public int deleteDtTcpPlatLoginsById(Long id);

    /**
     * 批量删除平台登录记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTcpPlatLoginsByIds(String[] ids);
}
