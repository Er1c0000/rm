package top.rangming.nrv.module.nrv.admin.service.evaluate;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.evaluate.PassengerDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.evaluate.PassengerMapper;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;


import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.PASSENGER_NOT_EXISTS;

/**
 * 乘客评价信息 Service 实现类
 *
 * @author rena
 */
@Service
@Validated
public class PassengerServiceImpl implements PassengerService {

    @Resource
    private PassengerMapper passengerMapper;
    @Resource
    private CompanyInfoService companyInfoService;

    @Override
    public Long createPassenger(PassengerSaveReqVO createReqVO) {
        // 插入
        PassengerDO passenger = BeanUtils.toBean(createReqVO, PassengerDO.class);
        passengerMapper.insert(passenger);
        // 返回
        return passenger.getId();
    }

    @Override
    public void updatePassenger(PassengerSaveReqVO updateReqVO) {
        // 校验存在
        validatePassengerExists(updateReqVO.getId());
        // 更新
        PassengerDO updateObj = BeanUtils.toBean(updateReqVO, PassengerDO.class);
        passengerMapper.updateById(updateObj);
    }

    @Override
    public void deletePassenger(Long id) {
        // 校验存在
        validatePassengerExists(id);
        // 删除
        passengerMapper.deleteById(id);
    }

    private void validatePassengerExists(Long id) {
        if (passengerMapper.selectById(id) == null) {
            throw exception(PASSENGER_NOT_EXISTS);
        }
    }

    @Override
    public PassengerDO getPassenger(Long id) {
        return passengerMapper.selectById(id);
    }

    @Override
    public PageResult<PassengerDO> getPassengerPage(PassengerPageReqVO pageReqVO) {
        PageResult<PassengerDO> passengerDOPageResult = passengerMapper.selectPage(pageReqVO);
        List<PassengerDO> list = passengerDOPageResult.getList();
        for (PassengerDO passengerDO : list) {
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(passengerDO.getCompanyId());
            passengerDO.setCompanyName(companyInfo.getCompanyNameAlias());
        }
        return passengerDOPageResult;
    }

}