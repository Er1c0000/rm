package top.rangming.nrv.module.nrv.admin.service.calculate;

import org.springframework.stereotype.Service;
import top.rangming.nrv.module.nrv.admin.dal.mysql.calculate.CalculateStadMapper;

import javax.annotation.Resource;

@Service
public class CalculateStadServiceImpl implements CalculateStadService{
    //todo https://rangming.feishu.cn/wiki/UuUcwzuwriHGYJkTZdWcUOAgneg#share-GJbIdgcZ7oTjjZxi4socsYNJnUb
    @Resource
    private CalculateStadMapper calculateStadMapper;

    // 从业人员分析统计，每天凌晨执行
    public int calculateDriverInfoStatistics() {
        return calculateStadMapper.insertDriverInfoStatistics();
    }

    // 营运车辆分析统计，每天凌晨执行
    public int calculateVehicleInfoStatistics() {
        int c1 = calculateStadMapper.insertVehicleBrandInfoStatistics();
        int c2 = calculateStadMapper.insertVehicleInfoStatistics();
        return c1 + c2;
    }

    // 企业营运分析统计
    public int calculateCompanyRunStatistics() {
        return calculateStadMapper.insertCompanyRunStatistics();
    }

    // 车辆营运统计
    public int calculateVehicleRunDayStatistics() {
        return calculateStadMapper.insertVehicleRunDayStatistics();
    }

    public int calculateVehicleRunMonthStatistics() {
        return calculateStadMapper.insertVehicleRunMonthStatistics();
    }

    // 驾驶员营运统计
    public int calculateDriverRunDayStatistics() {
        return calculateStadMapper.insertDriverRunDayStatistics();
    }

    public int calculateDriverRunMonthStatistics() {
        return calculateStadMapper.insertDriverRunMonthStatistics();
    }

    // 订单营运统计
    public int calculateOrderRunDayStatistics() {
        return calculateStadMapper.insertOrderRunDayStatistics();
    }

    public int calculateOrderRunMonthStatistics() {
        return calculateStadMapper.insertOrderRunMonthStatistics();
    }

    // 营运数据分布统计
    public int calculateOperateDistributionDayStatistics() {
        return calculateStadMapper.insertOperateDistributionDayStatistics();
    }

    public int calculateOperateDistributionMonthStatistics() {
        return calculateStadMapper.insertOperateDistributionMonthStatistics();
    }

    // 驾驶员营收统计
    public int calculateDriverRevenueStatistics() {
        return calculateStadMapper.insertDriverRevenueStatistics();
    }

    // 车辆营收统计
    public int calculateVehicleRevenueStatistics() {
        return calculateStadMapper.insertVehicleRevenueStatistics();
    }
}
