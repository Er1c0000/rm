package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionRegionMapper;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdictionRegion;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionRegionService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 管辖区路面培训路段Service业务层处理
 * 
 * @author sh
 * @date 2024-08-06
 */
@Service
public class DtJurisdictionRegionServiceImpl extends ServiceImpl<DtJurisdictionRegionMapper, DtJurisdictionRegion> implements IDtJurisdictionRegionService
{
    @Autowired
    private DtJurisdictionRegionMapper dtJurisdictionRegionMapper;

    /**
     * 查询管辖区路面培训路段
     * 
     * @param id 管辖区路面培训路段主键
     * @return 管辖区路面培训路段
     */
    @Override
    public DtJurisdictionRegion selectDtJurisdictionRegionById(Long id)
    {
        return dtJurisdictionRegionMapper.selectDtJurisdictionRegionById(id);
    }

    /**
     * 查询管辖区路面培训路段列表
     * 
     * @param dtJurisdictionRegion 管辖区路面培训路段
     * @return 管辖区路面培训路段
     */
    @Override
    public List<DtJurisdictionRegion> selectDtJurisdictionRegionList(DtJurisdictionRegion dtJurisdictionRegion)
    {
        return dtJurisdictionRegionMapper.selectDtJurisdictionRegionList(dtJurisdictionRegion);
    }

    /**
     * 新增管辖区路面培训路段
     * 
     * @param dtJurisdictionRegion 管辖区路面培训路段
     * @return 结果
     */
    @Override
    public int insertDtJurisdictionRegion(DtJurisdictionRegion dtJurisdictionRegion)
    {
        //dtJurisdictionRegion.setCreateTime(DateUtils.getNowDate());
        return dtJurisdictionRegionMapper.insertDtJurisdictionRegion(dtJurisdictionRegion);
    }

    /**
     * 修改管辖区路面培训路段
     * 
     * @param dtJurisdictionRegion 管辖区路面培训路段
     * @return 结果
     */
    @Override
    public int updateDtJurisdictionRegion(DtJurisdictionRegion dtJurisdictionRegion)
    {
        //dtJurisdictionRegion.setUpdateTime(DateUtils.getNowDate());
        return dtJurisdictionRegionMapper.updateDtJurisdictionRegion(dtJurisdictionRegion);
    }

    /**
     * 批量删除管辖区路面培训路段
     * 
     * @param ids 需要删除的管辖区路面培训路段主键
     * @return 结果
     */
    @Override
    public int deleteDtJurisdictionRegionByIds(String ids)
    {
        return dtJurisdictionRegionMapper.deleteDtJurisdictionRegionByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除管辖区路面培训路段信息
     * 
     * @param id 管辖区路面培训路段主键
     * @return 结果
     */
    @Override
    public int deleteDtJurisdictionRegionById(Long id)
    {
        return dtJurisdictionRegionMapper.deleteDtJurisdictionRegionById(id);
    }
}
