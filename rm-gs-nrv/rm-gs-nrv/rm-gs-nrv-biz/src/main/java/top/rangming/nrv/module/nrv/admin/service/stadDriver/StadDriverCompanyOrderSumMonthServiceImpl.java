package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverCompanyOrderSumMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver.StadDriverCompanyOrderSumMonthMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 以企业维度的驾驶员均运营情况月报 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadDriverCompanyOrderSumMonthServiceImpl implements StadDriverCompanyOrderSumMonthService {

    @Resource
    private StadDriverCompanyOrderSumMonthMapper stadDriverCompanyOrderSumMonthMapper;

    @Override
    public Long createStadDriverCompanyOrderSumMonth(StadDriverCompanyOrderSumMonthSaveReqVO createReqVO) {
        // 插入
        StadDriverCompanyOrderSumMonthDO stadDriverCompanyOrderSumMonth = BeanUtils.toBean(createReqVO, StadDriverCompanyOrderSumMonthDO.class);
        stadDriverCompanyOrderSumMonthMapper.insert(stadDriverCompanyOrderSumMonth);
        // 返回
        return stadDriverCompanyOrderSumMonth.getId();
    }

    @Override
    public void updateStadDriverCompanyOrderSumMonth(StadDriverCompanyOrderSumMonthSaveReqVO updateReqVO) {
        // 校验存在
        validateStadDriverCompanyOrderSumMonthExists(updateReqVO.getId());
        // 更新
        StadDriverCompanyOrderSumMonthDO updateObj = BeanUtils.toBean(updateReqVO, StadDriverCompanyOrderSumMonthDO.class);
        stadDriverCompanyOrderSumMonthMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadDriverCompanyOrderSumMonth(Long id) {
        // 校验存在
        validateStadDriverCompanyOrderSumMonthExists(id);
        // 删除
        stadDriverCompanyOrderSumMonthMapper.deleteById(id);
    }

    private void validateStadDriverCompanyOrderSumMonthExists(Long id) {
        if (stadDriverCompanyOrderSumMonthMapper.selectById(id) == null) {
            throw exception(STAD_DRIVER_COMPANY_ORDER_SUM_MONTH_NOT_EXISTS);
        }
    }

    @Override
    public StadDriverCompanyOrderSumMonthDO getStadDriverCompanyOrderSumMonth(Long id) {
        return stadDriverCompanyOrderSumMonthMapper.selectById(id);
    }

    @Override
    public PageResult<StadDriverCompanyOrderSumMonthDO> getStadDriverCompanyOrderSumMonthPage(StadDriverCompanyOrderSumMonthPageReqVO pageReqVO) {
        return stadDriverCompanyOrderSumMonthMapper.selectPage(pageReqVO);
    }

}