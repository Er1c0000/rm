package top.rangming.nrv.module.nrv.admin.service.contrast;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareResultDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.CompanyCompareResultMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.info.CompanyInfoMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 公司信息比对结果 Service 实现类
 *
 * @author 让明开发
 */
@Service
@Validated
public class CompanyCompareResultServiceImpl implements CompanyCompareResultService {

    @Resource
    private CompanyCompareResultMapper companyCompareResultMapper;
    @Resource
    private CompanyInfoMapper companyInfoMapper;

    @Override
    public Long createCompanyCompareResult(CompanyCompareResultSaveReqVO createReqVO) {
        // 插入
        CompanyCompareResultDO companyCompareResult = BeanUtils.toBean(createReqVO, CompanyCompareResultDO.class);
        companyCompareResultMapper.insert(companyCompareResult);
        // 返回
        return companyCompareResult.getId();
    }

    @Override
    public void updateCompanyCompareResult(CompanyCompareResultSaveReqVO updateReqVO) {
        // 校验存在
        validateCompanyCompareResultExists(updateReqVO.getId());
        // 更新
        CompanyCompareResultDO updateObj = BeanUtils.toBean(updateReqVO, CompanyCompareResultDO.class);
        companyCompareResultMapper.updateById(updateObj);
    }

    @Override
    public void deleteCompanyCompareResult(Long id) {
        // 校验存在
        validateCompanyCompareResultExists(id);
        // 删除
        companyCompareResultMapper.deleteById(id);
    }

    private void validateCompanyCompareResultExists(Long id) {
        if (companyCompareResultMapper.selectById(id) == null) {
            throw exception(COMPANY_COMPARE_RESULT_NOT_EXISTS);
        }
    }

    @Override
    public CompanyCompareResultDO getCompanyCompareResult(Long id) {
        return companyCompareResultMapper.selectById(id);
    }

    @Override
    public CompanyCompareResultDO getCompanyCompareResultById(String companyId) {
        // 只返回最新的一条
        return companyCompareResultMapper.selectOne(
                new QueryWrapper<CompanyCompareResultDO>()
                        .eq("company_id", companyId)
                        .orderByDesc("update_time")
                        .last("LIMIT 1"));
    }

    @Override
    public PageResult<CompanyCompareResultDO> getCompanyCompareResultPage(CompanyCompareResultPageReqVO pageReqVO) {
        PageResult<CompanyCompareResultDO> page = companyCompareResultMapper.selectPage(pageReqVO);
        // 关联查询,逐个根据page中数据的companyId查询公司名称
        page.getList().forEach(item -> {
            if (item.getCompanyId() != null) {
                item.setCompanyName(companyInfoMapper.getCompanyNameByCompanyId(item.getCompanyId()));
            }
        });
        return page;
    }

    @Override
    public Long createOrUpdateResult(CompanyCompareResultSaveReqVO createReqVO) {
        CompanyCompareResultDO companyCompareResult = BeanUtils.toBean(createReqVO, CompanyCompareResultDO.class);
        companyCompareResultMapper.insertOrUpdate(companyCompareResult);
        return companyCompareResult.getId();
    }

}