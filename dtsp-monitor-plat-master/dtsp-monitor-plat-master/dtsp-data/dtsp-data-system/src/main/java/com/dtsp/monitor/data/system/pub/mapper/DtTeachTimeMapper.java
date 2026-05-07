package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;

import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachTimeResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachTime;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 学员教学日志学时记录Mapper接口
 *
 * @author sh
 * @date 2024-07-13
 */
public interface DtTeachTimeMapper extends BaseMapper<DtTeachTime> {
    /**
     * 查询学员教学日志学时记录
     *
     * @param id 学员教学日志学时记录主键
     * @return 学员教学日志学时记录
     */
    DtTeachTime selectDtTeachTimeById(Long id);

    /**
     * 查询学员教学日志学时记录列表
     *
     * @param dtTeachTime 学员教学日志学时记录
     * @return 学员教学日志学时记录集合
     */
    List<DtTeachTime> selectDtTeachTimeList(DtTeachTime dtTeachTime);

    /**
     * 新增学员教学日志学时记录
     *
     * @param dtTeachTime 学员教学日志学时记录
     * @return 结果
     */
    int insertDtTeachTime(DtTeachTime dtTeachTime);

    /**
     * 修改学员教学日志学时记录
     *
     * @param dtTeachTime 学员教学日志学时记录
     * @return 结果
     */
    int updateDtTeachTime(DtTeachTime dtTeachTime);

    /**
     * 删除学员教学日志学时记录
     *
     * @param id 学员教学日志学时记录主键
     * @return 结果
     */
    int deleteDtTeachTimeById(Long id);

    /**
     * 批量删除学员教学日志学时记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDtTeachTimeByIds(String[] ids);

    List<DtTeachTimeResponse> selectTeachTimeList(@Param("classId") String classId);
}
