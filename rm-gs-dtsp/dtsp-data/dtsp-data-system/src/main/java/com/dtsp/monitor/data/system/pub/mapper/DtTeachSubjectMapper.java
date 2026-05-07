package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubject;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DtTeachSubjectMapper extends BaseMapper<DtTeachSubject> {
    /**
     * 查询学员阶段培训
     *
     * @param id 学员阶段培训主键
     * @return 学员阶段培训
     */
    public DtTeachSubject selectDtTeachSubjectById(Long id);

    /**
     * 查询学员阶段培训列表
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 学员阶段培训集合
     */
    public List<DtTeachSubject> selectDtTeachSubjectList(DtTeachSubject dtTeachSubject);

    /**
     * 新增学员阶段培训
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 结果
     */
    public int insertDtTeachSubject(DtTeachSubject dtTeachSubject);

    /**
     * 修改学员阶段培训
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 结果
     */
    public int updateDtTeachSubject(DtTeachSubject dtTeachSubject);

    /**
     * 删除学员阶段培训
     *
     * @param id 学员阶段培训主键
     * @return 结果
     */
    public int deleteDtTeachSubjectById(Long id);

    /**
     * 批量删除学员阶段培训
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTeachSubjectByIds(String[] ids);

    DtTeachSubject queryTeachSubject(@Param("stunum") String stunum, @Param("subject") Integer subject);

    int changeCheckStatus(String[] ids, Integer checkStatus, String updateBy);

    List<DtTeachSubject> selectNeedCheckList(DtTeachSubject dtTeachSubject);

    List<DtTeachSubjectResponse> selectTeachSubjectList(DtTeachSubjectQuery dtTeachSubject);
}

