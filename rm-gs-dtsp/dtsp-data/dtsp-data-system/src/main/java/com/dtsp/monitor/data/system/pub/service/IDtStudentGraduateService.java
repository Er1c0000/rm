package com.dtsp.monitor.data.system.pub.service;

import java.time.LocalDateTime;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.StudentGraduateVo;
import com.dtsp.monitor.data.system.pub.domain.DtStudentGraduate;

/**
 * @version 1.8
 * @注释  学员结业表Service
 * @Author liuchuanping
 * @Date 2024-07-18 14:25
 */
public interface IDtStudentGraduateService extends IService<DtStudentGraduate>
{
    /**
     * 查询学员结业
     * 
     * @param id 学员结业主键
     * @return 学员结业
     */
    DtStudentGraduate selectDtStudentGraduateById(Long id);

    /**
     * 查询学员结业列表
     * 
     * @param dtStudentGraduate 学员结业
     * @return 学员结业集合
     */
    List<DtStudentGraduate> selectDtStudentGraduateList(DtStudentGraduate dtStudentGraduate);

    /**
     * 新增学员结业
     * 
     * @param dtStudentGraduate 学员结业
     * @return 结果
     */
    int insertDtStudentGraduate(DtStudentGraduate dtStudentGraduate);

    /**
     * 修改学员结业
     * 
     * @param dtStudentGraduate 学员结业
     * @return 结果
     */
    int updateDtStudentGraduate(DtStudentGraduate dtStudentGraduate);

    /**
     * 批量删除学员结业
     * 
     * @param ids 需要删除的学员结业主键集合
     * @return 结果
     */
    int deleteDtStudentGraduateByIds(String ids);

    /**
     * 删除学员结业信息
     * 
     * @param id 学员结业主键
     * @return 结果
     */
    int deleteDtStudentGraduateById(Long id);

    List<DtStudentGraduate> selectDtStudentGraduateDtlById(Long id);

    List<DtStudentGraduate> selectDtUniqueName(DtStudentGraduate dtStudentGraduate);
    /**
     * 统计时间内新增结业数量
     */
    int calGraduatetCntBetweenTime(LocalDateTime startTime, LocalDateTime endTime,List<Long> jurids,List<Long> schoolids);

    /**
     * 查询学员结业
     *
     * @param id 学员结业主键
     * @return 学员结业
     */
    StudentGraduateVo selectStudentGraduateById(Long id);
}
