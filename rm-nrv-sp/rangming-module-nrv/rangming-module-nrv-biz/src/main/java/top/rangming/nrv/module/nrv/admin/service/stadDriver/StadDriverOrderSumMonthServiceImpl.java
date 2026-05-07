package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverOrderSumMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver.StadDriverOrderSumMonthMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 驾驶员均运营情况月报 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadDriverOrderSumMonthServiceImpl implements StadDriverOrderSumMonthService {

    @Resource
    private StadDriverOrderSumMonthMapper stadDriverOrderSumMonthMapper;

    @Override
    public Long createStadDriverOrderSumMonth(StadDriverOrderSumMonthSaveReqVO createReqVO) {
        // 插入
        StadDriverOrderSumMonthDO stadDriverOrderSumMonth = BeanUtils.toBean(createReqVO, StadDriverOrderSumMonthDO.class);
        stadDriverOrderSumMonthMapper.insert(stadDriverOrderSumMonth);
        // 返回
        return stadDriverOrderSumMonth.getId();
    }

    @Override
    public void updateStadDriverOrderSumMonth(StadDriverOrderSumMonthSaveReqVO updateReqVO) {
        // 校验存在
        validateStadDriverOrderSumMonthExists(updateReqVO.getId());
        // 更新
        StadDriverOrderSumMonthDO updateObj = BeanUtils.toBean(updateReqVO, StadDriverOrderSumMonthDO.class);
        stadDriverOrderSumMonthMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadDriverOrderSumMonth(Long id) {
        // 校验存在
        validateStadDriverOrderSumMonthExists(id);
        // 删除
        stadDriverOrderSumMonthMapper.deleteById(id);
    }

    private void validateStadDriverOrderSumMonthExists(Long id) {
        if (stadDriverOrderSumMonthMapper.selectById(id) == null) {
            throw exception(STAD_DRIVER_ORDER_SUM_MONTH_NOT_EXISTS);
        }
    }

    @Override
    public StadDriverOrderSumMonthDO getStadDriverOrderSumMonth(Long id) {
        return stadDriverOrderSumMonthMapper.selectById(id);
    }

    @Override
    public PageResult<StadDriverOrderSumMonthDO> getStadDriverOrderSumMonthPage(StadDriverOrderSumMonthPageReqVO pageReqVO) {
        return stadDriverOrderSumMonthMapper.selectPage(pageReqVO);
    }

}