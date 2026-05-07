package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTeachLocationsMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTeachLocations;
import com.dtsp.monitor.data.system.pub.service.IDtTeachLocationsService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 培训过程位置数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-27
 */
@Service
public class DtTeachLocationsServiceImpl extends ServiceImpl<DtTeachLocationsMapper, DtTeachLocations> implements IDtTeachLocationsService
{
    @Autowired
    private DtTeachLocationsMapper dtTeachLocationsMapper;

    /**
     * 查询培训过程位置数据
     * 
     * @param id 培训过程位置数据主键
     * @return 培训过程位置数据
     */
    @Override
    public DtTeachLocations selectDtTeachLocationsById(Long id)
    {
        return dtTeachLocationsMapper.selectDtTeachLocationsById(id);
    }

    /**
     * 查询培训过程位置数据列表
     * 
     * @param dtTeachLocations 培训过程位置数据
     * @return 培训过程位置数据
     */
    @Override
    public List<DtTeachLocations> selectDtTeachLocationsList(DtTeachLocations dtTeachLocations)
    {
        return dtTeachLocationsMapper.selectDtTeachLocationsList(dtTeachLocations);
    }

    /**
     * 新增培训过程位置数据
     * 
     * @param dtTeachLocations 培训过程位置数据
     * @return 结果
     */
    @Override
    public int insertDtTeachLocations(DtTeachLocations dtTeachLocations)
    {
        return dtTeachLocationsMapper.insertDtTeachLocations(dtTeachLocations);
    }

    /**
     * 修改培训过程位置数据
     * 
     * @param dtTeachLocations 培训过程位置数据
     * @return 结果
     */
    @Override
    public int updateDtTeachLocations(DtTeachLocations dtTeachLocations)
    {
        return dtTeachLocationsMapper.updateDtTeachLocations(dtTeachLocations);
    }

    /**
     * 批量删除培训过程位置数据
     * 
     * @param ids 需要删除的培训过程位置数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachLocationsByIds(String ids)
    {
        return dtTeachLocationsMapper.deleteDtTeachLocationsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除培训过程位置数据信息
     * 
     * @param id 培训过程位置数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachLocationsById(Long id)
    {
        return dtTeachLocationsMapper.deleteDtTeachLocationsById(id);
    }
}
