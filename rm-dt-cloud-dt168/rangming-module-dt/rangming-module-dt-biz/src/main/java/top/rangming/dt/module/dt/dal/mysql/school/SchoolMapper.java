package top.rangming.dt.module.dt.dal.mysql.school;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.qualityevaluation.QualityEvaluationDO;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.school.vo.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 培训机构表，即驾校 Mapper
 *
 * @author KB
 */
@Mapper
public interface SchoolMapper extends BaseMapperX<SchoolDO> {

        default PageResult<SchoolDO> selectPage(SchoolPageReqVO reqVO) {
            return selectPage(reqVO, new LambdaQueryWrapperX<SchoolDO>()

                    .eqIfPresent(SchoolDO::getInscode, reqVO.getInscode())
                    .eqIfPresent(SchoolDO::getAreaId, reqVO.getAreaId())
                    .likeIfPresent(SchoolDO::getSchoolname, reqVO.getSchoolname())
                    .likeIfPresent(SchoolDO::getShortname, reqVO.getShortname())
                    .eqIfPresent(SchoolDO::getIntroduce, reqVO.getIntroduce())
                    .eqIfPresent(SchoolDO::getLicnum, reqVO.getLicnum())
                    .betweenIfPresent(SchoolDO::getLicetime, reqVO.getLicetime())
                    .eqIfPresent(SchoolDO::getBusiness, reqVO.getBusiness())
                    .eqIfPresent(SchoolDO::getCreditcode, reqVO.getCreditcode())
                    .eqIfPresent(SchoolDO::getAlbum, reqVO.getAlbum())
                    .eqIfPresent(SchoolDO::getAddress, reqVO.getAddress())
                    .eqIfPresent(SchoolDO::getLocation, reqVO.getLocation())
                    .eqIfPresent(SchoolDO::getLegal, reqVO.getLegal())
                    .eqIfPresent(SchoolDO::getContact, reqVO.getContact())
                    .eqIfPresent(SchoolDO::getPhone, reqVO.getPhone())
                    // 将原来的等于判断改为包含判断
                    .likeIfPresent(SchoolDO::getBusiscope,
                            reqVO.getBusiscope() != null ? "%" + reqVO.getBusiscope() + "%" : null)
                    .eqIfPresent(SchoolDO::getBusistatus, reqVO.getBusistatus())
                    .eqIfPresent(SchoolDO::getSchoollevel, reqVO.getSchoollevel())
                    .eqIfPresent(SchoolDO::getCoachnumber, reqVO.getCoachnumber())
                    .eqIfPresent(SchoolDO::getGrasupvnum, reqVO.getGrasupvnum())
                    .eqIfPresent(SchoolDO::getSafmngnum, reqVO.getSafmngnum())
                    .eqIfPresent(SchoolDO::getTracarnum, reqVO.getTracarnum())
                    .eqIfPresent(SchoolDO::getClassroom, reqVO.getClassroom())
                    .eqIfPresent(SchoolDO::getThclassroom, reqVO.getThclassroom())
                    .eqIfPresent(SchoolDO::getPraticefield, reqVO.getPraticefield())
                    .eqIfPresent(SchoolDO::getReputationLevel, reqVO.getReputationLevel())
                    .eqIfPresent(SchoolDO::getReputationStatus, reqVO.getReputationStatus())
                    .eqIfPresent(SchoolDO::getPhotos, reqVO.getPhotos())
                    .eqIfPresent(SchoolDO::getComplaintNum, reqVO.getComplaintNum())
                    .eqIfPresent(SchoolDO::getComplaintAt, reqVO.getComplaintAt())
                    .eqIfPresent(SchoolDO::getSort, reqVO.getSort())
                    .eqIfPresent(SchoolDO::getSyncStatus, reqVO.getSyncStatus())
                    .eqIfPresent(SchoolDO::getCheckStatus, reqVO.getCheckStatus())
                    .betweenIfPresent(SchoolDO::getCreateTime, reqVO.getCreateTime())
                    .betweenIfPresent(SchoolDO::getDeleteTime, reqVO.getDeleteTime())
                    .eqIfPresent(SchoolDO::getBlackStatus, reqVO.getBlackStatus())
                    .eqIfPresent(SchoolDO::getJurid, reqVO.getJurid())
                    .eqIfPresent(SchoolDO::getDrivecode, reqVO.getDrivecode())
                    .betweenIfPresent(SchoolDO::getSyncTime, reqVO.getSyncTime())
                    .betweenIfPresent(SchoolDO::getCheckTime, reqVO.getCheckTime())
                    .orderByAsc(SchoolDO::getId));

        }






    // 新增查询所有数据的方法
    default List<SchoolDO> selectAll(SchoolPageReqVO reqVO) {
        // 使用selectList而非selectPage，且不传入分页参数
        return selectList(new LambdaQueryWrapperX<SchoolDO>()
                // 复用相同的查询条件
                .eqIfPresent(SchoolDO::getInscode, reqVO.getInscode())
                .eqIfPresent(SchoolDO::getAreaId, reqVO.getAreaId())
                .likeIfPresent(SchoolDO::getSchoolname, reqVO.getSchoolname())
                .likeIfPresent(SchoolDO::getShortname, reqVO.getShortname())
                .eqIfPresent(SchoolDO::getIntroduce, reqVO.getIntroduce())
                .eqIfPresent(SchoolDO::getLicnum, reqVO.getLicnum())
                .betweenIfPresent(SchoolDO::getLicetime, reqVO.getLicetime())
                .eqIfPresent(SchoolDO::getBusiness, reqVO.getBusiness())
                .eqIfPresent(SchoolDO::getCreditcode, reqVO.getCreditcode())
                .eqIfPresent(SchoolDO::getAlbum, reqVO.getAlbum())
                .eqIfPresent(SchoolDO::getAddress, reqVO.getAddress())
                .eqIfPresent(SchoolDO::getLocation, reqVO.getLocation())
                .eqIfPresent(SchoolDO::getLegal, reqVO.getLegal())
                .eqIfPresent(SchoolDO::getContact, reqVO.getContact())
                .eqIfPresent(SchoolDO::getPhone, reqVO.getPhone())
                .eqIfPresent(SchoolDO::getBusiscope, reqVO.getBusiscope())
                .eqIfPresent(SchoolDO::getBusistatus, reqVO.getBusistatus())
                .eqIfPresent(SchoolDO::getSchoollevel, reqVO.getSchoollevel())
                .eqIfPresent(SchoolDO::getCoachnumber, reqVO.getCoachnumber())
                .eqIfPresent(SchoolDO::getGrasupvnum, reqVO.getGrasupvnum())
                .eqIfPresent(SchoolDO::getSafmngnum, reqVO.getSafmngnum())
                .eqIfPresent(SchoolDO::getTracarnum, reqVO.getTracarnum())
                .eqIfPresent(SchoolDO::getClassroom, reqVO.getClassroom())
                .eqIfPresent(SchoolDO::getThclassroom, reqVO.getThclassroom())
                .eqIfPresent(SchoolDO::getPraticefield, reqVO.getPraticefield())
                .eqIfPresent(SchoolDO::getReputationLevel, reqVO.getReputationLevel())
                .eqIfPresent(SchoolDO::getReputationStatus, reqVO.getReputationStatus())
                .eqIfPresent(SchoolDO::getPhotos, reqVO.getPhotos())
                .eqIfPresent(SchoolDO::getComplaintNum, reqVO.getComplaintNum())
                .eqIfPresent(SchoolDO::getComplaintAt, reqVO.getComplaintAt())
                .eqIfPresent(SchoolDO::getSort, reqVO.getSort())
                .eqIfPresent(SchoolDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(SchoolDO::getCheckStatus, reqVO.getCheckStatus())
                .betweenIfPresent(SchoolDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(SchoolDO::getDeleteTime, reqVO.getDeleteTime())
                .eqIfPresent(SchoolDO::getBlackStatus, reqVO.getBlackStatus())
                .eqIfPresent(SchoolDO::getJurid, reqVO.getJurid())
                .eqIfPresent(SchoolDO::getDrivecode, reqVO.getDrivecode())
                .betweenIfPresent(SchoolDO::getSyncTime, reqVO.getSyncTime())
                .betweenIfPresent(SchoolDO::getCheckTime, reqVO.getCheckTime())
                .orderByAsc(SchoolDO::getId));
    }

    @Update("update dt_school set sync_status = #{syncStatus} where creditcode = #{creditcode}")
    void updateSchool_Register(@Param("creditcode") String creditcode,
                               @Param("syncStatus") Integer syncStatus);

    // 查询
    @Select("<script>" +
            "SELECT DISTINCT inscode " +
            "FROM dt_school " +
            "WHERE id IN " +
            "<foreach collection=\"schoolIds\" item=\"id\" open=\"(\" separator=\",\" close=\")\">" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    List<String> selectInscodeBySchoolIds(@Param("schoolIds") List<Long> schoolIds);

    /**
     * 根据区域ID列表查询对应的inscode列表
     */
    @Select("<script>" +
            "SELECT DISTINCT inscode " +
            "FROM dt_school " +
            "WHERE area_id IN " +
            "<foreach collection=\"areaIds\" item=\"areaId\" open=\"(\" separator=\",\" close=\")\">" +
            "#{areaId}" +
            "</foreach>" +
            "</script>")
    List<String> selectInscodeByAreaIds(@Param("areaIds") List<Long> areaIds);


    @Select("SELECT creditcode FROM dt_school WHERE schoolname = #{schoolName} LIMIT 1")
    String selectCreditCodeByName(@Param("schoolName") String schoolName);



    // 修改后的方法：包含通过率字段查询
    @Select("<script>" +
            "SELECT " +
            "  s.*, " +
            "  q.subject1_rate as subject1Rate, " +
            "  q.subject2_rate as subject2Rate, " +
            "  q.subject3_rate as subject3Rate, " +
            "  q.subject4_rate as subject4Rate " +
            "FROM dt_school s " +
            "LEFT JOIN (" +
            "  SELECT " +
            "    school_Id, " +
            "    ROUND(AVG(CASE WHEN type = '科一' THEN pass_rate END), 2) as subject1_rate, " +  // 保留两位小数
            "    ROUND(AVG(CASE WHEN type = '科二' THEN pass_rate END), 2) as subject2_rate, " +
            "    ROUND(AVG(CASE WHEN type = '科三' THEN pass_rate END), 2) as subject3_rate, " +
            "    ROUND(AVG(CASE WHEN type = '科四' THEN pass_rate END), 2) as subject4_rate " +
            "  FROM dt_quality_evaluation " +
            "  GROUP BY school_Id " +
            ") q ON s.id = q.school_Id " +
            "WHERE s.online_store_status = 1 " +
            "<if test='query.areaId != null'>AND s.area_id = #{query.areaId}</if>" +
            "<if test='query.busiscope != null'>AND s.busiscope LIKE CONCAT('%', #{query.busiscope}, '%')</if>" +
            // 排序条件（补充默认分支避免爆红）
            "<choose>" +
            "  <when test='sort == 1'>ORDER BY q.subject1_rate DESC</when>" +
            "  <when test='sort == 2'>ORDER BY q.subject2_rate DESC</when>" +
            "  <when test='sort == 3'>ORDER BY q.subject3_rate DESC</when>" +
            "  <when test='sort == 4'>ORDER BY q.subject4_rate DESC</when>" +
            "  <otherwise>ORDER BY s.id ASC</otherwise>" +  // 补充默认排序，避免语法错误
            "</choose>" +
            "</script>")
    IPage<SchoolDO> selectByPassRate(
            Page<SchoolDO> page,
            @Param("query") SchoolPageReqVO query,
            @Param("sort") Integer sort
    );
    // Mapper 接口新增方法（查询所有数据，不分页）
    @Select("<script>" +
            "SELECT " +
            "  s.*, " +
            "  q.subject1_rate as subject1Rate, " +
            "  q.subject2_rate as subject2Rate, " +
            "  q.subject3_rate as subject3Rate, " +
            "  q.subject4_rate as subject4Rate " +
            "FROM dt_school s " +
            "LEFT JOIN (" +
            "  SELECT " +
            "    school_Id, " +
            "    AVG(CASE WHEN type = '科一' THEN pass_rate END) as subject1_rate, " +
            "    AVG(CASE WHEN type = '科二' THEN pass_rate END) as subject2_rate, " +
            "    AVG(CASE WHEN type = '科三' THEN pass_rate END) as subject3_rate, " +
            "    AVG(CASE WHEN type = '科四' THEN pass_rate END) as subject4_rate " +
            "  FROM dt_quality_evaluation " +
            "  GROUP BY school_Id " +
            ") q ON s.id = q.school_Id " +
            "WHERE s.online_store_status = 1 " +
            // 保留需要的动态条件
            "<if test='query.areaId != null'>AND s.area_id = #{query.areaId}</if>" +
            "<if test='query.busiscope != null'>AND s.busiscope LIKE CONCAT('%', #{query.busiscope}, '%')</if>" +
            // 排序条件（补充默认分支避免爆红）
            "<choose>" +
            "  <when test='sort == 1'>ORDER BY q.subject1_rate DESC</when>" +
            "  <when test='sort == 2'>ORDER BY q.subject2_rate DESC</when>" +
            "  <when test='sort == 3'>ORDER BY q.subject3_rate DESC</when>" +
            "  <when test='sort == 4'>ORDER BY q.subject4_rate DESC</when>" +
            "  <otherwise>ORDER BY s.id ASC</otherwise>" +  // 补充默认排序
            "</choose>" +
            "</script>")
    List<SchoolDO> selectAllByPassRate(  // 返回 List 而非 IPage
                                         @Param("query") SchoolPageReqVO query,
                                         @Param("sort") Integer sort
    );


    // 查询
    @Select("<script>" +
            "SELECT DISTINCT creditcode " +
            "FROM dt_school " +
            "WHERE id IN " +
            "<foreach collection=\"schoolIds\" item=\"id\" open=\"(\" separator=\",\" close=\")\">" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    List<String> selectCreditcodesBySchoolIds(@Param("schoolIds") List<Long> schoolIds);

    /**
     * 根据区域ID列表查询对应的creditcode列表
     */
    @Select("<script>" +
            "SELECT DISTINCT creditcode " +
            "FROM dt_school " +
            "WHERE area_id IN " +
            "<foreach collection=\"areaIds\" item=\"areaId\" open=\"(\" separator=\",\" close=\")\">" +
            "#{areaId}" +
            "</foreach>" +
            "</script>")
    List<String> selectCreditcodesByAreaIds(@Param("areaIds") List<Long> areaIds);

    /**
     * 根据信用代码统计学校数量
     * @param creditcode 学校信用代码（唯一标识）
     * @return 符合条件的记录数
     */
    Integer countByCreditCode(@Param("creditcode") String creditcode);

    /**
     * 插入新学校信息到school表
     * @param schoolSaveReqVO 学校保存请求参数
     */
    void insertSchool(SchoolSaveReqVO schoolSaveReqVO);

}