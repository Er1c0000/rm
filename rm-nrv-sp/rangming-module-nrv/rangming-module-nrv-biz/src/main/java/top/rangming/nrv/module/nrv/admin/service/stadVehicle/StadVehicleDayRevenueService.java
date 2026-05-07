package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDayRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 车辆日营收情况统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadVehicleDayRevenueService {

/*    *//**
     * 创建车辆日营收情况统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     *//*
    String createStadVehicleDayRevenue(@Valid StadVehicleDayRevenueSaveReqVO createReqVO);

    *//**
     * 更新车辆日营收情况统计
     *
     * @param updateReqVO 更新信息
     *//*
    void updateStadVehicleDayRevenue(@Valid StadVehicleDayRevenueSaveReqVO updateReqVO);*/

    /**
     * 删除车辆日营收情况统计
     *
     * @param id 编号
     */
    void deleteStadVehicleDayRevenue(String id);

    /**
     * 获得车辆日营收情况统计
     *
     * @param id 编号
     * @return 车辆日营收情况统计
     */
    StadVehicleDayRevenueDO getStadVehicleDayRevenue(String id);

    /**
     * 获得车辆日营收情况统计分页
     *
     * @param pageReqVO 分页查询
     * @return 车辆日营收情况统计分页
     */
    PageResult<StadVehicleDayRevenueDO> getStadVehicleDayRevenuePage(StadVehicleDayRevenuePageReqVO pageReqVO);

}