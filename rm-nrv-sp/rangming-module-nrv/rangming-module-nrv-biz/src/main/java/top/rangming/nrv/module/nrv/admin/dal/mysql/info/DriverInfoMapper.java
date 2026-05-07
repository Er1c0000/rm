package top.rangming.nrv.module.nrv.admin.dal.mysql.info;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.DriverInfoPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverAppInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverEducateInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverStatInfoDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 网约车驾驶员基本信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface DriverInfoMapper extends BaseMapperX<DriverInfoDO> {

    default PageResult<DriverInfoDO> selectPage(DriverInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DriverInfoDO>()
                .inIfPresent(DriverInfoDO::getCompanyId, reqVO.getCompanyIds())
                .eqIfPresent(DriverInfoDO::getAddress, reqVO.getAddress())
                .likeIfPresent(DriverInfoDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(DriverInfoDO::getDriverPhone, reqVO.getDriverPhone())
                .eqIfPresent(DriverInfoDO::getDriverGender, reqVO.getDriverGender())
                .eqIfPresent(DriverInfoDO::getDriverBirthday, reqVO.getDriverBirthday())
                .eqIfPresent(DriverInfoDO::getDriverNationality, reqVO.getDriverNationality())
                .eqIfPresent(DriverInfoDO::getDriverNation, reqVO.getDriverNation())
                .eqIfPresent(DriverInfoDO::getDriverMaritalStatus, reqVO.getDriverMaritalStatus())
                .eqIfPresent(DriverInfoDO::getDriverLanguageLevel, reqVO.getDriverLanguageLevel())
                .eqIfPresent(DriverInfoDO::getDriverEducation, reqVO.getDriverEducation())
                .eqIfPresent(DriverInfoDO::getDriverCensus, reqVO.getDriverCensus())
                .eqIfPresent(DriverInfoDO::getDriverAddress, reqVO.getDriverAddress())
                .eqIfPresent(DriverInfoDO::getDriverContactAddress, reqVO.getDriverContactAddress())
                .eqIfPresent(DriverInfoDO::getPhotoId, reqVO.getPhotoId())
                .eqIfPresent(DriverInfoDO::getLicenseId, reqVO.getLicenseId())
                .eqIfPresent(DriverInfoDO::getLicensePhotoId, reqVO.getLicensePhotoId())
                .eqIfPresent(DriverInfoDO::getDriverType, reqVO.getDriverType())
                .eqIfPresent(DriverInfoDO::getGetDriverLicenseDate, reqVO.getGetDriverLicenseDate())
                .eqIfPresent(DriverInfoDO::getDriverLicenseOn, reqVO.getDriverLicenseOn())
                .eqIfPresent(DriverInfoDO::getDriverLicenseOff, reqVO.getDriverLicenseOff())
                .eqIfPresent(DriverInfoDO::getTaxiDriver, reqVO.getTaxiDriver())
                .eqIfPresent(DriverInfoDO::getCertificateNo, reqVO.getCertificateNo())
                .eqIfPresent(DriverInfoDO::getNetworkCarIssueOrganization, reqVO.getNetworkCarIssueOrganization())
                .betweenIfPresent(DriverInfoDO::getNetworkCarIssueDate, reqVO.getNetworkCarIssueDate())
                .betweenIfPresent(DriverInfoDO::getGetNetworkCarProofDate, reqVO.getGetNetworkCarProofDate())
                .eqIfPresent(DriverInfoDO::getNetworkCarProofOn, reqVO.getNetworkCarProofOn())
                .eqIfPresent(DriverInfoDO::getNetworkCarProofOff, reqVO.getNetworkCarProofOff())
                .eqIfPresent(DriverInfoDO::getRegisterDate, reqVO.getRegisterDate())
                .eqIfPresent(DriverInfoDO::getFullTimeDriver, reqVO.getFullTimeDriver())
                .eqIfPresent(DriverInfoDO::getInDriverBlacklist, reqVO.getInDriverBlacklist())
                .eqIfPresent(DriverInfoDO::getCommercialType, reqVO.getCommercialType())
                .eqIfPresent(DriverInfoDO::getContractCompany, reqVO.getContractCompany())
                .eqIfPresent(DriverInfoDO::getContractOn, reqVO.getContractOn())
                .eqIfPresent(DriverInfoDO::getContractOff, reqVO.getContractOff())
                .eqIfPresent(DriverInfoDO::getEmergencyContact, reqVO.getEmergencyContact())
                .eqIfPresent(DriverInfoDO::getEmergencyContactPhone, reqVO.getEmergencyContactPhone())
                .eqIfPresent(DriverInfoDO::getEmergencyContactAddress, reqVO.getEmergencyContactAddress())
                .eqIfPresent(DriverInfoDO::getState, reqVO.getState())
                .eqIfPresent(DriverInfoDO::getFlag, reqVO.getFlag())
                .eqIfPresent(DriverInfoDO::getIsAllow, reqVO.getIsAllow())
                .eqIfPresent(DriverInfoDO::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(DriverInfoDO::getReserved, reqVO.getReserved())
                .orderByDesc(DriverInfoDO::getId));
    }

    @Select("select * from base_info_driver_app where company_id = #{companyId} and license_id = #{licenseId}")
    DriverAppInfoDO getDriverAppInfo(@Param("companyId") String companyId, @Param("licenseId") String licenseId);

    @Select("select * from base_info_driver_educate where company_id = #{companyId} and license_id = #{licenseId}")
    List<DriverEducateInfoDO> getDriverEducateInfo(@Param("companyId") String companyId, @Param("licenseId") String licenseId);

    @Select("select * from base_info_driver_stat where company_id = #{companyId} and license_id = #{licenseId}")
    List<DriverStatInfoDO> getDriverStatInfo(@Param("companyId") String companyId, @Param("licenseId") String licenseId);
}