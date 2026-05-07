package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.StudentGraduateVo;
import com.dtsp.monitor.data.system.pub.domain.DtStudentGraduate;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 学员结业Mapper接口
 *
 * @author sh
 * @date 2024-07-15
 */
@Repository
public interface DtStudentGraduateMapper extends BaseMapper<DtStudentGraduate>
{
    /**
     * 查询学员结业
     *
     * @param id 学员结业主键
     * @return 学员结业
     */
    public DtStudentGraduate selectDtStudentGraduateById(Long id);

    /**
     * 查询学员结业列表
     *
     * @param dtStudentGraduate 学员结业
     * @return 学员结业集合
     */
    public List<DtStudentGraduate> selectDtStudentGraduateList(DtStudentGraduate dtStudentGraduate);

    /**
     * 新增学员结业
     *
     * @param dtStudentGraduate 学员结业
     * @return 结果
     */
    public int insertDtStudentGraduate(DtStudentGraduate dtStudentGraduate);

    /**
     * 修改学员结业
     *
     * @param dtStudentGraduate 学员结业
     * @return 结果
     */
    public int updateDtStudentGraduate(DtStudentGraduate dtStudentGraduate);

    /**
     * 删除学员结业
     *
     * @param id 学员结业主键
     * @return 结果
     */
    public int deleteDtStudentGraduateById(Long id);

    /**
     * 批量删除学员结业
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtStudentGraduateByIds(String[] ids);

    List<DtStudentGraduate> selectDtStudentGraduateDtlById(Long id);
    /**
     * 统计时间内新增结业数量
     */
    int calGraduatetCntBetweenTime(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime,List<Long> jurids,List<Long> schoolids);

    StudentGraduateVo selectStudentGraduateById(Long id);
}