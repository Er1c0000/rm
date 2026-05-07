package top.rangming.nrv.module.nrv.admin.service.contrast;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareUsccDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.CompanyCompareUsccMapper;

import javax.annotation.Resource;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.COMPANY_COMPARE_USCC_NOT_EXISTS;

/**
 * 公司信息有无统计 Service 实现类
 *
 * @author 让明开发
 */
@Service
@Validated
public class CompanyCompareUsccServiceImpl implements CompanyCompareUsccService {

    @Resource
    private CompanyCompareUsccMapper companyCompareUsccMapper;

    @Override
    public Long createCompanyCompareUscc(CompanyCompareUsccSaveReqVO createReqVO) {
        // 插入
        CompanyCompareUsccDO companyCompareUscc = BeanUtils.toBean(createReqVO, CompanyCompareUsccDO.class);
        companyCompareUsccMapper.insert(companyCompareUscc);
        // 返回
        return companyCompareUscc.getId();
    }

    @Override
    public void updateCompanyCompareUscc(CompanyCompareUsccSaveReqVO updateReqVO) {
        // 校验存在
        validateCompanyCompareUsccExists(updateReqVO.getId());
        // 更新
        CompanyCompareUsccDO updateObj = BeanUtils.toBean(updateReqVO, CompanyCompareUsccDO.class);
        companyCompareUsccMapper.updateById(updateObj);
    }

    @Override
    public void deleteCompanyCompareUscc(Long id) {
        // 校验存在
        validateCompanyCompareUsccExists(id);
        // 删除
        companyCompareUsccMapper.deleteById(id);
    }

    private void validateCompanyCompareUsccExists(Long id) {
        if (companyCompareUsccMapper.selectById(id) == null) {
            throw exception(COMPANY_COMPARE_USCC_NOT_EXISTS);
        }
    }

    @Override
    public CompanyCompareUsccDO getCompanyCompareUscc(Long id) {
        return companyCompareUsccMapper.selectById(id);
    }

    // 定义时间格式化器（线程安全，可全局复用）
    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                    .withZone(ZoneId.of("GMT+8")); // 强制使用北京时间，避免时区问题

    @Override
    public PageResult<CompanyCompareUsccDO> getCompanyCompareUsccPage(CompanyCompareUsccPageReqVO pageReqVO) {
        // 1. 查询分页数据
        PageResult<CompanyCompareUsccDO> result = companyCompareUsccMapper.selectPage(pageReqVO);

        // 2. 遍历列表，转换updateTime为字符串并赋值给updateTimeStr
        List<CompanyCompareUsccDO> dataList = result.getList();
        if (dataList != null && !dataList.isEmpty()) {
            for (CompanyCompareUsccDO item : dataList) {
                LocalDateTime updateTime = item.getUpdateTime();
                if (updateTime != null) {
                    // 直接格式化LocalDateTime为指定字符串格式
                    String formattedTime = DATE_TIME_FORMATTER.format(updateTime);
                    item.setUpdateTimeStr(formattedTime);
                } else {
                    // 若updateTime为null，可设置空字符串或默认值
                    item.setUpdateTimeStr("");
                }
            }
        }

        return result;
    }

    @Override
    public void createOrUpdateRecord(CompanyCompareUsccSaveReqVO reqVO) {
        CompanyCompareUsccDO exist = companyCompareUsccMapper.selectByCompanyId(reqVO.getCompanyId());
        if (exist == null) {
            // 创建
            createCompanyCompareUscc(reqVO);
        } else {
            reqVO.setId(exist.getId());
            updateCompanyCompareUscc(reqVO);
        }
    }

}