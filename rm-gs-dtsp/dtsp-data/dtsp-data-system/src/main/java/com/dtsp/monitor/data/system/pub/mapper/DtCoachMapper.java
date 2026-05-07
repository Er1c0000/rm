package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.CoachDistrictVo;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface DtCoachMapper  extends BaseMapper<DtCoach> {

    int deleteByPrimaryKey(Integer id);

    int insert(DtCoach record);

    int insertSelective(DtCoach record);

    DtCoach selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(DtCoach record);

    int updateByPrimaryKey(DtCoach record);

    DtCoach queryByIdcard(@Param("idcard")String idcard);

    DtCoach queryByCoachnum(@Param("coachnum")String coachnum);
    /**
     * 查询教练信息
     *
     * @param id 教练信息主键
     * @return 教练信息
     */
    DtCoach selectDtCoachById(Long id);

    /**
     * 查询教练信息列表
     *
     * @param dtCoach 教练信息
     * @return 教练信息集合
     */
    List<DtCoach> selectDtCoachList(DtCoach dtCoach);

    /**
     * 新增教练信息
     *
     * @param dtCoach 教练信息
     * @return 结果
     */
    int insertDtCoach(DtCoach dtCoach);

    /**
     * 修改教练信息
     *
     * @param dtCoach 教练信息
     * @return 结果
     */
    int updateDtCoach(DtCoach dtCoach);

    /**
     * 删除教练信息
     *
     * @param id 教练信息主键
     * @return 结果
     */
    int deleteDtCoachById(Integer id);

    /**
     * 批量删除教练信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDtCoachByIds(String[] ids);

    int calCoachCnt(List<Long> jurids,List<Long> schoolids);

    int changeBusistatus(DtCoach dtCoach);
    /**
     * 查询区域教练
     *
     */
    List<CoachDistrictVo> queryCoachByDistrict(List<Long> jurids,List<Long> schoolids);

    List<DtCoach> queryDtCoachList(DtCoach dtCoach);

    List<DtCoach> selectCoachListByIdcards(Set<String> idcards);

    /**
     * 查询今日审核
     *
     */
    Long queryCoachCheckByDistrict(List<Long> jurids, List<Long> schoolids);

    /**
     * 查询未审核
     *
     */
    Long queryCoachUnCheckByDistrict(List<Long> jurids, List<Long> schoolids);
}