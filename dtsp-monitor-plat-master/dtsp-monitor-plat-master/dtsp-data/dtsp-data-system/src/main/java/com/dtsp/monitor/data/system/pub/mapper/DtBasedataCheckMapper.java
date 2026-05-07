package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtBasedataCheck;

/**
 * 驾校基础信息审核Mapper接口
 * 
 * @author sh
 * @date 2024-07-09
 */
public interface DtBasedataCheckMapper extends BaseMapper<DtBasedataCheck>
{
    /**
     * 查询驾校基础信息审核
     * 
     * @param id 驾校基础信息审核主键
     * @return 驾校基础信息审核
     */
    public DtBasedataCheck selectDtBasedataCheckById(Long id);

    /**
     * 查询驾校基础信息审核列表
     * 
     * @param dtBasedataCheck 驾校基础信息审核
     * @return 驾校基础信息审核集合
     */
    public List<DtBasedataCheck> selectDtBasedataCheckList(DtBasedataCheck dtBasedataCheck);

    /**
     * 新增驾校基础信息审核
     * 
     * @param dtBasedataCheck 驾校基础信息审核
     * @return 结果
     */
    public int insertDtBasedataCheck(DtBasedataCheck dtBasedataCheck);

    /**
     * 修改驾校基础信息审核
     * 
     * @param dtBasedataCheck 驾校基础信息审核
     * @return 结果
     */
    public int updateDtBasedataCheck(DtBasedataCheck dtBasedataCheck);

    /**
     * 删除驾校基础信息审核
     * 
     * @param id 驾校基础信息审核主键
     * @return 结果
     */
    public int deleteDtBasedataCheckById(Long id);

    /**
     * 批量删除驾校基础信息审核
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtBasedataCheckByIds(String[] ids);
}
