package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.dtsp.monitor.data.system.pub.mapper.DtTcpDeviceLocationsMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTcpDeviceLocations;
import com.dtsp.monitor.data.system.pub.service.IDtTcpDeviceLocationsService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp上传轨迹数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-13
 */
@Service
public class DtTcpDeviceLocationsServiceImpl extends ServiceImpl<DtTcpDeviceLocationsMapper, DtTcpDeviceLocations> implements IDtTcpDeviceLocationsService
{
    @Autowired
    private DtTcpDeviceLocationsMapper dtTcpDeviceLocationsMapper;

    /**
     * 查询tcp上传轨迹数据
     * 
     * @param id tcp上传轨迹数据主键
     * @return tcp上传轨迹数据
     */
    @Override
    public DtTcpDeviceLocations selectDtTcpDeviceLocationsById(Long id)
    {
        return dtTcpDeviceLocationsMapper.selectDtTcpDeviceLocationsById(id);
    }

    /**
     * 查询tcp上传轨迹数据列表
     * 
     * @param dtTcpDeviceLocations tcp上传轨迹数据
     * @return tcp上传轨迹数据
     */
    @Override
    public List<DtTcpDeviceLocations> selectDtTcpDeviceLocationsList(DtTcpDeviceLocations dtTcpDeviceLocations)
    {
        return dtTcpDeviceLocationsMapper.selectDtTcpDeviceLocationsList(dtTcpDeviceLocations);
    }

    /**
     * 新增tcp上传轨迹数据
     * 
     * @param dtTcpDeviceLocations tcp上传轨迹数据
     * @return 结果
     */
    @Override
    public int insertDtTcpDeviceLocations(DtTcpDeviceLocations dtTcpDeviceLocations)
    {
        //dtTcpDeviceLocations.setCreateTime(DateUtils.getNowDate());
        return dtTcpDeviceLocationsMapper.insertDtTcpDeviceLocations(dtTcpDeviceLocations);
    }

    /**
     * 修改tcp上传轨迹数据
     * 
     * @param dtTcpDeviceLocations tcp上传轨迹数据
     * @return 结果
     */
    @Override
    public int updateDtTcpDeviceLocations(DtTcpDeviceLocations dtTcpDeviceLocations)
    {
        //dtTcpDeviceLocations.setUpdateTime(DateUtils.getNowDate());
        return dtTcpDeviceLocationsMapper.updateDtTcpDeviceLocations(dtTcpDeviceLocations);
    }

    /**
     * 批量删除tcp上传轨迹数据
     * 
     * @param ids 需要删除的tcp上传轨迹数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpDeviceLocationsByIds(String ids)
    {
        return dtTcpDeviceLocationsMapper.deleteDtTcpDeviceLocationsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp上传轨迹数据信息
     * 
     * @param id tcp上传轨迹数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpDeviceLocationsById(Long id)
    {
        return dtTcpDeviceLocationsMapper.deleteDtTcpDeviceLocationsById(id);
    }
}
