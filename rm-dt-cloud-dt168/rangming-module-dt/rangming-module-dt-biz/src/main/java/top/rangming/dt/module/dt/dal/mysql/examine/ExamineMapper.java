package top.rangming.dt.module.dt.dal.mysql.examine;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.examine.ExamineDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.examine.vo.*;

/**
 * 考核员信息 Mapper
 *
 * @author KB
 */
@Mapper
public interface ExamineMapper extends BaseMapperX<ExamineDO> {

    default PageResult<ExamineDO> selectPage(ExaminePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ExamineDO>()
                .eqIfPresent(ExamineDO::getSysUserId, reqVO.getSysUserId())
                .eqIfPresent(ExamineDO::getExamnum, reqVO.getExamnum())
                .eqIfPresent(ExamineDO::getInscode, reqVO.getInscode())
                .likeIfPresent(ExamineDO::getSchoolName, reqVO.getSchoolName())
                .likeIfPresent(ExamineDO::getExamineName, reqVO.getExamineName())
                .eqIfPresent(ExamineDO::getSex, reqVO.getSex())
                .eqIfPresent(ExamineDO::getMobile, reqVO.getMobile())
                .eqIfPresent(ExamineDO::getAddress, reqVO.getAddress())
                .eqIfPresent(ExamineDO::getPhoto, reqVO.getPhoto())
                .eqIfPresent(ExamineDO::getFingerprint, reqVO.getFingerprint())
                .eqIfPresent(ExamineDO::getDrilicence, reqVO.getDrilicence())
                .betweenIfPresent(ExamineDO::getFstdrilicdate, reqVO.getFstdrilicdate())
                .eqIfPresent(ExamineDO::getOccupationno, reqVO.getOccupationno())
                .eqIfPresent(ExamineDO::getOccupationlevel, reqVO.getOccupationlevel())
                .eqIfPresent(ExamineDO::getDripermitted, reqVO.getDripermitted())
                .eqIfPresent(ExamineDO::getTeachpermitted, reqVO.getTeachpermitted())
                .eqIfPresent(ExamineDO::getEmploystatus, reqVO.getEmploystatus())
                .betweenIfPresent(ExamineDO::getHiredate, reqVO.getHiredate())
                .betweenIfPresent(ExamineDO::getLeavedate, reqVO.getLeavedate())
                .eqIfPresent(ExamineDO::getSort, reqVO.getSort())
                .eqIfPresent(ExamineDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(ExamineDO::getCheckStatus, reqVO.getCheckStatus())
                .eqIfPresent(ExamineDO::getSourceType, reqVO.getSourceType())
                .betweenIfPresent(ExamineDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ExamineDO::getDeletedAt, reqVO.getDeletedAt())
                .eqIfPresent(ExamineDO::getDelstatus, reqVO.getDelstatus())
                .betweenIfPresent(ExamineDO::getSyncTime, reqVO.getSyncTime())
                .betweenIfPresent(ExamineDO::getCheckTime, reqVO.getCheckTime())
                .eqIfPresent(ExamineDO::getCardType, reqVO.getCardType())
                .eqIfPresent(ExamineDO::getCardNumber, reqVO.getCardNumber())
                .orderByDesc(ExamineDO::getId));
    }

}