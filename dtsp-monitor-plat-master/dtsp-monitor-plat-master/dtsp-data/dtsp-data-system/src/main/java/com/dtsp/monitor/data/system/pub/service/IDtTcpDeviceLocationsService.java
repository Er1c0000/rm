package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTcpDeviceLocations;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * tcp上传轨迹数据Service接口
 * 
 * @author sh
 * @date 2024-07-13
 */
public interface IDtTcpDeviceLocationsService extends IService<DtTcpDeviceLocations>
{
    /**
     * 查询tcp上传轨迹数据
     * 
     * @param id tcp上传轨迹数据主键
     * @return tcp上传轨迹数据
     */
    public DtTcpDeviceLocations selectDtTcpDeviceLocationsById(Long id);

    /**
     * 查询tcp上传轨迹数据列表
     * 
     * @param dtTcpDeviceLocations tcp上传轨迹数据
     * @return tcp上传轨迹数据集合
     */
    public List<DtTcpDeviceLocations> selectDtTcpDeviceLocationsList(DtTcpDeviceLocations dtTcpDeviceLocations);

    /**
     * 新增tcp上传轨迹数据
     * 
     * @param dtTcpDeviceLocations tcp上传轨迹数据
     * @return 结果
     */
    public int insertDtTcpDeviceLocations(DtTcpDeviceLocations dtTcpDeviceLocations);

    /**
     * 修改tcp上传轨迹数据
     * 
     * @param dtTcpDeviceLocations tcp上传轨迹数据
     * @return 结果
     */
    public int updateDtTcpDeviceLocations(DtTcpDeviceLocations dtTcpDeviceLocations);

    /**
     * 批量删除tcp上传轨迹数据
     * 
     * @param ids 需要删除的tcp上传轨迹数据主键集合
     * @return 结果
     */
    public int deleteDtTcpDeviceLocationsByIds(String ids);

    /**
     * 删除tcp上传轨迹数据信息
     * 
     * @param id tcp上传轨迹数据主键
     * @return 结果
     */
    public int deleteDtTcpDeviceLocationsById(Long id);
}
