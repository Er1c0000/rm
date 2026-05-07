package top.rangming.nrv.module.nrv.admin.service.stadAdl;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlCompanyVehicleDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadAdl.StadAdlCompanyVehicleMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;


/**
 * 平台许可车辆数汇总 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadAdlCompanyVehicleServiceImpl implements StadAdlCompanyVehicleService {

    @Resource
    private StadAdlCompanyVehicleMapper stadAdlCompanyVehicleMapper;

    @Override
    public Integer createStadAdlCompanyVehicle(StadAdlCompanyVehicleSaveReqVO createReqVO) {
        // 插入
        StadAdlCompanyVehicleDO stadAdlCompanyVehicle = BeanUtils.toBean(createReqVO, StadAdlCompanyVehicleDO.class);
        stadAdlCompanyVehicleMapper.insert(stadAdlCompanyVehicle);
        // 返回
        return stadAdlCompanyVehicle.getId();
    }

    @Override
    public void updateStadAdlCompanyVehicle(StadAdlCompanyVehicleSaveReqVO updateReqVO) {
        // 校验存在
        validateStadAdlCompanyVehicleExists(updateReqVO.getId());
        // 更新
        StadAdlCompanyVehicleDO updateObj = BeanUtils.toBean(updateReqVO, StadAdlCompanyVehicleDO.class);
        stadAdlCompanyVehicleMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadAdlCompanyVehicle(Integer id) {
        // 校验存在
        validateStadAdlCompanyVehicleExists(id);
        // 删除
        stadAdlCompanyVehicleMapper.deleteById(id);
    }

    private void validateStadAdlCompanyVehicleExists(Integer id) {
        if (stadAdlCompanyVehicleMapper.selectById(id) == null) {
            throw exception(STAD_ADL_COMPANY_VEHICLE_NOT_EXISTS);
        }
    }

    @Override
    public StadAdlCompanyVehicleDO getStadAdlCompanyVehicle(Integer id) {
        return stadAdlCompanyVehicleMapper.selectById(id);
    }

    @Override
    public PageResult<StadAdlCompanyVehicleDO> getStadAdlCompanyVehiclePage(StadAdlCompanyVehiclePageReqVO pageReqVO) {
        return stadAdlCompanyVehicleMapper.selectPage(pageReqVO);
    }

}