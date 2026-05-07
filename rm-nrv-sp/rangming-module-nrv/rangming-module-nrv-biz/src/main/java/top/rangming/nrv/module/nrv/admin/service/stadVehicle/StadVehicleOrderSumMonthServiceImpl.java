package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleOrderSumMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle.StadVehicleOrderSumMonthMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 车辆日均运营情况月报 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadVehicleOrderSumMonthServiceImpl implements StadVehicleOrderSumMonthService {

    @Resource
    private StadVehicleOrderSumMonthMapper stadVehicleOrderSumMonthMapper;

    @Override
    public Long createStadVehicleOrderSumMonth(StadVehicleOrderSumMonthSaveReqVO createReqVO) {
        // 插入
        StadVehicleOrderSumMonthDO stadVehicleOrderSumMonth = BeanUtils.toBean(createReqVO, StadVehicleOrderSumMonthDO.class);
        stadVehicleOrderSumMonthMapper.insert(stadVehicleOrderSumMonth);
        // 返回
        return stadVehicleOrderSumMonth.getId();
    }

    @Override
    public void updateStadVehicleOrderSumMonth(StadVehicleOrderSumMonthSaveReqVO updateReqVO) {
        // 校验存在
        validateStadVehicleOrderSumMonthExists(updateReqVO.getId());
        // 更新
        StadVehicleOrderSumMonthDO updateObj = BeanUtils.toBean(updateReqVO, StadVehicleOrderSumMonthDO.class);
        stadVehicleOrderSumMonthMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadVehicleOrderSumMonth(Long id) {
        // 校验存在
        validateStadVehicleOrderSumMonthExists(id);
        // 删除
        stadVehicleOrderSumMonthMapper.deleteById(id);
    }

    private void validateStadVehicleOrderSumMonthExists(Long id) {
        if (stadVehicleOrderSumMonthMapper.selectById(id) == null) {
            throw exception(STAD_VEHICLE_ORDER_SUM_MONTH_NOT_EXISTS);
        }
    }

    @Override
    public StadVehicleOrderSumMonthDO getStadVehicleOrderSumMonth(Long id) {
        return stadVehicleOrderSumMonthMapper.selectById(id);
    }

    @Override
    public PageResult<StadVehicleOrderSumMonthDO> getStadVehicleOrderSumMonthPage(StadVehicleOrderSumMonthPageReqVO pageReqVO) {
        return stadVehicleOrderSumMonthMapper.selectPage(pageReqVO);
    }

}