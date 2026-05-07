package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtStatusChange;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 营业状态变更Service接口
 * 
 * @author sh
 * @date 2025-06-22
 */
public interface IDtStatusChangeService extends IService<DtStatusChange>
{
    /**
     * 查询营业状态变更
     * 
     * @param id 营业状态变更主键
     * @return 营业状态变更
     */
    public DtStatusChange selectDtStatusChangeById(Long id);

    /**
     * 查询营业状态变更列表
     * 
     * @param dtStatusChange 营业状态变更
     * @return 营业状态变更集合
     */
    public List<DtStatusChange> selectDtStatusChangeList(DtStatusChange dtStatusChange);

    /**
     * 新增营业状态变更
     * 
     * @param dtStatusChange 营业状态变更
     * @return 结果
     */
    public int insertDtStatusChange(DtStatusChange dtStatusChange);

    /**
     * 修改营业状态变更
     * 
     * @param dtStatusChange 营业状态变更
     * @return 结果
     */
    public int updateDtStatusChange(DtStatusChange dtStatusChange);

    /**
     * 批量删除营业状态变更
     * 
     * @param ids 需要删除的营业状态变更主键集合
     * @return 结果
     */
    public int deleteDtStatusChangeByIds(String ids);

    /**
     * 删除营业状态变更信息
     * 
     * @param id 营业状态变更主键
     * @return 结果
     */
    public int deleteDtStatusChangeById(Long id);
}
