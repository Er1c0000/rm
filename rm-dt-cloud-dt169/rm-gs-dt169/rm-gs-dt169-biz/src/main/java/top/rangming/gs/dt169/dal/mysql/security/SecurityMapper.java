package top.rangming.gs.dt169.dal.mysql.security;

import java.time.LocalDateTime;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.dt169.controller.admin.security.vo.SecurityPageReqVO;
import top.rangming.gs.dt169.dal.dataobject.security.SecurityDO;
import org.apache.ibatis.annotations.Mapper;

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
                .eqIfPresent(SecurityDO::getIdcard, reqVO.getIdcard())
                .orderByDesc(SecurityDO::getId));
    }

    @Update("update dt_security set deleted_at = #{now} where id =#{id}")
    void setDeleteTime(@Param("id") Integer id,@Param("now") LocalDateTime now);
}