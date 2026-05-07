package com.dtsp.monitor.data.system.pub.mapper;

import java.time.LocalDateTime;
import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.CarDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.StudentDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentResponse;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentVo;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * 学员Mapper接口
 * 
 * @author sh
 * @date 2024-06-24
 */
@Repository
public interface DtStudentMapper extends BaseMapper<DtStudent>
{
    /**
     * 查询学员
     * 
     * @param id 学员主键
     * @return 学员
     */
    public DtStudent selectDtStudentById(Integer id);

    /**
     * 查询学员列表
     * 
     * @param dtStudent 学员
     * @return 学员集合
     */
    public List<DtStudent> selectDtStudentList(DtStudent dtStudent);

    /**
     * 新增学员
     * 
     * @param dtStudent 学员
     * @return 结果
     */
    public int insertDtStudent(DtStudent dtStudent);

    /**
     * 修改学员
     * 
     * @param dtStudent 学员
     * @return 结果
     */
    public int updateDtStudent(DtStudent dtStudent);

    /**
     * 删除学员
     * 
     * @param id 学员主键
     * @return 结果
     */
    public int deleteDtStudentById(Integer id);

    /**
     * 批量删除学员
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtStudentByIds(String[] ids);

    DtStudent queryByStunum(@Param("stunum") String stunum);

    DtStudent queryByIdcard(@Param("cardtype")String cardtype,@Param("idcard") String idcard);

    List<DtStudentResponse> selectStudentList(DtStudentQuery dtStudent);

    DtStudentVo selectStudentVo(Integer id);

    DtStudentVo selectDtStudentVoByStunum(String stunum);
    /**
     * 统计时间内新增学员数量
     */
    int calStudentCntBetweenTime(@Param("startTime")LocalDateTime startTime, @Param("endTime")LocalDateTime endTime,List<Long> jurids,List<Long> schoolids);
    /**
     * 查询区域学员
     *
     */
    List<StudentDistrictVo> queryStudentByDistrict(@Param("startTime")LocalDateTime startTime,List<Long> jurids,List<Long> schoolids);

    List<DtStudentResponse> queryDtStudentList(DtStudentQuery dtStudent);
}
