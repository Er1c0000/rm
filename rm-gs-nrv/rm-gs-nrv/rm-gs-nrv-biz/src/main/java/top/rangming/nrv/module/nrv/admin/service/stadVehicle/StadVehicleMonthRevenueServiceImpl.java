package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleMonthRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadVehicleRunMonthMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 车辆月营收情况统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadVehicleMonthRevenueServiceImpl implements StadVehicleMonthRevenueService {

    @Resource
    private StadVehicleRunMonthMapper stadVehicleRunMonthMapper;

    @Override
    public String createStadVehicleMonthRevenue(StadVehicleMonthRevenueSaveReqVO createReqVO) {
        // 插入
        StadVehicleMonthRevenueDO stadVehicleMonthRevenue = BeanUtils.toBean(createReqVO, StadVehicleMonthRevenueDO.class);
        stadVehicleRunMonthMapper.insert(stadVehicleMonthRevenue);
        // 返回联合主键信息
        return stadVehicleMonthRevenue.getShowDate() + "_" +
                stadVehicleMonthRevenue.getAddress() + "_" +
                stadVehicleMonthRevenue.getCompanyId() + "_" +
                stadVehicleMonthRevenue.getVehicleNo();
    }

    @Override
    public void updateStadVehicleMonthRevenue(StadVehicleMonthRevenueSaveReqVO updateReqVO) {
        // 校验存在 - 使用联合主键校验
        validateStadVehicleMonthRevenueExists(updateReqVO.getShowDate(),
                updateReqVO.getAddress(),
                updateReqVO.getCompanyId(),
                updateReqVO.getVehicleNo());
        // 更新
        StadVehicleMonthRevenueDO updateObj = BeanUtils.toBean(updateReqVO, StadVehicleMonthRevenueDO.class);
        // 使用条件更新而不是 updateById
        LambdaUpdateWrapper<StadVehicleMonthRevenueDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(StadVehicleMonthRevenueDO::getShowDate, updateObj.getShowDate())
                .eq(StadVehicleMonthRevenueDO::getAddress, updateObj.getAddress())
                .eq(StadVehicleMonthRevenueDO::getCompanyId, updateObj.getCompanyId())
                .eq(StadVehicleMonthRevenueDO::getVehicleNo, updateObj.getVehicleNo());
        stadVehicleRunMonthMapper.update(updateObj, updateWrapper);
    }

    @Override
    public void deleteStadVehicleMonthRevenue(String showDate, String address, String companyId, String vehicleNo) {
        // 校验存在
        validateStadVehicleMonthRevenueExists(showDate, address, companyId, vehicleNo);
        // 删除 - 使用联合主键条件删除
        LambdaQueryWrapper<StadVehicleMonthRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadVehicleMonthRevenueDO::getShowDate, showDate)
                .eq(StadVehicleMonthRevenueDO::getAddress, address)
                .eq(StadVehicleMonthRevenueDO::getCompanyId, companyId)
                .eq(StadVehicleMonthRevenueDO::getVehicleNo, vehicleNo);
        stadVehicleRunMonthMapper.delete(queryWrapper);
    }

    private void validateStadVehicleMonthRevenueExists(String showDate, String address, String companyId, String vehicleNo) {
        LambdaQueryWrapper<StadVehicleMonthRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadVehicleMonthRevenueDO::getShowDate, showDate)
                .eq(StadVehicleMonthRevenueDO::getAddress, address)
                .eq(StadVehicleMonthRevenueDO::getCompanyId, companyId)
                .eq(StadVehicleMonthRevenueDO::getVehicleNo, vehicleNo);

        if (stadVehicleRunMonthMapper.selectOne(queryWrapper) == null) {
            throw exception(STAD_VEHICLE_MONTH_REVENUE_NOT_EXISTS);
        }
    }

    @Override
    public StadVehicleMonthRevenueDO getStadVehicleMonthRevenue(String showDate, String address, String companyId, String vehicleNo) {
        LambdaQueryWrapper<StadVehicleMonthRevenueDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StadVehicleMonthRevenueDO::getShowDate, showDate)
                .eq(StadVehicleMonthRevenueDO::getAddress, address)
                .eq(StadVehicleMonthRevenueDO::getCompanyId, companyId)
                .eq(StadVehicleMonthRevenueDO::getVehicleNo, vehicleNo);
        return stadVehicleRunMonthMapper.selectOne(queryWrapper);
    }

    @Override
    public PageResult<StadVehicleMonthRevenueDO> getStadVehicleMonthRevenuePage(StadVehicleMonthRevenuePageReqVO pageReqVO) {
        return stadVehicleRunMonthMapper.selectPage(pageReqVO);
    }
}