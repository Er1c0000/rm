package top.rangming.nrv.module.nrv.admin.service.stadOrder;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderCancelDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadOrder.StadOrderCancelMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 删除订单统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadOrderCancelServiceImpl implements StadOrderCancelService {

    @Resource
    private StadOrderCancelMapper stadOrderCancelMapper;

    @Override
    public Long createStadOrderCancel(StadOrderCancelSaveReqVO createReqVO) {
        // 插入
        StadOrderCancelDO stadOrderCancel = BeanUtils.toBean(createReqVO, StadOrderCancelDO.class);
        stadOrderCancelMapper.insert(stadOrderCancel);
        // 返回
        return stadOrderCancel.getId();
    }

    @Override
    public void updateStadOrderCancel(StadOrderCancelSaveReqVO updateReqVO) {
        // 校验存在
        validateStadOrderCancelExists(updateReqVO.getId());
        // 更新
        StadOrderCancelDO updateObj = BeanUtils.toBean(updateReqVO, StadOrderCancelDO.class);
        stadOrderCancelMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadOrderCancel(Long id) {
        // 校验存在
        validateStadOrderCancelExists(id);
        // 删除
        stadOrderCancelMapper.deleteById(id);
    }

    private void validateStadOrderCancelExists(Long id) {
        if (stadOrderCancelMapper.selectById(id) == null) {
            throw exception(STAD_ORDER_CANCEL_NOT_EXISTS);
        }
    }

    @Override
    public StadOrderCancelDO getStadOrderCancel(Long id) {
        return stadOrderCancelMapper.selectById(id);
    }

    @Override
    public PageResult<StadOrderCancelDO> getStadOrderCancelPage(StadOrderCancelPageReqVO pageReqVO) {
        return stadOrderCancelMapper.selectPage(pageReqVO);
    }

}