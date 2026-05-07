package top.rangming.nrv.module.nrv.admin.dal.mysql.contrast;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicensePageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicenseSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareLicenseDO;

import java.util.Collections;
import java.util.List;

/**
 * 司机有无资格证统计 Mapper
 *
 * @author 让明开发
 */
@DS("nrvgs")
@Mapper
public interface DriverCompareLicenseMapper extends BaseMapperX<DriverCompareLicenseDO> {

    default PageResult<DriverCompareLicenseDO> selectPage(DriverCompareLicensePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DriverCompareLicenseDO>()
                .eqIfPresent(DriverCompareLicenseDO::getLicenseNo, reqVO.getLicenseNo())
                .likeIfPresent(DriverCompareLicenseDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(DriverCompareLicenseDO::getResultCode, reqVO.getResultCode())
                .eqIfPresent(DriverCompareLicenseDO::getHasQualification, reqVO.getHasQualification())
                .betweenIfPresent(DriverCompareLicenseDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DriverCompareLicenseDO::getUpdateTime));
    }

    // 1. 根据licenseNo查询记录是否存在
    @Select("SELECT * FROM rm_gs_nrv171.nrv_driver_compare_license WHERE license_no = #{licenseNo} LIMIT 1")
    DriverCompareLicenseDO selectByLicenseNo(@Param("licenseNo") String licenseNo);

    // 2. 插入新记录
    @Insert("INSERT INTO rm_gs_nrv171.nrv_driver_compare_license "
            + "(license_no, driver_name, result_code, has_qualification, create_time, update_time) "
            + "VALUES (#{licenseNo}, #{driverName}, #{resultCode}, #{hasQualification}, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)")
    int insertDo(DriverCompareLicenseSaveReqVO bean);

    // 3. 根据licenseNo更新记录
    @Update("UPDATE rm_gs_nrv171.nrv_driver_compare_license SET "
            + "driver_name = #{driverName}, "
            + "result_code = #{resultCode}, "
            + "has_qualification = #{hasQualification}, "
            + "update_time = CURRENT_TIMESTAMP "
            + "WHERE license_no = #{licenseNo}")
    Long updateByLicenseNo(DriverCompareLicenseSaveReqVO bean);

    // 批量查询驾驶员资质状态
    default List<DriverCompareLicenseDO> selectByLicenseNos(List<String> licenseNos) {
        if (licenseNos == null || licenseNos.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList("license_no", licenseNos);
    }
}