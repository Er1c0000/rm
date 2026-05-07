package top.rangming.nrv.module.nrv.admin.service.adl.driver;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 驾驶员信息 Service 接口
 *
 * @author adminRm01
 */
public interface AdlDriverService {

    /**
     * 创建驾驶员信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAdlDriver(@Valid AdlDriverSaveReqVO createReqVO);

    /**
     * 更新驾驶员信息
     *
     * @param updateReqVO 更新信息
     */
    void updateAdlDriver(@Valid AdlDriverSaveReqVO updateReqVO);

    /**
     * 删除驾驶员信息
     *
     * @param id 编号
     */
    void deleteAdlDriver(Long id);

    /**
     * 获得驾驶员信息
     *
     * @param id 编号
     * @return 驾驶员信息
     */
    AdlDriverDO getAdlDriver(Long id);

    /**
     * 获得驾驶员信息分页
     *
     * @param pageReqVO 分页查询
     * @return 驾驶员信息分页
     */
    PageResult<AdlDriverDO> getAdlDriverPage(AdlDriverPageReqVO pageReqVO);


    Set<String> getLicenseNoListByStatus(int status);

    AdlDriverDO getAdlDriverByLicenseNo(String licenseNo);

    // 新增批量查询方法
    List<AdlDriverDO> getAdlDriversByLicenseNos(List<String> licenseNos);

    Map<String, Long> getDriverStats();
}