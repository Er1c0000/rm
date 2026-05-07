package top.rangming.nrv.module.nrv.admin.service.contrast;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareResultDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 公司信息比对结果 Service 接口
 *
 * @author 让明开发
 */
public interface CompanyCompareResultService {

    /**
     * 创建公司信息比对结果
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCompanyCompareResult(@Valid CompanyCompareResultSaveReqVO createReqVO);

    /**
     * 更新公司信息比对结果
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyCompareResult(@Valid CompanyCompareResultSaveReqVO updateReqVO);

    /**
     * 删除公司信息比对结果
     *
     * @param id 编号
     */
    void deleteCompanyCompareResult(Long id);

    /**
     * 获得公司信息比对结果
     *
     * @param id 编号
     * @return 公司信息比对结果
     */
    CompanyCompareResultDO getCompanyCompareResult(Long id);

    /**
     * 获得公司信息比对结果分页
     *
     * @param pageReqVO 分页查询
     * @return 公司信息比对结果分页
     */
    PageResult<CompanyCompareResultDO> getCompanyCompareResultPage(CompanyCompareResultPageReqVO pageReqVO);

    Long createOrUpdateResult(CompanyCompareResultSaveReqVO createReqVO);
}