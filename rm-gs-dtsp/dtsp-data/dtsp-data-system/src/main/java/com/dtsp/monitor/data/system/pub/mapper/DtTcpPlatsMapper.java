package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlats;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 平台信息Mapper接口
 * 
 * @author sh
 * @date 2024-07-23
 */
public interface DtTcpPlatsMapper extends BaseMapper<DtTcpPlats>
{
    /**
     * 查询平台信息
     * 
     * @param id 平台信息主键
     * @return 平台信息
     */
    public DtTcpPlats selectDtTcpPlatsById(Long id);

    /**
     * 查询平台信息列表
     * 
     * @param dtTcpPlats 平台信息
     * @return 平台信息集合
     */
    public List<DtTcpPlats> selectDtTcpPlatsList(DtTcpPlats dtTcpPlats);

    /**
     * 新增平台信息
     * 
     * @param dtTcpPlats 平台信息
     * @return 结果
     */
    public int insertDtTcpPlats(DtTcpPlats dtTcpPlats);

    /**
     * 修改平台信息
     * 
     * @param dtTcpPlats 平台信息
     * @return 结果
     */
    public int updateDtTcpPlats(DtTcpPlats dtTcpPlats);

    /**
     * 删除平台信息
     * 
     * @param id 平台信息主键
     * @return 结果
     */
    public int deleteDtTcpPlatsById(Long id);

    /**
     * 批量删除平台信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTcpPlatsByIds(String[] ids);
}
