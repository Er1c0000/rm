package top.rangming.nrv.module.nrv.admin.service.adl.driver;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.adl.driver.AdlDriverMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 驾驶员信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class AdlDriverServiceImpl implements AdlDriverService {

    @Resource
    private AdlDriverMapper adlDriverMapper;

    @Override
    public Long createAdlDriver(AdlDriverSaveReqVO createReqVO) {
        // 插入
        AdlDriverDO adlDriver = BeanUtils.toBean(createReqVO, AdlDriverDO.class);
        adlDriverMapper.insert(adlDriver);
        // 返回
        return adlDriver.getId();
    }

    @Override
    public void updateAdlDriver(AdlDriverSaveReqVO updateReqVO) {
        // 校验存在
        validateAdlDriverExists(updateReqVO.getId());
        // 更新
        AdlDriverDO updateObj = BeanUtils.toBean(updateReqVO, AdlDriverDO.class);
        adlDriverMapper.updateById(updateObj);
    }

    @Override
    public void deleteAdlDriver(Long id) {
        // 校验存在
        validateAdlDriverExists(id);
        // 删除
        adlDriverMapper.deleteById(id);
    }

    private void validateAdlDriverExists(Long id) {
        if (adlDriverMapper.selectById(id) == null) {
            throw exception(ADL_DRIVER_NOT_EXISTS);
        }
    }

    @Override
    public AdlDriverDO getAdlDriver(Long id) {
        return adlDriverMapper.selectById(id);
    }

    @Override
    public PageResult<AdlDriverDO> getAdlDriverPage(AdlDriverPageReqVO pageReqVO) {
        return adlDriverMapper.selectPage(pageReqVO);
    }

    @Override
    public Set<String> getLicenseNoListByStatus(int status) {
        List<AdlDriverDO> adlDriverDOS = adlDriverMapper.selectList(
                new LambdaQueryWrapper<AdlDriverDO>().eq(AdlDriverDO::getStatus, status));
        if(CollUtil.isEmpty(adlDriverDOS))
            return Collections.emptySet();
        Set<String> licenseNos = adlDriverDOS.stream().map(AdlDriverDO::getLicenseNo).collect(Collectors.toSet());
        return licenseNos;
    }

    @Override
    public AdlDriverDO getAdlDriverByLicenseNo(String licenseNo) {
        return adlDriverMapper.selectOne(
                new LambdaQueryWrapper<AdlDriverDO>()
                        .eq(AdlDriverDO::getLicenseNo, licenseNo)
        );
    }

    @Override
    public List<AdlDriverDO> getAdlDriversByLicenseNos(List<String> licenseNos) {
        if (CollUtil.isEmpty(licenseNos)) {
            return Collections.emptyList();
        }
        return adlDriverMapper.selectListByLicenseNos(licenseNos);
    }

    @Override
    public Map<String, Long> getDriverStats() {
        Long total = adlDriverMapper.selectTotalCount();
        Long added = adlDriverMapper.selectAddedCount();
        Long removed = adlDriverMapper.selectRemovedCount();

        Map<String, Long> result = new HashMap<>();
        result.put("total", total);
        result.put("added", added);
        result.put("removed", removed);
        return result;
    }

}