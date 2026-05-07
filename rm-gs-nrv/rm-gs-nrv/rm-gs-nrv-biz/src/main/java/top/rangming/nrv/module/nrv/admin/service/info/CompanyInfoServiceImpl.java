package top.rangming.nrv.module.nrv.admin.service.info;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import top.rangming.nrv.framework.common.util.string.StrUtils;
import top.rangming.nrv.framework.ip.core.utils.AreaUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.*;
import top.rangming.nrv.module.nrv.admin.dal.mysql.info.CompanyInfoMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 网约车平台公司信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class CompanyInfoServiceImpl implements CompanyInfoService {

    @Resource
    private CompanyInfoMapper companyInfoMapper;

    @Override
    public Long createCompanyInfo(CompanyInfoSaveReqVO createReqVO) {
        // 插入
        CompanyInfoDO companyInfo = BeanUtils.toBean(createReqVO, CompanyInfoDO.class);
        companyInfoMapper.insert(companyInfo);
        // 返回
        return companyInfo.getId();
    }

    @Override
    public void updateCompanyInfo(CompanyInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateCompanyInfoExists(updateReqVO.getId());
        // 更新
        CompanyInfoDO updateObj = BeanUtils.toBean(updateReqVO, CompanyInfoDO.class);
        companyInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteCompanyInfo(Long id) {
        // 校验存在
        validateCompanyInfoExists(id);
        // 删除
        companyInfoMapper.deleteById(id);
    }

    private void validateCompanyInfoExists(Long id) {
        if (companyInfoMapper.selectById(id) == null) {
            throw exception(COMPANY_INFO_NOT_EXISTS);
        }
    }

    @Override
    public CompanyInfoDO getCompanyInfo(Long id) {
        return companyInfoMapper.selectById(id);
    }

    @Override
    public List<CompanyInfoDO> getCompanyInfoList(List<String> ids) {
        if(CollectionUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return companyInfoMapper.selectList(new LambdaQueryWrapper<CompanyInfoDO>()
        .in(CompanyInfoDO::getCompanyId, ids));

    }

    @Override
    public PageResult<CompanyInfoDO> getCompanyInfoPage(CompanyInfoPageReqVO pageReqVO) {
        if(!StrUtil.isEmpty(pageReqVO.getRegionName())) {
            List<Integer> regionCodesByCityNameFuzzy = AreaUtils.getRegionCodesByCityNameFuzzy(pageReqVO.getRegionName());
            pageReqVO.setRegionCodes(regionCodesByCityNameFuzzy);
        }

        PageResult<CompanyInfoDO> companyInfoDOPageResult = companyInfoMapper.selectPage(pageReqVO);
        List<CompanyInfoDO> list = companyInfoDOPageResult.getList();
        for (CompanyInfoDO companyInfoDO : list) {
            companyInfoDO.setRegionName(AreaUtils.format(companyInfoDO.getAddress(), "-"));
        }
        return companyInfoDOPageResult;
    }

    @Override
    public CompanyInfoDO getCompanyInfo(String CompanyId) {
        return companyInfoMapper.selectOne(new LambdaQueryWrapper<CompanyInfoDO>()
            .eq(CompanyInfoDO::getCompanyId, CompanyId));
    }

    @Override
    public List<DetailFareVO> getCompanyFareDetail(String companyId) {
        List<DetailFareDO> detailInsuranceDOList = companyInfoMapper.selDF(companyId);
        return BeanUtils.toBean(detailInsuranceDOList, DetailFareVO.class);    }

    @Override
    public List<DetailPayVO> getCompanyPayDetail(String companyId) {
        List<DetailPayDO> detailInsuranceDOList=companyInfoMapper.selDPay(companyId);
        return BeanUtils.toBean(detailInsuranceDOList, DetailPayVO.class);    }

    @Override
    public List<DetailPermitVO> getCompanyPermitDetail(String companyId) {
        List<DetailPermitDO> detailInsuranceDOList=companyInfoMapper.selDPer(companyId);
        return BeanUtils.toBean(detailInsuranceDOList, DetailPermitVO.class);    }

    @Override
    public List<DetailServiceVO> getCompanyServiceDetail(String companyId) {
        List<DetailServiceDO> detailInsuranceDOList=companyInfoMapper.selDSer(companyId);
        return BeanUtils.toBean(detailInsuranceDOList, DetailServiceVO.class);    }

    @Override
    public DetailSimpleVO getCompanySimpleDetail(String companyId) {
        DetailSimpleDO detailInsuranceDOList=companyInfoMapper.selDSi(companyId);
        return BeanUtils.toBean(detailInsuranceDOList, DetailSimpleVO.class);    }

    @Override
    public DetailStatVO getCompanyStatDetail(String companyId) {
        DetailStatDO detailInsuranceDOList=companyInfoMapper.selDSt(companyId);
        return BeanUtils.toBean(detailInsuranceDOList, DetailStatVO.class);    }

    @Override
    public List<CompanyInfoDO> getCompanyInfoByCompanyName(String companyName) {
        List<CompanyInfoDO> companyInfoDOS = companyInfoMapper.selectList(new LambdaQueryWrapper<CompanyInfoDO>()
                .like(CompanyInfoDO::getCompanyNameAlias, companyName));
        if(CollectionUtil.isEmpty(companyInfoDOS)) {
            return Collections.emptyList();
        }
        return companyInfoDOS;
    }

    @Override
    public Map<String, String> getOperateCompany() {
        List<Map<String, String>> list = companyInfoMapper.getOperateCompany();

        Map<String, String> companyMap = list.stream()
                .collect(Collectors.toMap(
                        m -> m.get("companyId"),   // key = companyName
                        m -> m.get("companyName")      // value = companyId
                ));
        return companyMap;
    }

    @Override
    public List<CompanyInfoDO> batchGetCompanyInfo(List<String> companyIds) {
        if (CollUtil.isEmpty(companyIds)) {
            return Collections.emptyList();
        }
        return companyInfoMapper.selectList(new LambdaQueryWrapper<CompanyInfoDO>()
                .in(CompanyInfoDO::getCompanyId, companyIds));
    }
}