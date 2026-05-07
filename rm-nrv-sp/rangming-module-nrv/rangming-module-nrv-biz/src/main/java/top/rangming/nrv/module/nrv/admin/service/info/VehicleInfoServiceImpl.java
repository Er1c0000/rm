package top.rangming.nrv.module.nrv.admin.service.info;

import cn.hutool.core.util.StrUtil;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.DetailBaseDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.DetailInsuranceDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.DetailMileDO;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.VehicleInfoDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.info.VehicleInfoMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 网约车车辆基本信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class VehicleInfoServiceImpl implements VehicleInfoService {

    @Resource
    private VehicleInfoMapper vehicleInfoMapper;
    @Resource
    private CompanyInfoService companyInfoService;

    @Override
    public Long createVehicleInfo(VehicleInfoSaveReqVO createReqVO) {
        // 插入
        VehicleInfoDO vehicleInfo = BeanUtils.toBean(createReqVO, VehicleInfoDO.class);
        vehicleInfoMapper.insert(vehicleInfo);
        // 返回
        return vehicleInfo.getId();
    }

    @Override
    public void updateVehicleInfo(VehicleInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateVehicleInfoExists(updateReqVO.getId());
        // 更新
        VehicleInfoDO updateObj = BeanUtils.toBean(updateReqVO, VehicleInfoDO.class);
        vehicleInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteVehicleInfo(Long id) {
        // 校验存在
        validateVehicleInfoExists(id);
        // 删除
        vehicleInfoMapper.deleteById(id);
    }

    private void validateVehicleInfoExists(Long id) {
        if (vehicleInfoMapper.selectById(id) == null) {
            throw exception(VEHICLE_INFO_NOT_EXISTS);
        }
    }

    @Override
    public VehicleInfoDO getVehicleInfo(Long id) {
        VehicleInfoDO vehicleInfo = vehicleInfoMapper.selectById(id);
        String companyId = vehicleInfo.getCompanyId();
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
        vehicleInfo.setCompanyName(companyInfo.getCompanyName());
        return vehicleInfo;
    }

    @Override
    public PageResult<VehicleInfoDO> getVehicleInfoPage(VehicleInfoPageReqVO pageReqVO) {
        if(!StrUtil.isEmpty(pageReqVO.getCompanyName())){
            List<CompanyInfoDO> companyInfos = companyInfoService.getCompanyInfoByCompanyName(pageReqVO.getCompanyName());
            List<String> companyIds = companyInfos.stream().map(CompanyInfoDO::getCompanyId).collect(Collectors.toList());
            pageReqVO.setCompanyIds(companyIds);
        }
        PageResult<VehicleInfoDO> pageResult = vehicleInfoMapper.selectPage(pageReqVO);
        for (VehicleInfoDO vehicleInfoDO : pageResult.getList()) {
            String companyId = vehicleInfoDO.getCompanyId();
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
            vehicleInfoDO.setCompanyName(companyInfo.getCompanyNameAlias());
        }
        return pageResult;
    }

    @Override
    public DetailBaseVO getDB(String id, String no) {
        if(StrUtil.isEmpty(id) || StrUtil.isEmpty(no)) {
            return null;
        }
        DetailBaseDO detailBaseDO = vehicleInfoMapper.selDB(id, no);
        if(detailBaseDO == null) {
            return null;
        }
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(id);
        if(companyInfo != null) {
            detailBaseDO.setCompanyName(companyInfo.getCompanyName());
            detailBaseDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
        }
        return BeanUtils.toBean(detailBaseDO, DetailBaseVO.class);
    }

    @Override
    public List<DetailInsuranceVO> getDI(String id, String no) {
        List<DetailInsuranceDO> detailInsuranceDOList=vehicleInfoMapper.selDI(id, no);
        return BeanUtils.toBean(detailInsuranceDOList, DetailInsuranceVO.class);
    }

    @Override
    public List<DetailMileVO> getDM(String id, String no) {
        List<DetailMileDO> detailMileDOList=vehicleInfoMapper.selDm(id, no);
        return BeanUtils.toBean(detailMileDOList, DetailMileVO.class);
    }

}