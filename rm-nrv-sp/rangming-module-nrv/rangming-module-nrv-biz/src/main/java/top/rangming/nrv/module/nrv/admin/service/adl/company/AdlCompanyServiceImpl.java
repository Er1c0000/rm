package top.rangming.nrv.module.nrv.admin.service.adl.company;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.company.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.company.AdlCompanyDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.adl.company.AdlCompanyMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 企业信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class AdlCompanyServiceImpl implements AdlCompanyService {

    @Resource
    private AdlCompanyMapper adlCompanyMapper;

    @Override
    public Long createAdlCompany(AdlCompanySaveReqVO createReqVO) {
        // 插入
        AdlCompanyDO adlCompany = BeanUtils.toBean(createReqVO, AdlCompanyDO.class);
        adlCompanyMapper.insert(adlCompany);
        // 返回
        return adlCompany.getId();
    }

    @Override
    public void updateAdlCompany(AdlCompanySaveReqVO updateReqVO) {
        // 校验存在
        validateAdlCompanyExists(updateReqVO.getId());
        // 更新
        AdlCompanyDO updateObj = BeanUtils.toBean(updateReqVO, AdlCompanyDO.class);
        adlCompanyMapper.updateById(updateObj);
    }

    @Override
    public void deleteAdlCompany(Long id) {
        // 校验存在
        validateAdlCompanyExists(id);
        // 删除
        adlCompanyMapper.deleteById(id);
    }

    private void validateAdlCompanyExists(Long id) {
        if (adlCompanyMapper.selectById(id) == null) {
            throw exception(ADL_COMPANY_NOT_EXISTS);
        }
    }

    @Override
    public AdlCompanyDO getAdlCompany(Long id) {
        return adlCompanyMapper.selectById(id);
    }

    @Override
    public AdlCompanyDO getAdlCompanyByCompanyName(String companyName) {
        return adlCompanyMapper.selectOne("name", companyName);
    }

    @Override
    public PageResult<AdlCompanyDO> getAdlCompanyPage(AdlCompanyPageReqVO pageReqVO) {
        return adlCompanyMapper.selectPage(pageReqVO);
    }

    @Override
    public Map<String, Long> getCompanyStats() {
        Long total = adlCompanyMapper.selectTotalCount();
        Long added = adlCompanyMapper.selectAddedCount();
        Long removed = adlCompanyMapper.selectRemovedCount();

        Map<String, Long> result = new HashMap<>();
        result.put("total", total);
        result.put("added", added);
        result.put("removed", removed);
        return result;
    }

}