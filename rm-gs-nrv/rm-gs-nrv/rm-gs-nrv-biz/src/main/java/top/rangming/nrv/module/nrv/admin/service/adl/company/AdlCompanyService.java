package top.rangming.nrv.module.nrv.admin.service.adl.company;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.company.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.company.AdlCompanyDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 企业信息 Service 接口
 *
 * @author adminRm01
 */
public interface AdlCompanyService {

    /**
     * 创建企业信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAdlCompany(@Valid AdlCompanySaveReqVO createReqVO);

    /**
     * 更新企业信息
     *
     * @param updateReqVO 更新信息
     */
    void updateAdlCompany(@Valid AdlCompanySaveReqVO updateReqVO);

    /**
     * 删除企业信息
     *
     * @param id 编号
     */
    void deleteAdlCompany(Long id);

    /**
     * 获得企业信息
     *
     * @param id 编号
     * @return 企业信息
     */
    AdlCompanyDO getAdlCompany(Long id);

    /**
     * 通过公司名称获得企业信息
     *
     * @param companyName 公司名称
     * @return 企业信息
     */
    AdlCompanyDO getAdlCompanyByCompanyName(String companyName);

    /**
     * 获得企业信息分页
     *
     * @param pageReqVO 分页查询
     * @return 企业信息分页
     */
    PageResult<AdlCompanyDO> getAdlCompanyPage(AdlCompanyPageReqVO pageReqVO);


    Map<String, Long> getCompanyStats();
}