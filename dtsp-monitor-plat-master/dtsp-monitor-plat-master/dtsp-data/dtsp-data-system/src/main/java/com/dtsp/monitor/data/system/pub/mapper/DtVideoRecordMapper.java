package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtVideoRecord;

import java.util.List;

public interface DtVideoRecordMapper extends BaseMapper<DtVideoRecord>
{
    /**
     * 查询培训过程视频资料
     *
     * @param id 培训过程视频资料主键
     * @return 培训过程视频资料
     */
    public DtVideoRecord selectDtVideoRecordById(Long id);

    /**
     * 查询培训过程视频资料列表
     *
     * @param dtVideoRecord 培训过程视频资料
     * @return 培训过程视频资料集合
     */
    public List<DtVideoRecord> selectDtVideoRecordList(DtVideoRecord dtVideoRecord);

    /**
     * 新增培训过程视频资料
     *
     * @param dtVideoRecord 培训过程视频资料
     * @return 结果
     */
    public int insertDtVideoRecord(DtVideoRecord dtVideoRecord);

    /**
     * 修改培训过程视频资料
     *
     * @param dtVideoRecord 培训过程视频资料
     * @return 结果
     */
    public int updateDtVideoRecord(DtVideoRecord dtVideoRecord);

    /**
     * 删除培训过程视频资料
     *
     * @param id 培训过程视频资料主键
     * @return 结果
     */
    public int deleteDtVideoRecordById(Long id);

    /**
     * 批量删除培训过程视频资料
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtVideoRecordByIds(String[] ids);
}