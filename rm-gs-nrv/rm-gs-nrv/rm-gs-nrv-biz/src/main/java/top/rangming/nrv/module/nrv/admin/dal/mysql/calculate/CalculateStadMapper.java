package top.rangming.nrv.module.nrv.admin.dal.mysql.calculate;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;

@Mapper
@DS("nrvsp")
public interface CalculateStadMapper {
    // 从业人员分析统计
    int insertDriverInfoStatistics();

    // 营运车辆分析统计
    int insertVehicleInfoStatistics();
    int insertVehicleBrandInfoStatistics();

    // 企业营运分析统计
    int insertCompanyRunStatistics();


    // 车辆营运统计
    int insertVehicleRunDayStatistics();
    int insertVehicleRunMonthStatistics();

    // 驾驶员营运统计
    int insertDriverRunDayStatistics();
    int insertDriverRunMonthStatistics();

    // 订单营运统计
    int insertOrderRunDayStatistics();
    int insertOrderRunMonthStatistics();

    // 营运数据分布统计
    int insertOperateDistributionDayStatistics();
    int insertOperateDistributionMonthStatistics();

    // 驾驶员营收统计
    int insertDriverRevenueStatistics();

    // 车辆营收统计
    int insertVehicleRevenueStatistics();


}
