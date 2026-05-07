package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtBasedataCheck;

/**
 * 驾校基础信息审核Service接口
 * 
 * @author sh
 * @date 2024-07-09
 */
public interface IDtBasedataCheckService extends IService<DtBasedataCheck>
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
     * 批量删除驾校基础信息审核
     * 
     * @param ids 需要删除的驾校基础信息审核主键集合
     * @return 结果
     */
    public int deleteDtBasedataCheckByIds(String ids);

    /**
     * 删除驾校基础信息审核信息
     * 
     * @param id 驾校基础信息审核主键
     * @return 结果
     */
    public int deleteDtBasedataCheckById(Long id);
}
