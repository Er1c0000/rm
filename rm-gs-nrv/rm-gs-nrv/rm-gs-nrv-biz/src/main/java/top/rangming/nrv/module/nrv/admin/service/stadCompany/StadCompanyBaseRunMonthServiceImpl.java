package top.rangming.nrv.module.nrv.admin.service.stadCompany;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyBaseRunMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadCompany.StadCompanyBaseRunMonthMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 平台基本运行情况月 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadCompanyBaseRunMonthServiceImpl implements StadCompanyBaseRunMonthService {

    @Resource
    private StadCompanyBaseRunMonthMapper stadCompanyBaseRunMonthMapper;

    @Override
    public Long createStadCompanyBaseRunMonth(StadCompanyBaseRunMonthSaveReqVO createReqVO) {
        // 插入
        StadCompanyBaseRunMonthDO stadCompanyBaseRunMonth = BeanUtils.toBean(createReqVO, StadCompanyBaseRunMonthDO.class);
        stadCompanyBaseRunMonthMapper.insert(stadCompanyBaseRunMonth);
        // 返回
        return stadCompanyBaseRunMonth.getId();
    }

    @Override
    public void updateStadCompanyBaseRunMonth(StadCompanyBaseRunMonthSaveReqVO updateReqVO) {
        // 校验存在
        validateStadCompanyBaseRunMonthExists(updateReqVO.getId());
        // 更新
        StadCompanyBaseRunMonthDO updateObj = BeanUtils.toBean(updateReqVO, StadCompanyBaseRunMonthDO.class);
        stadCompanyBaseRunMonthMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadCompanyBaseRunMonth(Long id) {
        // 校验存在
        validateStadCompanyBaseRunMonthExists(id);
        // 删除
        stadCompanyBaseRunMonthMapper.deleteById(id);
    }

    private void validateStadCompanyBaseRunMonthExists(Long id) {
        if (stadCompanyBaseRunMonthMapper.selectById(id) == null) {
            throw exception(STAD_COMPANY_BASE_RUN_MONTH_NOT_EXISTS);
        }
    }

    @Override
    public StadCompanyBaseRunMonthDO getStadCompanyBaseRunMonth(Long id) {
        return stadCompanyBaseRunMonthMapper.selectById(id);
    }

    @Override
    public PageResult<StadCompanyBaseRunMonthDO> getStadCompanyBaseRunMonthPage(StadCompanyBaseRunMonthPageReqVO pageReqVO) {
        return stadCompanyBaseRunMonthMapper.selectPage(pageReqVO);
    }

}