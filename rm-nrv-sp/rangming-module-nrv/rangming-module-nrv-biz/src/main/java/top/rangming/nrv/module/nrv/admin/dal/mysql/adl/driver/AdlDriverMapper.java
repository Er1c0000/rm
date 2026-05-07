package top.rangming.nrv.module.nrv.admin.dal.mysql.adl.driver;

import java.util.*;

import org.apache.ibatis.annotations.Select;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver.vo.*;

/**
 * 驾驶员信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
public interface AdlDriverMapper extends BaseMapperX<AdlDriverDO> {

    default PageResult<AdlDriverDO> selectPage(AdlDriverPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AdlDriverDO>()
                .likeIfPresent(AdlDriverDO::getName, reqVO.getName())
                .eqIfPresent(AdlDriverDO::getRegionCode, reqVO.getRegionCode())
                .eqIfPresent(AdlDriverDO::getEmploymentType, reqVO.getEmploymentType())
                .eqIfPresent(AdlDriverDO::getLicenseNo, reqVO.getLicenseNo())
                .eqIfPresent(AdlDriverDO::getQualificationNo, reqVO.getQualificationNo())
                .eqIfPresent(AdlDriverDO::getFirstLicenseDate, reqVO.getFirstLicenseDate())
                .eqIfPresent(AdlDriverDO::getLicenseValidFrom, reqVO.getLicenseValidFrom())
                .eqIfPresent(AdlDriverDO::getLicenseValidTo, reqVO.getLicenseValidTo())
                .eqIfPresent(AdlDriverDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AdlDriverDO::getCreateTime, reqVO.getCreateTime()));
    }

    /**
     * 驾驶员总数（未删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_driver WHERE deleted = 0")
    Long selectTotalCount();

    /**
     * 本月新增（未删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_driver " +
            "WHERE deleted = 0 AND DATE_FORMAT(create_time, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')")
    Long selectAddedCount();

    /**
     * 本月减少（逻辑删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_driver " +
            "WHERE deleted = 1 AND DATE_FORMAT(update_time, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')")
    Long selectRemovedCount();

}