package top.rangming.nrv.module.nrv.admin.service.info;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverAppInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverEducateInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverStatInfoDO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverInfoDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.info.DriverInfoMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 网约车驾驶员基本信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class DriverInfoServiceImpl implements DriverInfoService {

    @Resource
    private DriverInfoMapper driverInfoMapper;
    @Resource
    private CompanyInfoService companyInfoService;

    @Override
    public Long createDriverInfo(DriverInfoSaveReqVO createReqVO) {
        // 插入
        DriverInfoDO driverInfo = BeanUtils.toBean(createReqVO, DriverInfoDO.class);
        driverInfoMapper.insert(driverInfo);
        // 返回
        return driverInfo.getId();
    }

    @Override
    public void updateDriverInfo(DriverInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateDriverInfoExists(updateReqVO.getId());
        // 更新
        DriverInfoDO updateObj = BeanUtils.toBean(updateReqVO, DriverInfoDO.class);
        driverInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteDriverInfo(Long id) {
        // 校验存在
        validateDriverInfoExists(id);
        // 删除
        driverInfoMapper.deleteById(id);
    }

    private void validateDriverInfoExists(Long id) {
        if (driverInfoMapper.selectById(id) == null) {
            throw exception(DRIVER_INFO_NOT_EXISTS);
        }
    }

    @Override
    public DriverInfoDO getDriverInfo(Long id) {
        DriverInfoDO driverInfoDO = driverInfoMapper.selectById(id);
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(driverInfoDO.getCompanyId());
        return driverInfoDO.setCompanyName(companyInfo.getCompanyName());
    }

    @Override
    public PageResult<DriverInfoDO> getDriverInfoPage(DriverInfoPageReqVO pageReqVO) {
        if(!StrUtil.isEmpty(pageReqVO.getCompanyName())){
            List<CompanyInfoDO> companyInfos = companyInfoService.getCompanyInfoByCompanyName(pageReqVO.getCompanyName());
            List<String> companyIds = companyInfos.stream().map(CompanyInfoDO::getCompanyId).collect(Collectors.toList());
            pageReqVO.setCompanyIds(companyIds);
        }

    // 1. 分页查询驾驶员
        PageResult<DriverInfoDO> driverInfoDOPageResult = driverInfoMapper.selectPage(pageReqVO);
        List<DriverInfoDO> driverList = driverInfoDOPageResult.getList();

    // 2. 收集 companyId
        List<String> companyIds = driverList.stream()
                .map(DriverInfoDO::getCompanyId)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
    // 3. 查询公司信息
        List<CompanyInfoDO> companyInfoList = companyInfoService.getCompanyInfoList(companyIds);

    // 4. 建立 companyId -> companyName 映射
        Map<String, String> companyMap = companyInfoList.stream()
                    .collect(Collectors.toMap(CompanyInfoDO::getCompanyId, CompanyInfoDO::getCompanyNameAlias));

    // 5. 给 DriverInfoDO 填充 companyName
        driverList.forEach(driver -> driver.setCompanyName(companyMap.get(driver.getCompanyId())));
        return driverInfoDOPageResult;
    }

    @Override
    public DriverInfoDetailRespVO getDriverDetail(String companyId, String licenseId) {
        if(StrUtil.isEmpty(companyId) || StrUtil.isEmpty(licenseId)) {
            return null;
        }
        DriverInfoDO driverInfoDO = driverInfoMapper.selectOne(new LambdaQueryWrapper<DriverInfoDO>()
                .eq(DriverInfoDO::getCompanyId, companyId)
                .eq(DriverInfoDO::getLicenseId, licenseId));
        if(driverInfoDO == null)
            return null;
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
        if(companyInfo != null) {
            driverInfoDO.setCompanyName(companyInfo.getCompanyName());
            driverInfoDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
        }
        return BeanUtils.toBean(driverInfoDO, DriverInfoDetailRespVO.class);
    }

    @Override
    public DriverAppInfoRespVO getDriverAppInfo(String companyId, String licenseId) {
        DriverAppInfoDO driverAppInfo = driverInfoMapper.getDriverAppInfo(companyId, licenseId);
        if(driverAppInfo == null) {
            return null;
        }
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
        driverAppInfo.setCompanyName(companyInfo.getCompanyName());
        driverAppInfo.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
        return BeanUtils.toBean(driverAppInfo, DriverAppInfoRespVO.class);
    }

    @Override
    public List<DriverEducateInfoRespVO> getDriverEducateInfo(String companyId, String licenseId) {
        List<DriverEducateInfoDO> driverEducateInfo = driverInfoMapper.getDriverEducateInfo(companyId, licenseId);
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
        driverEducateInfo.forEach(driverEducateInfoDO -> driverEducateInfoDO.setCompanyName(companyInfo.getCompanyName()));
        return BeanUtils.toBean(driverEducateInfo, DriverEducateInfoRespVO.class);
    }

    @Override
    public List<DriverStatInfoRespVO> getDriverStatInfo(String companyId, String licenseId) {
        List<DriverStatInfoDO> driverStatInfoDOS = driverInfoMapper.getDriverStatInfo(companyId, licenseId);
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
        driverStatInfoDOS.forEach(driverStatInfoDO -> driverStatInfoDO.setCompanyName(companyInfo.getCompanyName()));
        return BeanUtils.toBean(driverStatInfoDOS, DriverStatInfoRespVO.class);
    }

    @Override
    public List<DriverInfoDetailRespVO> batchGetDriverDetails(List<String> companyIds, List<String> licenseIds) {
        if (CollUtil.isEmpty(companyIds) || CollUtil.isEmpty(licenseIds)) {
            return Collections.emptyList();
        }
        List<DriverInfoDO> drivers = driverInfoMapper.selectList(
                new LambdaQueryWrapper<DriverInfoDO>()
                        .in(DriverInfoDO::getCompanyId, companyIds)
                        .in(DriverInfoDO::getLicenseId, licenseIds)
        );
        return BeanUtils.toBean(drivers, DriverInfoDetailRespVO.class);
    }

}