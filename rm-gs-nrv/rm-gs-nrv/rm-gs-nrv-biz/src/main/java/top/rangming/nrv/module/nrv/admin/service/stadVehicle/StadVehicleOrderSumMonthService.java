package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleOrderSumMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 车辆日均运营情况月报 Service 接口
 *
 * @author adminRm01
 */
public interface StadVehicleOrderSumMonthService {

    /**
     * 创建车辆日均运营情况月报
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadVehicleOrderSumMonth(@Valid StadVehicleOrderSumMonthSaveReqVO createReqVO);

    /**
     * 更新车辆日均运营情况月报
     *
     * @param updateReqVO 更新信息
     */
    void updateStadVehicleOrderSumMonth(@Valid StadVehicleOrderSumMonthSaveReqVO updateReqVO);

    /**
     * 删除车辆日均运营情况月报
     *
     * @param id 编号
     */
    void deleteStadVehicleOrderSumMonth(Long id);

    /**
     * 获得车辆日均运营情况月报
     *
     * @param id 编号
     * @return 车辆日均运营情况月报
     */
    StadVehicleOrderSumMonthDO getStadVehicleOrderSumMonth(Long id);

    /**
     * 获得车辆日均运营情况月报分页
     *
     * @param pageReqVO 分页查询
     * @return 车辆日均运营情况月报分页
     */
    PageResult<StadVehicleOrderSumMonthDO> getStadVehicleOrderSumMonthPage(StadVehicleOrderSumMonthPageReqVO pageReqVO);

}