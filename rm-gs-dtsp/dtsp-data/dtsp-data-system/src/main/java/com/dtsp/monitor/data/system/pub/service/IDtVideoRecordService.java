package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtVideoRecord;

import java.util.List;

public interface IDtVideoRecordService extends IService<DtVideoRecord>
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
     * 批量删除培训过程视频资料
     *
     * @param ids 需要删除的培训过程视频资料主键集合
     * @return 结果
     */
    public int deleteDtVideoRecordByIds(String ids);

    /**
     * 删除培训过程视频资料信息
     *
     * @param id 培训过程视频资料主键
     * @return 结果
     */
    public int deleteDtVideoRecordById(Long id);
}
