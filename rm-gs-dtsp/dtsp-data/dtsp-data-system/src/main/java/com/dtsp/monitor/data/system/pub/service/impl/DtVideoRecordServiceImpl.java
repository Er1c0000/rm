package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtVideoRecord;
import com.dtsp.monitor.data.system.pub.mapper.DtVideoRecordMapper;
import com.dtsp.monitor.data.system.pub.service.IDtVideoRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DtVideoRecordServiceImpl extends ServiceImpl<DtVideoRecordMapper, DtVideoRecord> implements IDtVideoRecordService
{
    @Autowired
    private DtVideoRecordMapper dtVideoRecordMapper;

    /**
     * 查询培训过程视频资料
     *
     * @param id 培训过程视频资料主键
     * @return 培训过程视频资料
     */
    @Override
    public DtVideoRecord selectDtVideoRecordById(Long id)
    {
        return dtVideoRecordMapper.selectDtVideoRecordById(id);
    }

    /**
     * 查询培训过程视频资料列表
     *
     * @param dtVideoRecord 培训过程视频资料
     * @return 培训过程视频资料
     */
    @Override
    public List<DtVideoRecord> selectDtVideoRecordList(DtVideoRecord dtVideoRecord)
    {
        return dtVideoRecordMapper.selectDtVideoRecordList(dtVideoRecord);
    }

    /**
     * 新增培训过程视频资料
     *
     * @param dtVideoRecord 培训过程视频资料
     * @return 结果
     */
    @Override
    public int insertDtVideoRecord(DtVideoRecord dtVideoRecord)
    {
        return dtVideoRecordMapper.insertDtVideoRecord(dtVideoRecord);
    }

    /**
     * 修改培训过程视频资料
     *
     * @param dtVideoRecord 培训过程视频资料
     * @return 结果
     */
    @Override
    public int updateDtVideoRecord(DtVideoRecord dtVideoRecord)
    {
        return dtVideoRecordMapper.updateDtVideoRecord(dtVideoRecord);
    }

    /**
     * 批量删除培训过程视频资料
     *
     * @param ids 需要删除的培训过程视频资料主键
     * @return 结果
     */
    @Override
    public int deleteDtVideoRecordByIds(String ids)
    {
        return dtVideoRecordMapper.deleteDtVideoRecordByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除培训过程视频资料信息
     *
     * @param id 培训过程视频资料主键
     * @return 结果
     */
    @Override
    public int deleteDtVideoRecordById(Long id)
    {
        return dtVideoRecordMapper.deleteDtVideoRecordById(id);
    }
}
