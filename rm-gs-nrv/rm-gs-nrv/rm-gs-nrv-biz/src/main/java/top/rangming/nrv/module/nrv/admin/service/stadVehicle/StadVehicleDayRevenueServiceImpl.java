package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDayRevenueDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle.StadVehicleDayRevenueMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 车辆日营收情况统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadVehicleDayRevenueServiceImpl implements StadVehicleDayRevenueService {

    @Resource
    private StadVehicleDayRevenueMapper stadVehicleDayRevenueMapper;

/*    @Override
    public String createStadVehicleDayRevenue(StadVehicleDayRevenueSaveReqVO createReqVO) {
        // 插入
        StadVehicleDayRevenueDO stadVehicleDayRevenue = BeanUtils.toBean(createReqVO, StadVehicleDayRevenueDO.class);
        stadVehicleDayRevenueMapper.insert(stadVehicleDayRevenue);
        // 返回
        return stadVehicleDayRevenue.getId();
    }*/

/*    @Override
    public void updateStadVehicleDayRevenue(StadVehicleDayRevenueSaveReqVO updateReqVO) {
        // 校验存在
        validateStadVehicleDayRevenueExists(updateReqVO.getId());
        // 更新
        StadVehicleDayRevenueDO updateObj = BeanUtils.toBean(updateReqVO, StadVehicleDayRevenueDO.class);
        stadVehicleDayRevenueMapper.updateById(updateObj);
    }*/

    @Override
    public void deleteStadVehicleDayRevenue(String id) {
        // 校验存在
        validateStadVehicleDayRevenueExists(id);
        // 删除
        stadVehicleDayRevenueMapper.deleteById(id);
    }

    private void validateStadVehicleDayRevenueExists(String id) {
        if (stadVehicleDayRevenueMapper.selectById(id) == null) {
            throw exception(STAD_VEHICLE_DAY_REVENUE_NOT_EXISTS);
        }
    }

    @Override
    public StadVehicleDayRevenueDO getStadVehicleDayRevenue(String id) {
        return stadVehicleDayRevenueMapper.selectById(id);
    }

    @Override
    public PageResult<StadVehicleDayRevenueDO> getStadVehicleDayRevenuePage(StadVehicleDayRevenuePageReqVO pageReqVO) {
        return stadVehicleDayRevenueMapper.selectPage(pageReqVO);
    }

}