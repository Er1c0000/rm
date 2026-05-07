package top.rangming.nrv.module.nrv.admin.service.stadRated;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated.StadRatedDriverMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 驾驶员信誉信息统计 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadRatedDriverServiceImpl implements StadRatedDriverService {

    @Resource
    private StadRatedDriverMapper stadRatedDriverMapper;

    @Override
    public Long createStadRatedDriver(StadRatedDriverSaveReqVO createReqVO) {
        // 插入
        StadRatedDriverDO stadRatedDriver = BeanUtils.toBean(createReqVO, StadRatedDriverDO.class);
        stadRatedDriverMapper.insert(stadRatedDriver);
        // 返回
        return stadRatedDriver.getId();
    }

    @Override
    public void updateStadRatedDriver(StadRatedDriverSaveReqVO updateReqVO) {
        // 校验存在
        validateStadRatedDriverExists(updateReqVO.getId());
        // 更新
        StadRatedDriverDO updateObj = BeanUtils.toBean(updateReqVO, StadRatedDriverDO.class);
        stadRatedDriverMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadRatedDriver(Long id) {
        // 校验存在
        validateStadRatedDriverExists(id);
        // 删除
        stadRatedDriverMapper.deleteById(id);
    }

    private void validateStadRatedDriverExists(Long id) {
        if (stadRatedDriverMapper.selectById(id) == null) {
            throw exception(STAD_RATED_DRIVER_NOT_EXISTS);
        }
    }

    @Override
    public StadRatedDriverDO getStadRatedDriver(Long id) {
        return stadRatedDriverMapper.selectById(id);
    }

    @Override
    public PageResult<StadRatedDriverDO> getStadRatedDriverPage(StadRatedDriverPageReqVO pageReqVO) {
        return stadRatedDriverMapper.selectPage(pageReqVO);
    }

}