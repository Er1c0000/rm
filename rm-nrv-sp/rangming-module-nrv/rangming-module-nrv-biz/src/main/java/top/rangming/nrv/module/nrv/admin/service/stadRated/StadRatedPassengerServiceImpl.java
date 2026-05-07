package top.rangming.nrv.module.nrv.admin.service.stadRated;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated.StadRatedPassengerMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 乘客评价信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadRatedPassengerServiceImpl implements StadRatedPassengerService {

    @Resource
    private StadRatedPassengerMapper stadRatedPassengerMapper;

    @Override
    public Long createStadRatedPassenger(StadRatedPassengerSaveReqVO createReqVO) {
        // 插入
        StadRatedPassengerDO stadRatedPassenger = BeanUtils.toBean(createReqVO, StadRatedPassengerDO.class);
        stadRatedPassengerMapper.insert(stadRatedPassenger);
        // 返回
        return stadRatedPassenger.getId();
    }

    @Override
    public void updateStadRatedPassenger(StadRatedPassengerSaveReqVO updateReqVO) {
        // 校验存在
        validateStadRatedPassengerExists(updateReqVO.getId());
        // 更新
        StadRatedPassengerDO updateObj = BeanUtils.toBean(updateReqVO, StadRatedPassengerDO.class);
        stadRatedPassengerMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadRatedPassenger(Long id) {
        // 校验存在
        validateStadRatedPassengerExists(id);
        // 删除
        stadRatedPassengerMapper.deleteById(id);
    }

    private void validateStadRatedPassengerExists(Long id) {
        if (stadRatedPassengerMapper.selectById(id) == null) {
            throw exception(STAD_RATED_PASSENGER_NOT_EXISTS);
        }
    }

    @Override
    public StadRatedPassengerDO getStadRatedPassenger(Long id) {
        return stadRatedPassengerMapper.selectById(id);
    }

    @Override
    public PageResult<StadRatedPassengerDO> getStadRatedPassengerPage(StadRatedPassengerPageReqVO pageReqVO) {
        return stadRatedPassengerMapper.selectPage(pageReqVO);
    }

}