package top.rangming.nrv.module.nrv.admin.service.stadRated;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverPunishDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated.StadRatedDriverPunishMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 驾驶员处罚信息统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadRatedDriverPunishServiceImpl implements StadRatedDriverPunishService {

    @Resource
    private StadRatedDriverPunishMapper stadRatedDriverPunishMapper;

    @Override
    public Long createStadRatedDriverPunish(StadRatedDriverPunishSaveReqVO createReqVO) {
        // 插入
        StadRatedDriverPunishDO stadRatedDriverPunish = BeanUtils.toBean(createReqVO, StadRatedDriverPunishDO.class);
        stadRatedDriverPunishMapper.insert(stadRatedDriverPunish);
        // 返回
        return stadRatedDriverPunish.getId();
    }

    @Override
    public void updateStadRatedDriverPunish(StadRatedDriverPunishSaveReqVO updateReqVO) {
        // 校验存在
        validateStadRatedDriverPunishExists(updateReqVO.getId());
        // 更新
        StadRatedDriverPunishDO updateObj = BeanUtils.toBean(updateReqVO, StadRatedDriverPunishDO.class);
        stadRatedDriverPunishMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadRatedDriverPunish(Long id) {
        // 校验存在
        validateStadRatedDriverPunishExists(id);
        // 删除
        stadRatedDriverPunishMapper.deleteById(id);
    }

    private void validateStadRatedDriverPunishExists(Long id) {
        if (stadRatedDriverPunishMapper.selectById(id) == null) {
            throw exception(STAD_RATED_DRIVER_PUNISH_NOT_EXISTS);
        }
    }

    @Override
    public StadRatedDriverPunishDO getStadRatedDriverPunish(Long id) {
        return stadRatedDriverPunishMapper.selectById(id);
    }

    @Override
    public PageResult<StadRatedDriverPunishDO> getStadRatedDriverPunishPage(StadRatedDriverPunishPageReqVO pageReqVO) {
        return stadRatedDriverPunishMapper.selectPage(pageReqVO);
    }

}