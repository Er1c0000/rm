package top.rangming.nrv.module.nrv.admin.service.contrast;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareUsccDO;

import javax.validation.Valid;

/**
 * 公司信息有无统计 Service 接口
 *
 * @author 让明开发
 */
public interface CompanyCompareUsccService {

    /**
     * 创建公司信息有无统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCompanyCompareUscc(@Valid CompanyCompareUsccSaveReqVO createReqVO);

    /**
     * 更新公司信息有无统计
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyCompareUscc(@Valid CompanyCompareUsccSaveReqVO updateReqVO);

    /**
     * 删除公司信息有无统计
     *
     * @param id 编号
     */
    void deleteCompanyCompareUscc(Long id);

    /**
     * 获得公司信息有无统计
     *
     * @param id 编号
     * @return 公司信息有无统计
     */
    CompanyCompareUsccDO getCompanyCompareUscc(Long id);

    /**
     * 获得公司信息有无统计分页
     *
     * @param pageReqVO 分页查询
     * @return 公司信息有无统计分页
     */
    PageResult<CompanyCompareUsccDO> getCompanyCompareUsccPage(CompanyCompareUsccPageReqVO pageReqVO);

    void createOrUpdateRecord(CompanyCompareUsccSaveReqVO reqVO);
}