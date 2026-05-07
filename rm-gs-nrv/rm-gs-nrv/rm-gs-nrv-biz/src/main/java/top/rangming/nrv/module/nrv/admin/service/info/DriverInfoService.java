package top.rangming.nrv.module.nrv.admin.service.info;

import java.util.*;
import javax.validation.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverInfoDO;
import top.rangming.nrv.framework.common.pojo.PageResult;

/**
 * 网约车驾驶员基本信息 Service 接口
 *
 * @author adminRm01
 */
public interface DriverInfoService {

    /**
     * 创建网约车驾驶员基本信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDriverInfo(@Valid DriverInfoSaveReqVO createReqVO);

    /**
     * 更新网约车驾驶员基本信息
     *
     * @param updateReqVO 更新信息
     */
    void updateDriverInfo(@Valid DriverInfoSaveReqVO updateReqVO);

    /**
     * 删除网约车驾驶员基本信息
     *
     * @param id 编号
     */
    void deleteDriverInfo(Long id);

    /**
     * 获得网约车驾驶员基本信息
     *
     * @param id 编号
     * @return 网约车驾驶员基本信息
     */
    DriverInfoDO getDriverInfo(Long id);

    /**
     * 获得网约车驾驶员基本信息分页
     *
     * @param pageReqVO 分页查询
     * @return 网约车驾驶员基本信息分页
     */
    PageResult<DriverInfoDO> getDriverInfoPage(DriverInfoPageReqVO pageReqVO);

    DriverInfoDetailRespVO getDriverDetail(String companyId, String licenseId);

    DriverAppInfoRespVO getDriverAppInfo(String companyId, String licenseId);

    List<DriverEducateInfoRespVO> getDriverEducateInfo(String companyId, String licenseId);

    List<DriverStatInfoRespVO> getDriverStatInfo(String companyId, String licenseId);

    /**
     * 批量查询司机详情
     */
    List<DriverInfoDetailRespVO> batchGetDriverDetails(List<String> companyIds, List<String> licenseIds);
}