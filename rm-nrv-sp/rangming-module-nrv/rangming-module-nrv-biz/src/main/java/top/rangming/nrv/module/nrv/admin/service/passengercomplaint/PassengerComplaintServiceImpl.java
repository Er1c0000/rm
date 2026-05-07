package top.rangming.nrv.module.nrv.admin.service.passengercomplaint;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.framework.tenant.core.context.TenantContextHolder;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.DriverAppInfoRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.DriverInfoDetailRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperatePayDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderMatchDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.passengercomplaint.PassengerComplaintDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.order.OrderMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.order.OrderProgressMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.passengercomplaint.PassengerComplaintMapper;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;
import top.rangming.nrv.module.nrv.admin.service.info.DriverInfoService;
import top.rangming.nrv.module.nrv.admin.service.operate.OperatePayService;
import top.rangming.nrv.module.nrv.admin.service.order.OrderProgressService;


import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.PASSENGER_COMPLAINT_NOT_EXISTS;

/**
 * 乘客投诉信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class PassengerComplaintServiceImpl implements PassengerComplaintService {

    @Resource
    private PassengerComplaintMapper passengerComplaintMapper;
    @Resource
    private CompanyInfoService companyInfoService;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private DriverInfoService driverInfoService;

    @Override
    public Long createPassengerComplaint(PassengerComplaintSaveReqVO createReqVO) {
        // 插入
        PassengerComplaintDO passengerComplaint = BeanUtils.toBean(createReqVO, PassengerComplaintDO.class);
        passengerComplaintMapper.insert(passengerComplaint);
        // 返回
        return passengerComplaint.getId();
    }

    @Override
    public void updatePassengerComplaint(PassengerComplaintSaveReqVO updateReqVO) {
        // 校验存在
        validatePassengerComplaintExists(updateReqVO.getId());
        // 更新
        PassengerComplaintDO updateObj = BeanUtils.toBean(updateReqVO, PassengerComplaintDO.class);
        passengerComplaintMapper.updateById(updateObj);
    }

    @Override
    public void deletePassengerComplaint(Long id) {
        // 校验存在
        validatePassengerComplaintExists(id);
        // 删除
        passengerComplaintMapper.deleteById(id);
    }

    private void validatePassengerComplaintExists(Long id) {
        if (passengerComplaintMapper.selectById(id) == null) {
            throw exception(PASSENGER_COMPLAINT_NOT_EXISTS);
        }
    }

    @Override
    public PassengerComplaintDO getPassengerComplaint(Long id) {
        PassengerComplaintDO passengerComplaint = passengerComplaintMapper.selectById(id);
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(passengerComplaint.getCompanyId());
        OrderMatchDO orderMatch = orderMapper.selectMatchByOrderId(passengerComplaint.getOrderId());
        DriverInfoDetailRespVO driverDetail = driverInfoService.getDriverDetail(orderMatch.getCompanyId(), orderMatch.getLicenseId());
        passengerComplaint.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
        passengerComplaint.setDriverName(driverDetail.getDriverName());
        passengerComplaint.setOnArea(orderMatch.getAddress());
        passengerComplaint.setDriverPhone(orderMatch.getDriverPhone());
        passengerComplaint.setVehicleNo(orderMatch.getVehicleNo());
        passengerComplaint.setLicenseId(orderMatch.getLicenseId());
        return passengerComplaint;
    }

    @Override
    public PageResult<PassengerComplaintDO> getPassengerComplaintPage(PassengerComplaintPageReqVO pageReqVO) {
        PageResult<PassengerComplaintDO> passengerComplaintDOPageResult = passengerComplaintMapper.selectPage(pageReqVO);
        List<PassengerComplaintDO> list = passengerComplaintDOPageResult.getList();
        for(PassengerComplaintDO passengerComplaint : list) {
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(passengerComplaint.getCompanyId());
            OrderMatchDO orderMatch = orderMapper.selectMatchByOrderId(passengerComplaint.getOrderId());
            DriverInfoDetailRespVO driverDetail = driverInfoService.getDriverDetail(orderMatch.getCompanyId(), orderMatch.getLicenseId());
            passengerComplaint.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            passengerComplaint.setDriverName(driverDetail.getDriverName());
            passengerComplaint.setOnArea(orderMatch.getAddress());
            passengerComplaint.setDriverPhone(orderMatch.getDriverPhone());
            passengerComplaint.setVehicleNo(orderMatch.getVehicleNo());
            passengerComplaint.setLicenseId(orderMatch.getLicenseId());
        }
        return passengerComplaintDOPageResult;
    }

}