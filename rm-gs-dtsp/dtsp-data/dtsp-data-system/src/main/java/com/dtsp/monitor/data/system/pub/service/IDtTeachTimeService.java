package com.dtsp.monitor.data.system.pub.service;

import java.util.List;

import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachTimeResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachTime;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 学员教学日志学时记录Service接口
 *
 * @author sh
 * @date 2024-07-13
 */
public interface IDtTeachTimeService extends IService<DtTeachTime> {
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
     * 批量删除学员教学日志学时记录
     *
     * @param ids 需要删除的学员教学日志学时记录主键集合
     * @return 结果
     */
    int deleteDtTeachTimeByIds(String ids);

    /**
     * 删除学员教学日志学时记录信息
     *
     * @param id 学员教学日志学时记录主键
     * @return 结果
     */
    int deleteDtTeachTimeById(Long id);

    /**
     * 查询学员教学日志学时记录列表
     *
     * @param classId 学员教学日志学时记录
     * @return 学员教学日志学时记录集合
     */
    List<DtTeachTimeResponse> selectTeachTimeList(String classId);

}
