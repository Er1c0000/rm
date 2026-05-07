package top.rangming.nrv.module.nrv.admin.service.drivercredit;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.drivercredit.DriverDO;

/**
 * 驾驶员信誉信息 Service 接口
 *
 * @author adminRm01
 */
public interface DriverService {

    /**
     * 创建驾驶员信誉信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDriver(@Valid DriverSaveReqVO createReqVO);

    /**
     * 更新驾驶员信誉信息
     *
     * @param updateReqVO 更新信息
     */
    void updateDriver(@Valid DriverSaveReqVO updateReqVO);

    /**
     * 删除驾驶员信誉信息
     *
     * @param id 编号
     */
    void deleteDriver(Long id);

    /**
     * 获得驾驶员信誉信息
     *
     * @param id 编号
     * @return 驾驶员信誉信息
     */
    DriverDO getDriver(Long id);

    /**
     * 获得驾驶员信誉信息分页
     *
     * @param pageReqVO 分页查询
     * @return 驾驶员信誉信息分页
     */
    PageResult<DriverDO> getDriverPage(DriverPageReqVO pageReqVO);

}