package top.rangming.nrv.module.nrv.admin.service.contrast;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicensePageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicenseSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareLicenseDO;

import javax.validation.Valid;

/**
 * 司机有无资格证统计 Service 接口
 *
 * @author 让明开发
 */
public interface DriverCompareLicenseService {

    /**
     * 创建司机有无资格证统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDriverCompareLicense(@Valid DriverCompareLicenseSaveReqVO createReqVO);

    /**
     * 更新司机有无资格证统计
     *
     * @param updateReqVO 更新信息
     */
    void updateDriverCompareLicense(@Valid DriverCompareLicenseSaveReqVO updateReqVO);

    /**
     * 删除司机有无资格证统计
     *
     * @param id 编号
     */
    void deleteDriverCompareLicense(Long id);

    /**
     * 获得司机有无资格证统计
     *
     * @param id 编号
     * @return 司机有无资格证统计
     */
    DriverCompareLicenseDO getDriverCompareLicense(Long id);

    /**
     * 获得司机有无资格证统计分页
     *
     * @param pageReqVO 分页查询
     * @return 司机有无资格证统计分页
     */
    PageResult<DriverCompareLicenseDO> getDriverCompareLicensePage(DriverCompareLicensePageReqVO pageReqVO);

    void createOrUpdateRecord(DriverCompareLicenseSaveReqVO licenseRecord);
}