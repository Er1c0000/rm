package top.rangming.nrv.module.nrv.admin.service.stadCompany;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyOrderAllowMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadCompany.StadCompanyOrderAllowMonthMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 订单许可情况月报 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadCompanyOrderAllowMonthServiceImpl implements StadCompanyOrderAllowMonthService {

    @Resource
    private StadCompanyOrderAllowMonthMapper stadCompanyOrderAllowMonthMapper;

    @Override
    public Long createStadCompanyOrderAllowMonth(StadCompanyOrderAllowMonthSaveReqVO createReqVO) {
        // 插入
        StadCompanyOrderAllowMonthDO stadCompanyOrderAllowMonth = BeanUtils.toBean(createReqVO, StadCompanyOrderAllowMonthDO.class);
        stadCompanyOrderAllowMonthMapper.insert(stadCompanyOrderAllowMonth);
        // 返回
        return stadCompanyOrderAllowMonth.getId();
    }

    @Override
    public void updateStadCompanyOrderAllowMonth(StadCompanyOrderAllowMonthSaveReqVO updateReqVO) {
        // 校验存在
        validateStadCompanyOrderAllowMonthExists(updateReqVO.getId());
        // 更新
        StadCompanyOrderAllowMonthDO updateObj = BeanUtils.toBean(updateReqVO, StadCompanyOrderAllowMonthDO.class);
        stadCompanyOrderAllowMonthMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadCompanyOrderAllowMonth(Long id) {
        // 校验存在
        validateStadCompanyOrderAllowMonthExists(id);
        // 删除
        stadCompanyOrderAllowMonthMapper.deleteById(id);
    }

    private void validateStadCompanyOrderAllowMonthExists(Long id) {
        if (stadCompanyOrderAllowMonthMapper.selectById(id) == null) {
            throw exception(STAD_COMPANY_ORDER_ALLOW_MONTH_NOT_EXISTS);
        }
    }

    @Override
    public StadCompanyOrderAllowMonthDO getStadCompanyOrderAllowMonth(Long id) {
        return stadCompanyOrderAllowMonthMapper.selectById(id);
    }

    @Override
    public PageResult<StadCompanyOrderAllowMonthDO> getStadCompanyOrderAllowMonthPage(StadCompanyOrderAllowMonthPageReqVO pageReqVO) {
        return stadCompanyOrderAllowMonthMapper.selectPage(pageReqVO);
    }

}