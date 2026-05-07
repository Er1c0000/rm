package top.rangming.nrv.module.nrv.admin.service.stadOrder;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderDistributionDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadOrder.StadOrderDistributionMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 订单和时长维度统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadOrderDistributionServiceImpl implements StadOrderDistributionService {

    @Resource
    private StadOrderDistributionMapper stadOrderDistributionMapper;

    @Override
    public Integer createStadOrderDistribution(StadOrderDistributionSaveReqVO createReqVO) {
        // 插入
        StadOrderDistributionDO stadOrderDistribution = BeanUtils.toBean(createReqVO, StadOrderDistributionDO.class);
        stadOrderDistributionMapper.insert(stadOrderDistribution);
        // 返回
        return stadOrderDistribution.getId();
    }

    @Override
    public void updateStadOrderDistribution(StadOrderDistributionSaveReqVO updateReqVO) {
        // 校验存在
        validateStadOrderDistributionExists(updateReqVO.getId());
        // 更新
        StadOrderDistributionDO updateObj = BeanUtils.toBean(updateReqVO, StadOrderDistributionDO.class);
        stadOrderDistributionMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadOrderDistribution(Integer id) {
        // 校验存在
        validateStadOrderDistributionExists(id);
        // 删除
        stadOrderDistributionMapper.deleteById(id);
    }

    private void validateStadOrderDistributionExists(Integer id) {
        if (stadOrderDistributionMapper.selectById(id) == null) {
            throw exception(STAD_ORDER_DISTRIBUTION_NOT_EXISTS);
        }
    }

    @Override
    public StadOrderDistributionDO getStadOrderDistribution(Integer id) {
        return stadOrderDistributionMapper.selectById(id);
    }

    @Override
    public PageResult<StadOrderDistributionDO> getStadOrderDistributionPage(StadOrderDistributionPageReqVO pageReqVO) {
        return stadOrderDistributionMapper.selectPage(pageReqVO);
    }

}