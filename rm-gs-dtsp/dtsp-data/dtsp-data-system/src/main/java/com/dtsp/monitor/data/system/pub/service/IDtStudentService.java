package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.CalStudentVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentResponse;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentVo;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 学员Service接口
 *
 * @author sh
 * @date 2024-06-24
 */
public interface IDtStudentService extends IService<DtStudent> {
    /**
     * 查询学员
     *
     * @param id 学员主键
     * @return 学员
     */
    DtStudent selectDtStudentById(Integer id);

    /**
     * 查询学员列表
     *
     * @param dtStudent 学员
     * @return 学员集合
     */
    List<DtStudent> selectDtStudentList(DtStudent dtStudent);

    /**
     * 新增学员
     *
     * @param dtStudent 学员
     * @return 结果
     */
    int insertDtStudent(DtStudent dtStudent);

    /**
     * 修改学员
     *
     * @param dtStudent 学员
     * @return 结果
     */
    int updateDtStudent(DtStudent dtStudent);

    /**
     * 批量删除学员
     *
     * @param ids 需要删除的学员主键集合
     * @return 结果
     */
    int deleteDtStudentByIds(String ids);

    /**
     * 删除学员信息
     *
     * @param id 学员主键
     * @return 结果
     */
    int deleteDtStudentById(Integer id);

    DtStudent queryByIdcard(String cardtype, String idcard);

    DtStudent queryByStunum(String stunum);

    /**
     * 查询学员列表
     *
     * @param dtStudent 学员
     * @return 学员集合
     */
    List<DtStudentResponse> selectStudentList(DtStudentQuery dtStudent);

    /**
     * 查询学员
     *
     * @param id 学员主键
     * @return 学员
     */
    DtStudentVo selectDtStudentVoById(Integer id);

    DtStudentVo selectDtStudentVoByStunum(String stunum);

    List<DtStudent> querychangeRecord(Integer id);

    /**
     * 统计时间内新增学员数量
     */
    int calStudentCntBetweenTime(LocalDateTime startTime, LocalDateTime endTime,List<Long> jurids,List<Long> schoolids);

    /**
     * 统计时间内学员数量
     */
    List<CalStudentVo> calStudentByDistrict();
}
