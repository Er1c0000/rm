package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleMonthRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 车辆月营收情况统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadVehicleMonthRevenueService {

    /**
     * 创建车辆月营收情况统计
     */
    String createStadVehicleMonthRevenue(StadVehicleMonthRevenueSaveReqVO createReqVO);

    /**
     * 更新车辆月营收情况统计
     */
    void updateStadVehicleMonthRevenue(StadVehicleMonthRevenueSaveReqVO updateReqVO);

    /**
     * 删除车辆月营收情况统计
     */
    void deleteStadVehicleMonthRevenue(String showDate, String address, String companyId, String vehicleNo);

    /**
     * 获得车辆月营收情况统计
     */
    StadVehicleMonthRevenueDO getStadVehicleMonthRevenue(String showDate, String address, String companyId, String vehicleNo);

    /**
     * 获得车辆月营收情况统计分页
     */
    PageResult<StadVehicleMonthRevenueDO> getStadVehicleMonthRevenuePage(StadVehicleMonthRevenuePageReqVO pageReqVO);
}
