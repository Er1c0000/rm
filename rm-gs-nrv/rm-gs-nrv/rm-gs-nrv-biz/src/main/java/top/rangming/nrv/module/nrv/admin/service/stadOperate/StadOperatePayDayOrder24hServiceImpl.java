package top.rangming.nrv.module.nrv.admin.service.stadOperate;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayOrder24hDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadOperatePayDayOrder24hMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 24小时订单 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadOperatePayDayOrder24hServiceImpl implements StadOperatePayDayOrder24hService {

    @Resource
    private StadOperatePayDayOrder24hMapper stadOperatePayDayOrder24hMapper;

    @Override
    public Integer createStadOperatePayDayOrder24h(StadOperatePayDayOrder24hSaveReqVO createReqVO) {
        // 插入
        StadOperatePayDayOrder24hDO stadOperatePayDayOrder24h = BeanUtils.toBean(createReqVO, StadOperatePayDayOrder24hDO.class);
        stadOperatePayDayOrder24hMapper.insert(stadOperatePayDayOrder24h);
        // 返回
        return stadOperatePayDayOrder24h.getId();
    }

    @Override
    public void updateStadOperatePayDayOrder24h(StadOperatePayDayOrder24hSaveReqVO updateReqVO) {
        // 校验存在
        validateStadOperatePayDayOrder24hExists(updateReqVO.getId());
        // 更新
        StadOperatePayDayOrder24hDO updateObj = BeanUtils.toBean(updateReqVO, StadOperatePayDayOrder24hDO.class);
        stadOperatePayDayOrder24hMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadOperatePayDayOrder24h(Integer id) {
        // 校验存在
        validateStadOperatePayDayOrder24hExists(id);
        // 删除
        stadOperatePayDayOrder24hMapper.deleteById(id);
    }

    private void validateStadOperatePayDayOrder24hExists(Integer id) {
        if (stadOperatePayDayOrder24hMapper.selectById(id) == null) {
            throw exception(STAD_OPERATE_PAY_DAY_ORDER24H_NOT_EXISTS);
        }
    }

    @Override
    public StadOperatePayDayOrder24hDO getStadOperatePayDayOrder24h(Integer id) {
        return stadOperatePayDayOrder24hMapper.selectById(id);
    }

    @Override
    public PageResult<StadOperatePayDayOrder24hDO> getStadOperatePayDayOrder24hPage(StadOperatePayDayOrder24hPageReqVO pageReqVO) {
        return stadOperatePayDayOrder24hMapper.selectPage(pageReqVO);
    }

}