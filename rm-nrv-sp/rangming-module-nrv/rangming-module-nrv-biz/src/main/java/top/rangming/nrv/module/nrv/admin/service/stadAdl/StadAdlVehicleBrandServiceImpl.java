package top.rangming.nrv.module.nrv.admin.service.stadAdl;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlVehicleBrandDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadAdl.StadAdlVehicleBrandMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 新增审批车辆品牌数量 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadAdlVehicleBrandServiceImpl implements StadAdlVehicleBrandService {

    @Resource
    private StadAdlVehicleBrandMapper stadAdlVehicleBrandMapper;

    @Override
    public Integer createStadAdlVehicleBrand(StadAdlVehicleBrandSaveReqVO createReqVO) {
        // 插入
        StadAdlVehicleBrandDO stadAdlVehicleBrand = BeanUtils.toBean(createReqVO, StadAdlVehicleBrandDO.class);
        stadAdlVehicleBrandMapper.insert(stadAdlVehicleBrand);
        // 返回
        return stadAdlVehicleBrand.getId();
    }

    @Override
    public void updateStadAdlVehicleBrand(StadAdlVehicleBrandSaveReqVO updateReqVO) {
        // 校验存在
        validateStadAdlVehicleBrandExists(updateReqVO.getId());
        // 更新
        StadAdlVehicleBrandDO updateObj = BeanUtils.toBean(updateReqVO, StadAdlVehicleBrandDO.class);
        stadAdlVehicleBrandMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadAdlVehicleBrand(Integer id) {
        // 校验存在
        validateStadAdlVehicleBrandExists(id);
        // 删除
        stadAdlVehicleBrandMapper.deleteById(id);
    }

    private void validateStadAdlVehicleBrandExists(Integer id) {
        if (stadAdlVehicleBrandMapper.selectById(id) == null) {
            throw exception(STAD_ADL_VEHICLE_BRAND_NOT_EXISTS);
        }
    }

    @Override
    public StadAdlVehicleBrandDO getStadAdlVehicleBrand(Integer id) {
        return stadAdlVehicleBrandMapper.selectById(id);
    }

    @Override
    public PageResult<StadAdlVehicleBrandDO> getStadAdlVehicleBrandPage(StadAdlVehicleBrandPageReqVO pageReqVO) {
        return stadAdlVehicleBrandMapper.selectPage(pageReqVO);
    }

}