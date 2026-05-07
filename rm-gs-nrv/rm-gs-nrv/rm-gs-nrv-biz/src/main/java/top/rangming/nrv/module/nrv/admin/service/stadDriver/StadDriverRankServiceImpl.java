package top.rangming.nrv.module.nrv.admin.service.stadDriver;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRankDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadDriver.StadDriverRankMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 从业人员月排名 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadDriverRankServiceImpl implements StadDriverRankService {

    @Resource
    private StadDriverRankMapper stadDriverRankMapper;

    @Override
    public Integer createStadDriverRank(StadDriverRankSaveReqVO createReqVO) {
        // 插入
        StadDriverRankDO stadDriverRank = BeanUtils.toBean(createReqVO, StadDriverRankDO.class);
        stadDriverRankMapper.insert(stadDriverRank);
        // 返回
        return stadDriverRank.getId();
    }

    @Override
    public void updateStadDriverRank(StadDriverRankSaveReqVO updateReqVO) {
        // 校验存在
        validateStadDriverRankExists(updateReqVO.getId());
        // 更新
        StadDriverRankDO updateObj = BeanUtils.toBean(updateReqVO, StadDriverRankDO.class);
        stadDriverRankMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadDriverRank(Integer id) {
        // 校验存在
        validateStadDriverRankExists(id);
        // 删除
        stadDriverRankMapper.deleteById(id);
    }

    private void validateStadDriverRankExists(Integer id) {
        if (stadDriverRankMapper.selectById(id) == null) {
            throw exception(STAD_DRIVER_RANK_NOT_EXISTS);
        }
    }

    @Override
    public StadDriverRankDO getStadDriverRank(Integer id) {
        return stadDriverRankMapper.selectById(id);
    }

    @Override
    public PageResult<StadDriverRankDO> getStadDriverRankPage(StadDriverRankPageReqVO pageReqVO) {
        return stadDriverRankMapper.selectPage(pageReqVO);
    }

}