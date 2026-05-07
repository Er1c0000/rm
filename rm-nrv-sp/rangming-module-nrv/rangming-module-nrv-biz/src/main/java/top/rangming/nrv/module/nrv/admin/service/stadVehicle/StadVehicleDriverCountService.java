package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDriverCountDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 接单车辆及驾驶员数量统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadVehicleDriverCountService {

    /**
     * 创建接单车辆及驾驶员数量统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadVehicleDriverCount(@Valid StadVehicleDriverCountSaveReqVO createReqVO);

    /**
     * 更新接单车辆及驾驶员数量统计
     *
     * @param updateReqVO 更新信息
     */
    void updateStadVehicleDriverCount(@Valid StadVehicleDriverCountSaveReqVO updateReqVO);

    /**
     * 删除接单车辆及驾驶员数量统计
     *
     * @param id 编号
     */
    void deleteStadVehicleDriverCount(Integer id);

    /**
     * 获得接单车辆及驾驶员数量统计
     *
     * @param id 编号
     * @return 接单车辆及驾驶员数量统计
     */
    StadVehicleDriverCountDO getStadVehicleDriverCount(Integer id);

    /**
     * 获得接单车辆及驾驶员数量统计分页
     *
     * @param pageReqVO 分页查询
     * @return 接单车辆及驾驶员数量统计分页
     */
    PageResult<StadVehicleDriverCountDO> getStadVehicleDriverCountPage(StadVehicleDriverCountPageReqVO pageReqVO);

}