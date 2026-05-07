package top.rangming.nrv.module.nrv.admin.service.stadRated;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerSumDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated.StadRatedPassengerSumMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 乘客服务满意度统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadRatedPassengerSumServiceImpl implements StadRatedPassengerSumService {

    @Resource
    private StadRatedPassengerSumMapper stadRatedPassengerSumMapper;

    @Override
    public Long createStadRatedPassengerSum(StadRatedPassengerSumSaveReqVO createReqVO) {
        // 插入
        StadRatedPassengerSumDO stadRatedPassengerSum = BeanUtils.toBean(createReqVO, StadRatedPassengerSumDO.class);
        stadRatedPassengerSumMapper.insert(stadRatedPassengerSum);
        // 返回
        return stadRatedPassengerSum.getId();
    }

    @Override
    public void updateStadRatedPassengerSum(StadRatedPassengerSumSaveReqVO updateReqVO) {
        // 校验存在
        validateStadRatedPassengerSumExists(updateReqVO.getId());
        // 更新
        StadRatedPassengerSumDO updateObj = BeanUtils.toBean(updateReqVO, StadRatedPassengerSumDO.class);
        stadRatedPassengerSumMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadRatedPassengerSum(Long id) {
        // 校验存在
        validateStadRatedPassengerSumExists(id);
        // 删除
        stadRatedPassengerSumMapper.deleteById(id);
    }

    private void validateStadRatedPassengerSumExists(Long id) {
        if (stadRatedPassengerSumMapper.selectById(id) == null) {
            throw exception(STAD_RATED_PASSENGER_SUM_NOT_EXISTS);
        }
    }

    @Override
    public StadRatedPassengerSumDO getStadRatedPassengerSum(Long id) {
        return stadRatedPassengerSumMapper.selectById(id);
    }

    @Override
    public PageResult<StadRatedPassengerSumDO> getStadRatedPassengerSumPage(StadRatedPassengerSumPageReqVO pageReqVO) {
        return stadRatedPassengerSumMapper.selectPage(pageReqVO);
    }

}