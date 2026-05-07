package top.rangming.nrv.module.nrv.admin.service.driverpunish;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.driverpunish.DriverPunishDO;

/**
 * 驾驶员处罚信息 Service 接口
 *
 * @author adminRm01
 */
public interface DriverPunishService {

    /**
     * 创建驾驶员处罚信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDriverPunish(@Valid DriverPunishSaveReqVO createReqVO);

    /**
     * 更新驾驶员处罚信息
     *
     * @param updateReqVO 更新信息
     */
    void updateDriverPunish(@Valid DriverPunishSaveReqVO updateReqVO);

    /**
     * 删除驾驶员处罚信息
     *
     * @param id 编号
     */
    void deleteDriverPunish(Long id);

    /**
     * 获得驾驶员处罚信息
     *
     * @param id 编号
     * @return 驾驶员处罚信息
     */
    DriverPunishDO getDriverPunish(Long id);

    /**
     * 获得驾驶员处罚信息分页
     *
     * @param pageReqVO 分页查询
     * @return 驾驶员处罚信息分页
     */
    PageResult<DriverPunishDO> getDriverPunishPage(DriverPunishPageReqVO pageReqVO);

}