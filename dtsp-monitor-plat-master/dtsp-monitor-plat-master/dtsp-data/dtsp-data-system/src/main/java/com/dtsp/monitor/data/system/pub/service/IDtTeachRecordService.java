package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecord;

import java.util.List;

/**
 * 学员电子教学日志Service接口
 * 
 * @author sh
 * @date 2024-07-13
 */
public interface IDtTeachRecordService extends IService<DtTeachRecord>
{
    /**
     * 查询学员电子教学日志
     * 
     * @param id 学员电子教学日志主键
     * @return 学员电子教学日志
     */
    public DtTeachRecord selectDtTeachRecordById(Long id);

    /**
     * 查询学员电子教学日志列表
     * 
     * @param dtTeachRecord 学员电子教学日志
     * @return 学员电子教学日志集合
     */
    public List<DtTeachRecord> selectDtTeachRecordList(DtTeachRecord dtTeachRecord);

    /**
     * 新增学员电子教学日志
     * 
     * @param dtTeachRecord 学员电子教学日志
     * @return 结果
     */
    public int insertDtTeachRecord(DtTeachRecord dtTeachRecord);

    /**
     * 修改学员电子教学日志
     * 
     * @param dtTeachRecord 学员电子教学日志
     * @return 结果
     */
    public int updateDtTeachRecord(DtTeachRecord dtTeachRecord);

    /**
     * 批量删除学员电子教学日志
     * 
     * @param ids 需要删除的学员电子教学日志主键集合
     * @return 结果
     */
    public int deleteDtTeachRecordByIds(String ids);

    /**
     * 删除学员电子教学日志信息
     * 
     * @param id 学员电子教学日志主键
     * @return 结果
     */
    public int deleteDtTeachRecordById(Long id);

    /**
     * 查询学员电子教学日志
     *
     * @param inscode 学员电子教学日志主键
     * @param stunum 学员电子教学日志主键
     * @param subjectid 学员电子教学日志主键
     * @return 学员电子教学日志
     */
     DtTeachRecord selectDtTeachRecord(String inscode,String stunum,Integer subjectid);

    /**
     * 查询学员电子教学日志列表
     *
     * @param dtTeachRecord 学员电子教学日志
     * @return 学员电子教学日志集合
     */
    public List<DtTeachRecordResponse> selectTeachRecordList(DtTeachRecordQuery dtTeachRecord);
}
