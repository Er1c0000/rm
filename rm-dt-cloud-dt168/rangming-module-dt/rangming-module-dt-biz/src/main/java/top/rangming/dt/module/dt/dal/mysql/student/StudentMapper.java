package top.rangming.dt.module.dt.dal.mysql.student;

import java.util.*;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.student.vo.*;

/**
 * 学员基本信息 Mapper
 *
 * @author KB
 */
@Mapper
public interface StudentMapper extends BaseMapperX<StudentDO> {

    default PageResult<StudentDO> selectPage(StudentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StudentDO>()
                .eqIfPresent(StudentDO::getStunum, reqVO.getStunum())
                .eqIfPresent(StudentDO::getEnrollId, reqVO.getEnrollId())
                .eqIfPresent(StudentDO::getInscode, reqVO.getInscode())
                .likeIfPresent(StudentDO::getSchoolName, reqVO.getSchoolName())
                .eqIfPresent(StudentDO::getCardType, reqVO.getCardType())
                .eqIfPresent(StudentDO::getCardNumber, reqVO.getCardNumber())
                .eqIfPresent(StudentDO::getNationality, reqVO.getNationality())
                .likeIfPresent(StudentDO::getStudentName, reqVO.getStudentName())
                .eqIfPresent(StudentDO::getSex, reqVO.getSex())
                .eqIfPresent(StudentDO::getPhone, reqVO.getPhone())
                .eqIfPresent(StudentDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StudentDO::getPhoto, reqVO.getPhoto())
                .eqIfPresent(StudentDO::getPhoto1, reqVO.getPhoto1())
                .eqIfPresent(StudentDO::getFingerprint, reqVO.getFingerprint())
                .eqIfPresent(StudentDO::getBusitype, reqVO.getBusitype())
                .eqIfPresent(StudentDO::getDrilicnum, reqVO.getDrilicnum())
                .betweenIfPresent(StudentDO::getFstdrilicdate, reqVO.getFstdrilicdate())
                .eqIfPresent(StudentDO::getPerdritype, reqVO.getPerdritype())
                .eqIfPresent(StudentDO::getTraintype, reqVO.getTraintype())
                .betweenIfPresent(StudentDO::getApplydate, reqVO.getApplydate())
                .eqIfPresent(StudentDO::getSort, reqVO.getSort())
                .betweenIfPresent(StudentDO::getTotalStudyTime, reqVO.getTotalStudyTime())
                .betweenIfPresent(StudentDO::getNowStudyTime, reqVO.getNowStudyTime())
                .eqIfPresent(StudentDO::getTotalStudyKm, reqVO.getTotalStudyKm())
                .eqIfPresent(StudentDO::getNowStudyKm, reqVO.getNowStudyKm())
                .eqIfPresent(StudentDO::getApplyFee, reqVO.getApplyFee())
                .eqIfPresent(StudentDO::getBankAccount, reqVO.getBankAccount())
                .eqIfPresent(StudentDO::getBalance, reqVO.getBalance())
                .eqIfPresent(StudentDO::getIsComment, reqVO.getIsComment())
                .eqIfPresent(StudentDO::getType, reqVO.getType())
                .eqIfPresent(StudentDO::getStatus, reqVO.getStatus())
                .eqIfPresent(StudentDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(StudentDO::getSourcesType, reqVO.getSourcesType())
                .eqIfPresent(StudentDO::getCreditcode, reqVO.getCreditcode())
                .betweenIfPresent(StudentDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(StudentDO::getDeletedAt, reqVO.getDeletedAt())
                .betweenIfPresent(StudentDO::getSyncTime, reqVO.getSyncTime())
                .orderByDesc(StudentDO::getCreateTime));
    }
    default StudentDO selectByStuNum(String stunum) {
        return selectOne(new LambdaQueryWrapperX<StudentDO>()
                .eq(StudentDO::getId, stunum));
    }

    // 在StudentMapper接口中（基于MyBatis-Plus）
    /**
     * 根据报名订单号查询未删除的学员
     */
    default StudentDO getByEnrollId(String enrollId) {
        return selectOne(new LambdaQueryWrapper<StudentDO>()
                .eq(StudentDO::getEnrollId, enrollId)
                .eq(StudentDO::getDeleted, false));
    }


}