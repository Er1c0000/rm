package top.rangming.nrv.module.nrv.admin.service.calculate;

/**
 * 数据分析页面，定时统计功能
 */
public interface CalculateStadService {
    //todo
    /**
     *
     * 从业人员基础数据统计
     * 统计更新 t_stad_base_driver_info
     */
    int calculateDriverInfoStatistics();

    /**
     * 营运车辆基础数据统计
     * 统计更新   t_stad_base_vehicle_brand_info 和 t_stad_base_vehicle_info
     */
    int calculateVehicleInfoStatistics();

    /**
     * 企业营运数据统计
     * 统计更新 t_stad_operate_pay_day
     */
    int calculateCompanyRunStatistics();

    /**
     * 车辆营运数据统计
     */
    int calculateVehicleRunDayStatistics();
    int calculateVehicleRunMonthStatistics();

    /**
     * 驾驶员营运数据统计
     */
    int calculateDriverRunDayStatistics();
    int calculateDriverRunMonthStatistics();

    /**
     * 订单营运数据统计
     */
    int calculateOrderRunDayStatistics();
    int calculateOrderRunMonthStatistics();

    /**
     * 营运数据分布统计
     */
    int calculateOperateDistributionDayStatistics();
    int calculateOperateDistributionMonthStatistics();

    /**
     * 驾驶员营收统计
     */
    int calculateDriverRevenueStatistics();

    /**
     * 车辆营收统计
     */
    int calculateVehicleRevenueStatistics();
}
