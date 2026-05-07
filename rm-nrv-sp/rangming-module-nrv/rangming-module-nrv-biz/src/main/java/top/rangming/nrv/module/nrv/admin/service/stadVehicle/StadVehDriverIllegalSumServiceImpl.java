package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehDriverIllegalSumDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadVehicle.StadVehDriverIllegalSumMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 非法驾驶员数和车辆数统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadVehDriverIllegalSumServiceImpl implements StadVehDriverIllegalSumService {

    @Resource
    private StadVehDriverIllegalSumMapper stadVehDriverIllegalSumMapper;

    @Override
    public Integer createStadVehDriverIllegalSum(StadVehDriverIllegalSumSaveReqVO createReqVO) {
        // 插入
        StadVehDriverIllegalSumDO stadVehDriverIllegalSum = BeanUtils.toBean(createReqVO, StadVehDriverIllegalSumDO.class);
        stadVehDriverIllegalSumMapper.insert(stadVehDriverIllegalSum);
        // 返回
        return stadVehDriverIllegalSum.getId();
    }

    @Override
    public void updateStadVehDriverIllegalSum(StadVehDriverIllegalSumSaveReqVO updateReqVO) {
        // 校验存在
        validateStadVehDriverIllegalSumExists(updateReqVO.getId());
        // 更新
        StadVehDriverIllegalSumDO updateObj = BeanUtils.toBean(updateReqVO, StadVehDriverIllegalSumDO.class);
        stadVehDriverIllegalSumMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadVehDriverIllegalSum(Integer id) {
        // 校验存在
        validateStadVehDriverIllegalSumExists(id);
        // 删除
        stadVehDriverIllegalSumMapper.deleteById(id);
    }

    private void validateStadVehDriverIllegalSumExists(Integer id) {
        if (stadVehDriverIllegalSumMapper.selectById(id) == null) {
            throw exception(STAD_VEH_DRIVER_ILLEGAL_SUM_NOT_EXISTS);
        }
    }

    @Override
    public StadVehDriverIllegalSumDO getStadVehDriverIllegalSum(Integer id) {
        return stadVehDriverIllegalSumMapper.selectById(id);
    }

    @Override
    public PageResult<StadVehDriverIllegalSumDO> getStadVehDriverIllegalSumPage(StadVehDriverIllegalSumPageReqVO pageReqVO) {
        return stadVehDriverIllegalSumMapper.selectPage(pageReqVO);
    }

}