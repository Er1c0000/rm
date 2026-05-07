package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtExamine;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 考核员信息Mapper接口
 *
 * @author sh
 * @date 2024-06-24
 */
@Repository
public interface DtExamineMapper extends BaseMapper<DtExamine> {
    /**
     * 查询考核员信息
     *
     * @param id 考核员信息主键
     * @return 考核员信息
     */
    DtExamine selectDtExamineById(Integer id);

    /**
     * 查询考核员信息列表
     *
     * @param dtExamine 考核员信息
     * @return 考核员信息集合
     */
    List<DtExamine> selectDtExamineList(DtExamine dtExamine);

    /**
     * 新增考核员信息
     *
     * @param dtExamine 考核员信息
     * @return 结果
     */
    int insertDtExamine(DtExamine dtExamine);

    /**
     * 修改考核员信息
     *
     * @param dtExamine 考核员信息
     * @return 结果
     */
    int updateDtExamine(DtExamine dtExamine);

    /**
     * 删除考核员信息
     *
     * @param id 考核员信息主键
     * @return 结果
     */
    int deleteDtExamineById(Integer id);

    /**
     * 批量删除考核员信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDtExamineByIds(String[] ids);

    DtExamine queryByIdcard(@Param("idcard") String idcard);

    DtExamine queryByExamnum(@Param("examnum") String examnum);


    /**
     * 查询今日审核
     *
     */
    Long queryExamineCheckByDistrict(List<Long> jurids, List<Long> schoolids);

    /**
     * 查询未审核
     *
     */
    Long queryExamineUnCheckByDistrict(List<Long> jurids, List<Long> schoolids);

}
