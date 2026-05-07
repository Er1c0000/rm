package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtComplaint;

import java.util.List;

/**
 * 投诉信息Service接口
 *
 * @author sh
 * @date 2024-07-09
 */
public interface IDtComplaintService extends IService<DtComplaint> {

    /**
     * @Author liuchuanping
     * @Description //TODO 查询所有投诉信息列表
     * @Date 2024/07/18 14:54
     * @Param * @param null
     * @return * @return {@link list }
     **/
    List<DtComplaint> selectComplatinList(DtComplaint dtComplaint);

    /**
     * @Author liuchuanping
     * @Description //TODO id 投诉信息主键
     * @Date 2024/07/18 15:12
     * @Param * @param null
     * @return * @return {@link null }
     **/
    public DtComplaint selectComplatinById(Long id);


    /**
     * 查询投诉信息
     *
     * @param id 投诉信息主键
     * @return 投诉信息
     */
    public DtComplaint selectDtComplaintById(Long id);

    /**
     * 查询投诉信息列表
     *
     * @param dtComplaint 投诉信息
     * @return 投诉信息集合
     */
    public List<DtComplaint> selectDtComplaintList(DtComplaint dtComplaint);

    /**
     * 新增投诉信息
     *
     * @param dtComplaint 投诉信息
     * @return 结果
     */
    public int insertDtComplaint(DtComplaint dtComplaint);

    /**
     * 修改投诉信息
     *
     * @param dtComplaint 投诉信息
     * @return 结果
     */
    public int updateDtComplaint(DtComplaint dtComplaint);

    /**
     * 批量删除投诉信息
     *
     * @param ids 需要删除的投诉信息主键集合
     * @return 结果
     */
    public int deleteDtComplaintByIds(String ids);

    /**
     * 删除投诉信息信息
     *
     * @param id 投诉信息主键
     * @return 结果
     */
    public int deleteDtComplaintById(Long id);

    List<DtComplaint> complaintquery(String inscode, String startDate, String endDate);
}