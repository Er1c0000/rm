package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDriverCountDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle.StadVehicleDriverCountMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 接单车辆及驾驶员数量统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadVehicleDriverCountServiceImpl implements StadVehicleDriverCountService {

    @Resource
    private StadVehicleDriverCountMapper stadVehicleDriverCountMapper;

    @Override
    public Integer createStadVehicleDriverCount(StadVehicleDriverCountSaveReqVO createReqVO) {
        // 插入
        StadVehicleDriverCountDO stadVehicleDriverCount = BeanUtils.toBean(createReqVO, StadVehicleDriverCountDO.class);
        stadVehicleDriverCountMapper.insert(stadVehicleDriverCount);
        // 返回
        return stadVehicleDriverCount.getId();
    }

    @Override
    public void updateStadVehicleDriverCount(StadVehicleDriverCountSaveReqVO updateReqVO) {
        // 校验存在
        validateStadVehicleDriverCountExists(updateReqVO.getId());
        // 更新
        StadVehicleDriverCountDO updateObj = BeanUtils.toBean(updateReqVO, StadVehicleDriverCountDO.class);
        stadVehicleDriverCountMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadVehicleDriverCount(Integer id) {
        // 校验存在
        validateStadVehicleDriverCountExists(id);
        // 删除
        stadVehicleDriverCountMapper.deleteById(id);
    }

    private void validateStadVehicleDriverCountExists(Integer id) {
        if (stadVehicleDriverCountMapper.selectById(id) == null) {
            throw exception(STAD_VEHICLE_DRIVER_COUNT_NOT_EXISTS);
        }
    }

    @Override
    public StadVehicleDriverCountDO getStadVehicleDriverCount(Integer id) {
        return stadVehicleDriverCountMapper.selectById(id);
    }

    @Override
    public PageResult<StadVehicleDriverCountDO> getStadVehicleDriverCountPage(StadVehicleDriverCountPageReqVO pageReqVO) {
        return stadVehicleDriverCountMapper.selectPage(pageReqVO);
    }

}