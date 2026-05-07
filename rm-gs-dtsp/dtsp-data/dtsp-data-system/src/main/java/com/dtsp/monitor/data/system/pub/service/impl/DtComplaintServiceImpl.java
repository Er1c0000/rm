package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtComplaint;
import com.dtsp.monitor.data.system.pub.mapper.DtComplaintMapper;
import com.dtsp.monitor.data.system.pub.service.IDtComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 投诉信息Service业务层处理
 *
 * @author sh
 * @date 2024-07-09
 */
@Service
public class DtComplaintServiceImpl extends ServiceImpl<DtComplaintMapper, DtComplaint> implements IDtComplaintService {
    @Autowired
    private DtComplaintMapper dtComplaintMapper;

    /**
     * @return * @return {@link List<DtComplaint> }
     * @Author liuchuanping
     * @Description //TODO 查询所有投诉信息列表
     * @Date 2024/07/18 14:54
     * @Param * @param null
     **/
    @Override
    public List<DtComplaint> selectComplatinList(DtComplaint dtComplaint) {
        return dtComplaintMapper.selectComplainList(dtComplaint);
    }

    /**
     * @return * @return {@link null }
     * @Author liuchuanping
     * @Description //TODO id 投诉信息主键
     * @Date 2024/07/18 15:09
     * @Param * @param null
     **/
    @Override
    public DtComplaint selectComplatinById(Long id)   {
        return dtComplaintMapper.selectComplatinById(id);
    }

    /**
     * 查询投诉信息
     *
     * @param id 投诉信息主键
     * @return 投诉信息
     */
    @Override
    public DtComplaint selectDtComplaintById(Long id) {
        return dtComplaintMapper.selectDtComplaintById(id);
    }

    /**
     * 查询投诉信息列表
     *
     * @param dtComplaint 投诉信息
     * @return 投诉信息
     */
    @Override
    public List<DtComplaint> selectDtComplaintList(DtComplaint dtComplaint) {
        return dtComplaintMapper.selectDtComplaintList(dtComplaint);
    }

    /**
     * 新增投诉信息
     *
     * @param dtComplaint 投诉信息
     * @return 结果
     */
    @Override
    public int insertDtComplaint(DtComplaint dtComplaint) {
        return dtComplaintMapper.insertDtComplaint(dtComplaint);
    }

    /**
     * 修改投诉信息
     *
     * @param dtComplaint 投诉信息
     * @return 结果
     */
    @Override
    public int updateDtComplaint(DtComplaint dtComplaint) {
        return dtComplaintMapper.updateDtComplaint(dtComplaint);
    }

    /**
     * 批量删除投诉信息
     *
     * @param ids 需要删除的投诉信息主键
     * @return 结果
     */
    @Override
    public int deleteDtComplaintByIds(String ids) {
        return dtComplaintMapper.deleteDtComplaintByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除投诉信息信息
     *
     * @param id 投诉信息主键
     * @return 结果
     */
    @Override
    public int deleteDtComplaintById(Long id) {
        return dtComplaintMapper.deleteDtComplaintById(id);
    }

    @Override
    public List<DtComplaint> complaintquery(String inscode, String startDate, String endDate) {
        return dtComplaintMapper.complaintquery(inscode, startDate, endDate);
    }
}
