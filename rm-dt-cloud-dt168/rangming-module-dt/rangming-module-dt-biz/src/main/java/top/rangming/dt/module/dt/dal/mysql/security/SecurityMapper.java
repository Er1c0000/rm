package top.rangming.dt.module.dt.dal.mysql.security;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.security.SecurityDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.security.vo.*;

/**
 * 安全员 Mapper
 *
 * @author KB
 */
@Mapper
public interface SecurityMapper extends BaseMapperX<SecurityDO> {

    default PageResult<SecurityDO> selectPage(SecurityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SecurityDO>()
                .likeIfPresent(SecurityDO::getSchoolName, reqVO.getSchoolName())
                .likeIfPresent(SecurityDO::getSecurityName, reqVO.getSecurityName())
                .eqIfPresent(SecurityDO::getTeachpermitted, reqVO.getTeachpermitted())
                .eqIfPresent(SecurityDO::getEmploystatus, reqVO.getEmploystatus())
                .eqIfPresent(SecurityDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(SecurityDO::getCheckStatus, reqVO.getCheckStatus())
                .eqIfPresent(SecurityDO::getCardType, reqVO.getCardType())
                .eqIfPresent(SecurityDO::getCardNumber, reqVO.getCardNumber())
                .orderByDesc(SecurityDO::getId));
    }

}