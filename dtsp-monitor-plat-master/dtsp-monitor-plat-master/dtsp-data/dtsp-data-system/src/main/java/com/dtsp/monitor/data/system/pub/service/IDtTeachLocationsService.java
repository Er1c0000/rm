package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtTeachLocations;

import java.util.List;

/**
 * 培训过程位置数据Service接口
 * 
 * @author sh
 * @date 2024-07-27
 */
public interface IDtTeachLocationsService extends IService<DtTeachLocations>
{
    /**
     * 查询培训过程位置数据
     * 
     * @param id 培训过程位置数据主键
     * @return 培训过程位置数据
     */
    public DtTeachLocations selectDtTeachLocationsById(Long id);

    /**
     * 查询培训过程位置数据列表
     * 
     * @param dtTeachLocations 培训过程位置数据
     * @return 培训过程位置数据集合
     */
    public List<DtTeachLocations> selectDtTeachLocationsList(DtTeachLocations dtTeachLocations);

    /**
     * 新增培训过程位置数据
     * 
     * @param dtTeachLocations 培训过程位置数据
     * @return 结果
     */
    public int insertDtTeachLocations(DtTeachLocations dtTeachLocations);

    /**
     * 修改培训过程位置数据
     * 
     * @param dtTeachLocations 培训过程位置数据
     * @return 结果
     */
    public int updateDtTeachLocations(DtTeachLocations dtTeachLocations);

    /**
     * 批量删除培训过程位置数据
     * 
     * @param ids 需要删除的培训过程位置数据主键集合
     * @return 结果
     */
    public int deleteDtTeachLocationsByIds(String ids);

    /**
     * 删除培训过程位置数据信息
     * 
     * @param id 培训过程位置数据主键
     * @return 结果
     */
    public int deleteDtTeachLocationsById(Long id);

}
