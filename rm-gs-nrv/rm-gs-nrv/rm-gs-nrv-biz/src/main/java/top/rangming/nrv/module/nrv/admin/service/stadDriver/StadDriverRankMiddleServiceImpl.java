package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRankMiddleDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver.StadDriverRankMiddleMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 从业人员月排名中间处理 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadDriverRankMiddleServiceImpl implements StadDriverRankMiddleService {

    @Resource
    private StadDriverRankMiddleMapper stadDriverRankMiddleMapper;

    @Override
    public Integer createStadDriverRankMiddle(StadDriverRankMiddleSaveReqVO createReqVO) {
        // 插入
        StadDriverRankMiddleDO stadDriverRankMiddle = BeanUtils.toBean(createReqVO, StadDriverRankMiddleDO.class);
        stadDriverRankMiddleMapper.insert(stadDriverRankMiddle);
        // 返回
        return stadDriverRankMiddle.getId();
    }

    @Override
    public void updateStadDriverRankMiddle(StadDriverRankMiddleSaveReqVO updateReqVO) {
        // 校验存在
        validateStadDriverRankMiddleExists(updateReqVO.getId());
        // 更新
        StadDriverRankMiddleDO updateObj = BeanUtils.toBean(updateReqVO, StadDriverRankMiddleDO.class);
        stadDriverRankMiddleMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadDriverRankMiddle(Integer id) {
        // 校验存在
        validateStadDriverRankMiddleExists(id);
        // 删除
        stadDriverRankMiddleMapper.deleteById(id);
    }

    private void validateStadDriverRankMiddleExists(Integer id) {
        if (stadDriverRankMiddleMapper.selectById(id) == null) {
            throw exception(STAD_DRIVER_RANK_MIDDLE_NOT_EXISTS);
        }
    }

    @Override
    public StadDriverRankMiddleDO getStadDriverRankMiddle(Integer id) {
        return stadDriverRankMiddleMapper.selectById(id);
    }

    @Override
    public PageResult<StadDriverRankMiddleDO> getStadDriverRankMiddlePage(StadDriverRankMiddlePageReqVO pageReqVO) {
        return stadDriverRankMiddleMapper.selectPage(pageReqVO);
    }

}