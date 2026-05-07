package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.Vo.SchoolDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStatusTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStuTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface DtSchoolMapper  extends BaseMapper<DtSchool> {

    DtSchool queryBySchoolName(@Param("schoolname")String schoolname);

    DtSchool queryByInscode(@Param("inscode")String inscode);

    /**
     * 查询培训机构，即驾校
     *
     * @param id 培训机构，即驾校主键
     * @return 培训机构，即驾校
     */
    DtSchool selectDtSchoolById(Long id);

    /**
     * 查询培训机构，即驾校列表
     *
     * @param dtSchool 培训机构，即驾校
     * @return 培训机构，即驾校集合
     */
    List<DtSchool> selectDtSchoolList(DtSchool dtSchool);

    List<DtSchoolStuTotalVo> selectDtSchoolStuList(DtSchool dtSchool);

    List<DtSchoolStatusTotalVo> selectDtSchoolStatusList(DtSchool dtSchool);
    /**
     * 新增培训机构，即驾校
     *
     * @param dtSchool 培训机构，即驾校
     * @return 结果
     */
    int insertDtSchool(DtSchool dtSchool);

    /**
     * 修改培训机构，即驾校
     *
     * @param dtSchool 培训机构，即驾校
     * @return 结果
     */
    int updateDtSchool(DtSchool dtSchool);

    /**
     * 删除培训机构，即驾校
     *
     * @param id 培训机构，即驾校主键
     * @return 结果
     */
    int deleteDtSchoolById(Long id);

    /**
     * 批量删除培训机构，即驾校
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDtSchoolByIds(String[] ids);

    int changeStatus(String[] array, Integer status);

    /**
     * 统计培训机构数量
     *
     */
    int calSchoolCnt(@Param(value = "jurids") List<Long> jurids,@Param(value = "schoolids") List<Long> schoolids);

    List<Long> selectSchoolidsByUserid(@Param(value = "userId")Long userId);

    /**
     * 查询区域培训机构
     */
    List<SchoolDistrictVo> querySchoolByDistrict(List<Long> jurids,List<Long> schoolids);

    /**
     * 根据区域统计培训机构
     */
    RealCntVo calSchoolCntByDistrict();

    List<DtSchool> queryByInscodes(Set<String> inscodes);

    List<DtSchool> queryBySchoolname(String schoolname);

    @Select("select c.`name` AS districtName from dt_school b LEFT JOIN dt_city c ON b.district = c.`code` GROUP BY c.`name`")
    List<String> queryGroupBySchoolname();

    /**
     * 查询今日审核
     *
     */
    Long querySchoolCheckByDistrict(List<Long> jurids, List<Long> schoolids);

    /**
     * 查询未审核
     *
     */
    Long querySchoolUnCheckByDistrict(List<Long> jurids, List<Long> schoolids);
}