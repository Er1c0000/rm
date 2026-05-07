package top.rangming.nrv.module.nrv.admin.service.stadOrder;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderOperateDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadOrder.StadOrderOperateMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 营运订单数据统计分析 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadOrderOperateServiceImpl implements StadOrderOperateService {

    @Resource
    private StadOrderOperateMapper stadOrderOperateMapper;

    @Override
    public Integer createStadOrderOperate(StadOrderOperateSaveReqVO createReqVO) {
        // 插入
        StadOrderOperateDO stadOrderOperate = BeanUtils.toBean(createReqVO, StadOrderOperateDO.class);
        stadOrderOperateMapper.insert(stadOrderOperate);
        // 返回
        return stadOrderOperate.getId();
    }

    @Override
    public void updateStadOrderOperate(StadOrderOperateSaveReqVO updateReqVO) {
        // 校验存在
        validateStadOrderOperateExists(updateReqVO.getId());
        // 更新
        StadOrderOperateDO updateObj = BeanUtils.toBean(updateReqVO, StadOrderOperateDO.class);
        stadOrderOperateMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadOrderOperate(Integer id) {
        // 校验存在
        validateStadOrderOperateExists(id);
        // 删除
        stadOrderOperateMapper.deleteById(id);
    }

    private void validateStadOrderOperateExists(Integer id) {
        if (stadOrderOperateMapper.selectById(id) == null) {
            throw exception(STAD_ORDER_OPERATE_NOT_EXISTS);
        }
    }

    @Override
    public StadOrderOperateDO getStadOrderOperate(Integer id) {
        return stadOrderOperateMapper.selectById(id);
    }

    @Override
    public PageResult<StadOrderOperateDO> getStadOrderOperatePage(StadOrderOperatePageReqVO pageReqVO) {
        return stadOrderOperateMapper.selectPage(pageReqVO);
    }

}