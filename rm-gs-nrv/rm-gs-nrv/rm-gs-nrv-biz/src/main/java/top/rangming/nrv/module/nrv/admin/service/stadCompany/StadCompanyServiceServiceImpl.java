package top.rangming.nrv.module.nrv.admin.service.stadCompany;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyServiceDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadCompany.StadCompanyServiceMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 企业营运数据 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadCompanyServiceServiceImpl implements StadCompanyServiceService {

    @Resource
    private StadCompanyServiceMapper stadCompanyServiceMapper;

    @Override
    public Long createStadCompanyService(StadCompanyServiceSaveReqVO createReqVO) {
        // 插入
        StadCompanyServiceDO stadCompanyService = BeanUtils.toBean(createReqVO, StadCompanyServiceDO.class);
        stadCompanyServiceMapper.insert(stadCompanyService);
        // 返回
        return stadCompanyService.getId();
    }

    @Override
    public void updateStadCompanyService(StadCompanyServiceSaveReqVO updateReqVO) {
        // 校验存在
        validateStadCompanyServiceExists(updateReqVO.getId());
        // 更新
        StadCompanyServiceDO updateObj = BeanUtils.toBean(updateReqVO, StadCompanyServiceDO.class);
        stadCompanyServiceMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadCompanyService(Long id) {
        // 校验存在
        validateStadCompanyServiceExists(id);
        // 删除
        stadCompanyServiceMapper.deleteById(id);
    }

    private void validateStadCompanyServiceExists(Long id) {
        if (stadCompanyServiceMapper.selectById(id) == null) {
            throw exception(STAD_COMPANY_SERVICE_NOT_EXISTS);
        }
    }

    @Override
    public StadCompanyServiceDO getStadCompanyService(Long id) {
        return stadCompanyServiceMapper.selectById(id);
    }

    @Override
    public PageResult<StadCompanyServiceDO> getStadCompanyServicePage(StadCompanyServicePageReqVO pageReqVO) {
        return stadCompanyServiceMapper.selectPage(pageReqVO);
    }

}