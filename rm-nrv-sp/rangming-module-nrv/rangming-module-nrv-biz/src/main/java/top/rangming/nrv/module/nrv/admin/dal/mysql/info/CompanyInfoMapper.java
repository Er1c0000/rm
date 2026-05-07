package top.rangming.nrv.module.nrv.admin.dal.mysql.info;


import org.apache.ibatis.annotations.MapKey;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo.CompanyInfoPageReqVO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.*;

import java.util.List;
import java.util.Map;

/**
 * 网约车平台公司信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface CompanyInfoMapper extends BaseMapperX<CompanyInfoDO> {

    default PageResult<CompanyInfoDO> selectPage(CompanyInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyInfoDO>()
                .likeIfPresent(CompanyInfoDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(CompanyInfoDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(CompanyInfoDO::getIdentifier, reqVO.getIdentifier())
                .eqIfPresent(CompanyInfoDO::getBusinessScope, reqVO.getBusinessScope())
                .inIfPresent(CompanyInfoDO::getAddress, reqVO.getRegionCodes())
                .eqIfPresent(CompanyInfoDO::getContactAddress, reqVO.getContactAddress())
                .eqIfPresent(CompanyInfoDO::getEconomicType, reqVO.getEconomicType())
                .eqIfPresent(CompanyInfoDO::getRegCapital, reqVO.getRegCapital())
                .likeIfPresent(CompanyInfoDO::getLegalName, reqVO.getLegalName())
                .eqIfPresent(CompanyInfoDO::getLegalId, reqVO.getLegalId())
                .eqIfPresent(CompanyInfoDO::getLegalPhone, reqVO.getLegalPhone())
                .eqIfPresent(CompanyInfoDO::getLegalPhoto, reqVO.getLegalPhoto())
                .eqIfPresent(CompanyInfoDO::getState, reqVO.getState())
                .eqIfPresent(CompanyInfoDO::getFlag, reqVO.getFlag())
                .eqIfPresent(CompanyInfoDO::getReserved, reqVO.getReserved())
                .eqIfPresent(CompanyInfoDO::getCompanyNameAlias, reqVO.getCompanyNameAlias())
                .eqIfPresent(CompanyInfoDO::getInsertTime, reqVO.getInsertTime())
                .eqIfPresent(CompanyInfoDO::getModifyTime, reqVO.getModifyTime())
                .eqIfPresent(CompanyInfoDO::getIsAllow, reqVO.getIsAllow())
                .orderByDesc(CompanyInfoDO::getId));
    }
    @Select("select * from base_info_company where company_id = #{companyId}")
    DetailBaseDO selDB(@Param("companyId") String companyId);

    @Select("select * from base_info_company_fare where company_id = #{companyId}")
    List<DetailFareDO> selDF(@Param("companyId") String companyId);

    @Select("select * from base_info_company_pay where company_id = #{companyId}")
    List<DetailPayDO> selDPay(@Param("companyId") String companyId);

    @Select("select * from base_info_company_permit where company_id = #{companyId}")
    List<DetailPermitDO> selDPer(@Param("companyId") String companyId);

    @Select("select * from base_info_company_service where company_id = #{companyId}")
    List<DetailServiceDO> selDSer(@Param("companyId") String companyId);

    @Select("select * from base_info_company_simple where company_id = #{companyId}")
    DetailSimpleDO selDSi(@Param("companyId") String companyId);

    @Select("select * from base_info_company_stat where company_id = #{companyId}")
    DetailStatDO selDSt(@Param("companyId") String companyId);

    // 根据companyId,返回一个公司名称
    @Select("select company_name from base_info_company where company_id = #{companyId}")
    String getCompanyNameByCompanyId(@Param("companyId") String companyId);


    List<Map<String, String>> getOperateCompany();
}
