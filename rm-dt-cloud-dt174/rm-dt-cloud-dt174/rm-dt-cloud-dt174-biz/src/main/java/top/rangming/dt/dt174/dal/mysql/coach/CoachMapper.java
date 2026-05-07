package top.rangming.dt.dt174.dal.mysql.coach;

import java.time.LocalDateTime;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.dt174.controller.admin.coach.vo.CoachPageReqVO;
import top.rangming.dt.dt174.dal.dataobject.coach.CoachDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 教练信息 Mapper
 *
 * @author KB
 */
@Mapper
public interface CoachMapper extends BaseMapperX<CoachDO> {

    default PageResult<CoachDO> selectPage(CoachPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CoachDO>()
                .eqIfPresent(CoachDO::getSysUserId, reqVO.getSysUserId())
                .eqIfPresent(CoachDO::getCoachnum, reqVO.getCoachnum())
                .eqIfPresent(CoachDO::getInscode, reqVO.getInscode())
                .likeIfPresent(CoachDO::getSchoolName, reqVO.getSchoolName())
                .eqIfPresent(CoachDO::getInsideMark, reqVO.getInsideMark())
                //支持名字的模糊搜索
                .likeIfPresent(CoachDO::getCoachName, reqVO.getCoachName() != null ? "%" + reqVO.getCoachName() + "%" : null)
                .eqIfPresent(CoachDO::getSex, reqVO.getSex())
                .eqIfPresent(CoachDO::getMobile, reqVO.getMobile())
                .eqIfPresent(CoachDO::getAddress, reqVO.getAddress())
                .eqIfPresent(CoachDO::getPhoto, reqVO.getPhoto())
                .eqIfPresent(CoachDO::getPhoto1, reqVO.getPhoto1())
                .eqIfPresent(CoachDO::getPhoto2, reqVO.getPhoto2())
                .eqIfPresent(CoachDO::getPhoto3, reqVO.getPhoto3())
                .eqIfPresent(CoachDO::getPhoto4, reqVO.getPhoto4())
                .eqIfPresent(CoachDO::getFingerprint, reqVO.getFingerprint())
                .eqIfPresent(CoachDO::getDrilicenseprint, reqVO.getDrilicenseprint())
                .eqIfPresent(CoachDO::getDrilicence, reqVO.getDrilicence())
                .betweenIfPresent(CoachDO::getFstdrilicdate, reqVO.getFstdrilicdate())
                .eqIfPresent(CoachDO::getOccupationno, reqVO.getOccupationno())
                .eqIfPresent(CoachDO::getOccupationlevel, reqVO.getOccupationlevel())
                .eqIfPresent(CoachDO::getTeachingsubjects, reqVO.getTeachingsubjects())
                .eqIfPresent(CoachDO::getDripermitted, reqVO.getDripermitted())
                .eqIfPresent(CoachDO::getTeachpermitted, reqVO.getTeachpermitted())
                .eqIfPresent(CoachDO::getEmploystatus, reqVO.getEmploystatus())
                .betweenIfPresent(CoachDO::getHiredate, reqVO.getHiredate())
                .betweenIfPresent(CoachDO::getLeavedate, reqVO.getLeavedate())
                .eqIfPresent(CoachDO::getReputationLevel, reqVO.getReputationLevel())
                .eqIfPresent(CoachDO::getReputationStatus, reqVO.getReputationStatus())
                .eqIfPresent(CoachDO::getComplaintNum, reqVO.getComplaintNum())
                .eqIfPresent(CoachDO::getComplaintAt, reqVO.getComplaintAt())
                .eqIfPresent(CoachDO::getSort, reqVO.getSort())
                .eqIfPresent(CoachDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(CoachDO::getCheckStatus, reqVO.getCheckStatus())
                .eqIfPresent(CoachDO::getSourceType, reqVO.getSourceType())
                .betweenIfPresent(CoachDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(CoachDO::getDeletedAt, reqVO.getDeletedAt())
                .eqIfPresent(CoachDO::getBlackStatus, reqVO.getBlackStatus())
                .eqIfPresent(CoachDO::getDelstatus, reqVO.getDelstatus())
                .eqIfPresent(CoachDO::getBusistatus, reqVO.getBusistatus())
                .betweenIfPresent(CoachDO::getSyncTime, reqVO.getSyncTime())
                .betweenIfPresent(CoachDO::getCheckTime, reqVO.getCheckTime())
                .eqIfPresent(CoachDO::getHascert, reqVO.getHascert())
                .betweenIfPresent(CoachDO::getCertdate, reqVO.getCertdate())
                .eqIfPresent(CoachDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(CoachDO::getCertificateQrCode, reqVO.getCertificateQrCode())
                .eqIfPresent(CoachDO::getNamePy, reqVO.getNamePy())
                .eqIfPresent(CoachDO::getCardType, reqVO.getCardType())
                .eqIfPresent(CoachDO::getIdcard, reqVO.getIdcard())
                .eqIfPresent(CoachDO::getTeachingAge, reqVO.getTeachingAge())

                .eqIfPresent(CoachDO::getIntroduction, reqVO.getIntroduction())
                .eqIfPresent(CoachDO::getCreditcode, reqVO.getCreditcode())
                .orderByAsc(CoachDO::getId));
    }




    @Update("update dt_coach set sync_status = #{syncStatus} where id = #{id}")
    void updateCoach_Register(@Param("id") Integer id,
                               @Param("syncStatus") Integer syncStatus);
    /**
     * 校验指定驾校下是否存在该教练
     *
     * @param creditcode 驾校唯一标识（关联dt_school.creditcode）
     * @param name 教练姓名（对应图片文件名，不含扩展名）
     * @return 存在返回1，否则返回0
     */
    @Select("SELECT COUNT(1) FROM dt_coach WHERE creditcode = #{creditcode} AND coach_name = #{name}")
    int countByCreditCodeAndName(
            @Param("creditcode") String creditcode,
            @Param("name") String name);

    /**
     * 更新教练图片URL
     *
     * @param creditcode 驾校唯一标识
     * @param name 教练姓名
     * @param photo 图片URL
     * @return 影响行数（1表示成功）
     */
    @Update("UPDATE dt_coach SET photo = #{photo}, update_time = NOW() WHERE creditcode = #{creditcode} AND coach_name = #{name}")
    int updatePhotoByCreditCodeAndName(
            @Param("creditcode") String creditcode,
            @Param("name") String name,
            @Param("photo") String photo);

    @Update("update dt_coach set deleted_at = #{now}  where id=#{id}")
    void updateDeleteTime(@Param("id") Integer id,@Param("now") LocalDateTime now);
}