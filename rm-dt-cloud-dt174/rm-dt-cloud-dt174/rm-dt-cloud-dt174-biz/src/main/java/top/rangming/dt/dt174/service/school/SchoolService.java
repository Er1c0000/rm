package top.rangming.dt.dt174.service.school;

import java.util.*;
import javax.validation.*;
import top.rangming.dt.dt174.controller.admin.school.vo.SchoolPageReqVO;
import top.rangming.dt.dt174.controller.admin.school.vo.SchoolRateStatRespVO;
import top.rangming.dt.dt174.controller.admin.school.vo.SchoolSaveReqVO;
import top.rangming.dt.dt174.controller.admin.school.vo.StudentStatisticsRespVO;
import top.rangming.dt.dt174.dal.dataobject.school.SchoolDO;
import top.rangming.dt.framework.common.pojo.PageResult;

/**
 * 培训机构表，即驾校 Service 接口
 *
 * @author KB
 */
public interface SchoolService {

    /**
     * 创建培训机构表，即驾校
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSchool(@Valid SchoolSaveReqVO createReqVO);

    /**
     * 更新培训机构表，即驾校
     *
     * @param updateReqVO 更新信息
     */
    void updateSchool(@Valid SchoolSaveReqVO updateReqVO);

    /**
     * 删除培训机构表，即驾校
     *
     * @param id 编号
     */
    void deleteSchool(Integer id);

    /**
     * 获得培训机构表，即驾校
     *
     * @param id 编号
     * @return 培训机构表，即驾校
     */
    SchoolDO getSchool(Integer id);

    /**
     * 获得培训机构表，即驾校分页
     *
     * @param pageReqVO 分页查询
     * @return 培训机构表，即驾校分页
     */
    PageResult<SchoolDO> getSchoolPage(SchoolPageReqVO pageReqVO);

    PageResult<SchoolDO> getSchoolAll(SchoolPageReqVO pageReqVO);


    List<SchoolDO> getSchoolList(List<String> schoolCodes);

    void updateSchool_Register(String schoolname, Integer syncStatus);

    Integer getJPschoolId(Integer id);

    PageResult<SchoolDO> getSchoolPageNew(SchoolPageReqVO pageReqVO);

   // Long countAllSchools(String[] inscodeArray);

   // List<String> getInscodeBySchoolIds(List<Long> school);

   // List<String> getInscodeByAreaIds(List<Long> region);


    SchoolDO getByName(String schoolName);

    StudentStatisticsRespVO getStudentStatistics(int schoolId);

    SchoolRateStatRespVO statSchoolRates(int schoolId);

    Long countAllSchools(String[] creditcodeArray);

    List<String> getCreditcodesBySchoolIds(List<Long> school);

    List<String> getCreditcodesByAreaIds(List<Long> region);
}