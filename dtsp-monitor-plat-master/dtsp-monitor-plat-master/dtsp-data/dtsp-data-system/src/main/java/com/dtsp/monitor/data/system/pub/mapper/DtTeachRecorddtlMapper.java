package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.StudentDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.SubjectDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordDtlQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordDtlResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DtTeachRecorddtlMapper extends BaseMapper<DtTeachRecorddtl> {
    /**
     * 查询学员电子教学日志详情
     *
     * @param id 学员电子教学日志详情主键
     * @return 学员电子教学日志详情
     */
    public DtTeachRecorddtl selectDtTeachRecorddtlById(Long id);

    /**
     * 查询学员电子教学日志详情列表
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 学员电子教学日志详情集合
     */
    public List<DtTeachRecorddtl> selectDtTeachRecorddtlList(DtTeachRecorddtl dtTeachRecorddtl);

    /**
     * 新增学员电子教学日志详情
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 结果
     */
    public int insertDtTeachRecorddtl(DtTeachRecorddtl dtTeachRecorddtl);

    /**
     * 修改学员电子教学日志详情
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 结果
     */
    public int updateDtTeachRecorddtl(DtTeachRecorddtl dtTeachRecorddtl);

    /**
     * 删除学员电子教学日志详情
     *
     * @param id 学员电子教学日志详情主键
     * @return 结果
     */
    public int deleteDtTeachRecorddtlById(Long id);

    /**
     * 批量删除学员电子教学日志详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTeachRecorddtlByIds(String[] ids);

    public List<DtTeachRecorddtl> queryTeachRecorddtlList(@Param("stunum") String stunum, @Param("recnums") List<String> recnums);

    /**
     * 查询学员电子教学日志详情列表
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 学员电子教学日志详情集合
     */
    List<DtTeachRecordDtlResponse> selectTeachRecorddtlList(DtTeachRecordDtlQuery dtTeachRecorddtl);

    /**
     * 查询学员电子教学日志详情
     *
     * @param id 学员电子教学日志详情主键
     * @return 学员电子教学日志详情
     */
    DtTeachRecordDtlResponse queryDtTeachRecorddtlById(Long id);


    /**
     * 查询区域学员
     *
     */
    List<SubjectDistrictVo> querySubjectByDistrict(@Param("startTime") LocalDateTime startTime,List<Long> jurids,List<Long> schoolids);
}
