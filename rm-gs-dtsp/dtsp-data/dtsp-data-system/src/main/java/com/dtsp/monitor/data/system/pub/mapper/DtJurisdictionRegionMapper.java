package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdictionRegion;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 管辖区路面培训路段Mapper接口
 * 
 * @author sh
 * @date 2024-08-06
 */
public interface DtJurisdictionRegionMapper extends BaseMapper<DtJurisdictionRegion>
{
    /**
     * 查询管辖区路面培训路段
     * 
     * @param id 管辖区路面培训路段主键
     * @return 管辖区路面培训路段
     */
    public DtJurisdictionRegion selectDtJurisdictionRegionById(Long id);

    /**
     * 查询管辖区路面培训路段列表
     * 
     * @param dtJurisdictionRegion 管辖区路面培训路段
     * @return 管辖区路面培训路段集合
     */
    public List<DtJurisdictionRegion> selectDtJurisdictionRegionList(DtJurisdictionRegion dtJurisdictionRegion);

    /**
     * 新增管辖区路面培训路段
     * 
     * @param dtJurisdictionRegion 管辖区路面培训路段
     * @return 结果
     */
    public int insertDtJurisdictionRegion(DtJurisdictionRegion dtJurisdictionRegion);

    /**
     * 修改管辖区路面培训路段
     * 
     * @param dtJurisdictionRegion 管辖区路面培训路段
     * @return 结果
     */
    public int updateDtJurisdictionRegion(DtJurisdictionRegion dtJurisdictionRegion);

    /**
     * 删除管辖区路面培训路段
     * 
     * @param id 管辖区路面培训路段主键
     * @return 结果
     */
    public int deleteDtJurisdictionRegionById(Long id);

    /**
     * 批量删除管辖区路面培训路段
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtJurisdictionRegionByIds(String[] ids);

    void deleteRegionByJuridId(Long jurid);
}
