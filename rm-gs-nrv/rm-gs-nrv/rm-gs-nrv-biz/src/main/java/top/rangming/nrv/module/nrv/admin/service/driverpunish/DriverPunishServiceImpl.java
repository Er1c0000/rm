package top.rangming.nrv.module.nrv.admin.service.driverpunish;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.driverpunish.DriverPunishDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.driverpunish.DriverPunishMapper;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;


import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.DRIVER_PUNISH_NOT_EXISTS;

/**
 * 驾驶员处罚信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class DriverPunishServiceImpl implements DriverPunishService {

    @Resource
    private DriverPunishMapper driverPunishMapper;
    @Resource
    private CompanyInfoService companyInfoService;

    @Override
    public Long createDriverPunish(DriverPunishSaveReqVO createReqVO) {
        // 插入
        DriverPunishDO driverPunish = BeanUtils.toBean(createReqVO, DriverPunishDO.class);
        driverPunishMapper.insert(driverPunish);
        // 返回
        return driverPunish.getId();
    }

    @Override
    public void updateDriverPunish(DriverPunishSaveReqVO updateReqVO) {
        // 校验存在
        validateDriverPunishExists(updateReqVO.getId());
        // 更新
        DriverPunishDO updateObj = BeanUtils.toBean(updateReqVO, DriverPunishDO.class);
        driverPunishMapper.updateById(updateObj);
    }

    @Override
    public void deleteDriverPunish(Long id) {
        // 校验存在
        validateDriverPunishExists(id);
        // 删除
        driverPunishMapper.deleteById(id);
    }

    private void validateDriverPunishExists(Long id) {
        if (driverPunishMapper.selectById(id) == null) {
            throw exception(DRIVER_PUNISH_NOT_EXISTS);
        }
    }

    @Override
    public DriverPunishDO getDriverPunish(Long id) {
        return driverPunishMapper.selectById(id);
    }

    @Override
    public PageResult<DriverPunishDO> getDriverPunishPage(DriverPunishPageReqVO pageReqVO) {
        PageResult<DriverPunishDO> driverPunishDOPageResult = driverPunishMapper.selectPage(pageReqVO);
        List<DriverPunishDO> list = driverPunishDOPageResult.getList();
        for(DriverPunishDO driverPunishDO : list) {
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(driverPunishDO.getCompanyId());
            driverPunishDO.setCompanyName(companyInfo.getCompanyNameAlias());
        }
        return driverPunishDOPageResult;
    }

}