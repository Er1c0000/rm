package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;

import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubjectReexam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Repository;

/**
 * 学员阶段培训复核Mapper接口
 * 
 * @author sh
 * @date 2024-07-13
 */
@Repository
public interface DtTeachSubjectReexamMapper extends BaseMapper<DtTeachSubjectReexam>
{
    /**
     * 查询学员阶段培训复核
     * 
     * @param id 学员阶段培训复核主键
     * @return 学员阶段培训复核
     */
    public DtTeachSubjectReexam selectDtTeachSubjectReexamById(Long id);

    /**
     * 查询学员阶段培训复核列表
     * 
     * @param dtTeachSubjectReexam 学员阶段培训复核
     * @return 学员阶段培训复核集合
     */
    public List<DtTeachSubjectReexam> selectDtTeachSubjectReexamList(DtTeachSubjectReexam dtTeachSubjectReexam);

    /**
     * 新增学员阶段培训复核
     * 
     * @param dtTeachSubjectReexam 学员阶段培训复核
     * @return 结果
     */
    public int insertDtTeachSubjectReexam(DtTeachSubjectReexam dtTeachSubjectReexam);

    /**
     * 修改学员阶段培训复核
     * 
     * @param dtTeachSubjectReexam 学员阶段培训复核
     * @return 结果
     */
    public int updateDtTeachSubjectReexam(DtTeachSubjectReexam dtTeachSubjectReexam);

    /**
     * 删除学员阶段培训复核
     * 
     * @param id 学员阶段培训复核主键
     * @return 结果
     */
    public int deleteDtTeachSubjectReexamById(Long id);

    /**
     * 批量删除学员阶段培训复核
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTeachSubjectReexamByIds(String[] ids);

    /**
     * 查询学员阶段培训列表
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 学员阶段培训集合
     */
    public List<DtTeachSubjectResponse> selectTeachSubjectList(DtTeachSubjectQuery dtTeachSubject);
}
