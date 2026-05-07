package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtStudentExam;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 学员考试成绩Service接口
 * 
 * @author sh
 * @date 2024-09-25
 */
public interface IDtStudentExamService extends IService<DtStudentExam>
{
    /**
     * 查询学员考试成绩
     * 
     * @param id 学员考试成绩主键
     * @return 学员考试成绩
     */
    public DtStudentExam selectDtStudentExamById(Long id);

    /**
     * 查询学员考试成绩列表
     * 
     * @param dtStudentExam 学员考试成绩
     * @return 学员考试成绩集合
     */
    public List<DtStudentExam> selectDtStudentExamList(DtStudentExam dtStudentExam);

    /**
     * 新增学员考试成绩
     * 
     * @param dtStudentExam 学员考试成绩
     * @return 结果
     */
    public int insertDtStudentExam(DtStudentExam dtStudentExam);

    /**
     * 修改学员考试成绩
     * 
     * @param dtStudentExam 学员考试成绩
     * @return 结果
     */
    public int updateDtStudentExam(DtStudentExam dtStudentExam);

    /**
     * 批量删除学员考试成绩
     * 
     * @param ids 需要删除的学员考试成绩主键集合
     * @return 结果
     */
    public int deleteDtStudentExamByIds(String ids);

    /**
     * 删除学员考试成绩信息
     * 
     * @param id 学员考试成绩主键
     * @return 结果
     */
    public int deleteDtStudentExamById(Long id);
}
