package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtStatusChangeMapper;
import com.dtsp.monitor.data.system.pub.domain.DtStatusChange;
import com.dtsp.monitor.data.system.pub.service.IDtStatusChangeService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 营业状态变更Service业务层处理
 * 
 * @author sh
 * @date 2025-06-22
 */
@Service
public class DtStatusChangeServiceImpl extends ServiceImpl<DtStatusChangeMapper, DtStatusChange> implements IDtStatusChangeService
{
    @Autowired
    private DtStatusChangeMapper dtStatusChangeMapper;

    /**
     * 查询营业状态变更
     * 
     * @param id 营业状态变更主键
     * @return 营业状态变更
     */
    @Override
    public DtStatusChange selectDtStatusChangeById(Long id)
    {
        return dtStatusChangeMapper.selectDtStatusChangeById(id);
    }

    /**
     * 查询营业状态变更列表
     * 
     * @param dtStatusChange 营业状态变更
     * @return 营业状态变更
     */
    @Override
    public List<DtStatusChange> selectDtStatusChangeList(DtStatusChange dtStatusChange)
    {
        return dtStatusChangeMapper.selectDtStatusChangeList(dtStatusChange);
    }

    /**
     * 新增营业状态变更
     * 
     * @param dtStatusChange 营业状态变更
     * @return 结果
     */
    @Override
    public int insertDtStatusChange(DtStatusChange dtStatusChange)
    {
        //dtStatusChange.setCreateTime(DateUtils.getNowDate());
        return dtStatusChangeMapper.insertDtStatusChange(dtStatusChange);
    }

    /**
     * 修改营业状态变更
     * 
     * @param dtStatusChange 营业状态变更
     * @return 结果
     */
    @Override
    public int updateDtStatusChange(DtStatusChange dtStatusChange)
    {
        return dtStatusChangeMapper.updateDtStatusChange(dtStatusChange);
    }

    /**
     * 批量删除营业状态变更
     * 
     * @param ids 需要删除的营业状态变更主键
     * @return 结果
     */
    @Override
    public int deleteDtStatusChangeByIds(String ids)
    {
        return dtStatusChangeMapper.deleteDtStatusChangeByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除营业状态变更信息
     * 
     * @param id 营业状态变更主键
     * @return 结果
     */
    @Override
    public int deleteDtStatusChangeById(Long id)
    {
        return dtStatusChangeMapper.deleteDtStatusChangeById(id);
    }
}
