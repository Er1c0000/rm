package top.rangming.gs.dt169.dal.mysql.teachsubject;

import java.util.*;

import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.dt169.controller.admin.teachsubject.vo.TeachSubjectPageReqVO;
import top.rangming.gs.dt169.dal.dataobject.teachsubject.TeachSubjectDO;
import org.apache.ibatis.annotations.Mapper;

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