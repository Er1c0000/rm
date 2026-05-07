package top.rangming.nrv.module.nrv.admin.service.drivercredit;

import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.drivercredit.DriverDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.drivercredit.DriverMapper;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;


import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.DRIVER_NOT_EXISTS;

/**
 * 驾驶员信誉信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class DriverServiceImpl implements DriverService {

    @Resource
    private DriverMapper driverMapper;
    @Resource
    private CompanyInfoService companyInfoService;

    @Override
    public Long createDriver(DriverSaveReqVO createReqVO) {
        // 插入
        DriverDO driver = BeanUtils.toBean(createReqVO, DriverDO.class);
        driverMapper.insert(driver);
        // 返回
        return driver.getId();
    }

    @Override
    public void updateDriver(DriverSaveReqVO updateReqVO) {
        // 校验存在
        validateDriverExists(updateReqVO.getId());
        // 更新
        DriverDO updateObj = BeanUtils.toBean(updateReqVO, DriverDO.class);
        driverMapper.updateById(updateObj);
    }

    @Override
    public void deleteDriver(Long id) {
        // 校验存在
        validateDriverExists(id);
        // 删除
        driverMapper.deleteById(id);
    }

    private void validateDriverExists(Long id) {
        if (driverMapper.selectById(id) == null) {
            throw exception(DRIVER_NOT_EXISTS);
        }
    }

    @Override
    public DriverDO getDriver(Long id) {
        DriverDO driverDO = driverMapper.selectById(id);
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(driverDO.getCompanyId());
        driverDO.setCompanyName(companyInfo.getCompanyNameAlias());
        return driverDO;
    }

    @Override
    public PageResult<DriverDO> getDriverPage(DriverPageReqVO pageReqVO) {
        if(!StrUtil.isEmpty(pageReqVO.getCompanyName())){
            List<CompanyInfoDO> companyInfo = companyInfoService.getCompanyInfoByCompanyName(pageReqVO.getCompanyName());
            pageReqVO.setCompanyIds(companyInfo.stream().map(CompanyInfoDO::getCompanyId).collect(Collectors.toList()));
        }

        PageResult<DriverDO> driverDOPageResult = driverMapper.selectPage(pageReqVO);
        List<DriverDO> list = driverDOPageResult.getList();

        for(DriverDO driverDO : list) {
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(driverDO.getCompanyId());
            driverDO.setCompanyName(companyInfo.getCompanyNameAlias());
        }
        return driverDOPageResult;
    }

}