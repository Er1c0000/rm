package top.rangming.dt.module.dt.dal.mysql.teachsubject;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.teachsubject.TeachSubjectDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.teachsubject.vo.*;

/**
 * 学员阶段培训 Mapper
 *
 * @author 廖渝阳
 */
@Mapper
public interface TeachSubjectMapper extends BaseMapperX<TeachSubjectDO> {

    default PageResult<TeachSubjectDO> selectPage(TeachSubjectPageReqVO reqVO) {
        System.out.println(reqVO);
        return selectPage(reqVO, new LambdaQueryWrapperX<TeachSubjectDO>()
                .eqIfPresent(TeachSubjectDO::getInscode, reqVO.getInscode())
                .likeIfPresent(TeachSubjectDO::getSchoolName, reqVO.getSchoolName())
                .eqIfPresent(TeachSubjectDO::getStunum, reqVO.getStunum())
                .likeIfPresent(TeachSubjectDO::getStudentName, reqVO.getStudentName())
                .eqIfPresent(TeachSubjectDO::getIdcard, reqVO.getIdcard())
                .eqIfPresent(TeachSubjectDO::getSubject, reqVO.getSubject())
                .eqIfPresent(TeachSubjectDO::getCheckStatus, reqVO.getCheckStatus())
                .eqIfPresent(TeachSubjectDO::getIsReport, reqVO.getIsReport())
                .betweenIfPresent(TeachSubjectDO::getCheckedAt, convertToDate(reqVO.getProvinceVerifyTime1()),
                        convertToDate(reqVO.getProvinceVerifyTime2())) //checkAT是否在省平台审核时间内
                .betweenIfPresent(TeachSubjectDO::getCreateTime, convertToDate(reqVO.getCreateTime1()),
                        convertToDate(reqVO.getCreateTime2())) //checkAT是否在省平台审核时间内

                .orderByDesc(TeachSubjectDO::getId));
    }

    default  Date convertToDate(Long timestamp) {
        return timestamp != null ? new Date(timestamp) : null;
    }
}