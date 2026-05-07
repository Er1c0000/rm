package top.rangming.nrv.module.nrv.admin.service.info;

import java.util.*;
import javax.validation.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.framework.common.pojo.PageResult;

/**
 * 网约车平台公司信息 Service 接口
 *
 * @author adminRm01
 */
public interface CompanyInfoService {

    /**
     * 创建网约车平台公司信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCompanyInfo(@Valid CompanyInfoSaveReqVO createReqVO);

    /**
     * 更新网约车平台公司信息
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyInfo(@Valid CompanyInfoSaveReqVO updateReqVO);

    /**
     * 删除网约车平台公司信息
     *
     * @param id 编号
     */
    void deleteCompanyInfo(Long id);

    /**
     * 获得网约车平台公司信息
     *
     * @param id 编号
     * @return 网约车平台公司信息
     */
    CompanyInfoDO getCompanyInfo(Long id);

    List<CompanyInfoDO> getCompanyInfoList(List<String> ids);
    /**
     * 获得网约车平台公司信息分页
     *
     * @param pageReqVO 分页查询
     * @return 网约车平台公司信息分页
     */
    PageResult<CompanyInfoDO> getCompanyInfoPage(CompanyInfoPageReqVO pageReqVO);

    CompanyInfoDO getCompanyInfo(String companyId);

    List<DetailFareVO> getCompanyFareDetail(String companyId);

    List<DetailPayVO> getCompanyPayDetail(String companyId);

    List<DetailPermitVO> getCompanyPermitDetail(String companyId);

    List<DetailServiceVO> getCompanyServiceDetail(String companyId);

    DetailSimpleVO getCompanySimpleDetail(String companyId);

    DetailStatVO getCompanyStatDetail(String companyId);

    List<CompanyInfoDO> getCompanyInfoByCompanyName(String companyName);

    Map<String, String> getOperateCompany();

    /**
     * 批量查询公司信息
     */
    List<CompanyInfoDO> batchGetCompanyInfo(List<String> companyIds);
}