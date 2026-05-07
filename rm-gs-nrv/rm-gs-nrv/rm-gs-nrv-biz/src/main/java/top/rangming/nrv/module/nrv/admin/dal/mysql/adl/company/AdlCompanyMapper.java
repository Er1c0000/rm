package top.rangming.nrv.module.nrv.admin.dal.mysql.adl.company;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Select;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.company.AdlCompanyDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.company.vo.*;

/**
 * 企业信息 Mapper
 *
 * @author adminRm01
 */
@DS("nrvgs")
@Mapper
public interface AdlCompanyMapper extends BaseMapperX<AdlCompanyDO> {

    default PageResult<AdlCompanyDO> selectPage(AdlCompanyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AdlCompanyDO>()
                .likeIfPresent(AdlCompanyDO::getName, reqVO.getName())
                .likeIfPresent(AdlCompanyDO::getLegalName, reqVO.getLegalName())
                .eqIfPresent(AdlCompanyDO::getUscc, reqVO.getUscc())
                .eqIfPresent(AdlCompanyDO::getRegionCode, reqVO.getRegionCode())
                .eqIfPresent(AdlCompanyDO::getLicenseNo, reqVO.getLicenseNo())
                .geIfPresent(AdlCompanyDO::getValidTo, reqVO.getValidTo())
                .eqIfPresent(AdlCompanyDO::getBusinessScope, reqVO.getBusinessScope()));
    }

    /**
     * 企业总数（未删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_company WHERE deleted = 0")
    Long selectTotalCount();

    /**
     * 本月新增（未删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_company " +
            "WHERE deleted = 0 AND DATE_FORMAT(create_time, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')")
    Long selectAddedCount();

    /**
     * 本月减少（逻辑删除）
     */
    @Select("SELECT COUNT(*) FROM nrv_adl_company " +
            "WHERE deleted = 1 AND DATE_FORMAT(update_time, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')")
    Long selectRemovedCount();

}