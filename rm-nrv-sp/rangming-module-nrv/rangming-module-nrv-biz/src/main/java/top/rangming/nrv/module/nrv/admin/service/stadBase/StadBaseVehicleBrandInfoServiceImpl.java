package top.rangming.nrv.module.nrv.admin.service.stadBase;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadBase.StadBaseVehicleBrandInfoDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stad.StadBaseVehicleBrandInfoMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 平台车辆品牌统计分析月 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadBaseVehicleBrandInfoServiceImpl implements StadBaseVehicleBrandInfoService {

    @Resource
    private StadBaseVehicleBrandInfoMapper stadBaseVehicleBrandInfoMapper;

    @Override
    public Integer createStadBaseVehicleBrandInfo(StadBaseVehicleBrandInfoSaveReqVO createReqVO) {
        // 插入
        StadBaseVehicleBrandInfoDO stadBaseVehicleBrandInfo = BeanUtils.toBean(createReqVO, StadBaseVehicleBrandInfoDO.class);
        stadBaseVehicleBrandInfoMapper.insert(stadBaseVehicleBrandInfo);
        // 返回
        return stadBaseVehicleBrandInfo.getId();
    }

    @Override
    public void updateStadBaseVehicleBrandInfo(StadBaseVehicleBrandInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateStadBaseVehicleBrandInfoExists(updateReqVO.getId());
        // 更新
        StadBaseVehicleBrandInfoDO updateObj = BeanUtils.toBean(updateReqVO, StadBaseVehicleBrandInfoDO.class);
        stadBaseVehicleBrandInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadBaseVehicleBrandInfo(Integer id) {
        // 校验存在
        validateStadBaseVehicleBrandInfoExists(id);
        // 删除
        stadBaseVehicleBrandInfoMapper.deleteById(id);
    }

    private void validateStadBaseVehicleBrandInfoExists(Integer id) {
        if (stadBaseVehicleBrandInfoMapper.selectById(id) == null) {
            throw exception(STAD_BASE_VEHICLE_BRAND_INFO_NOT_EXISTS);
        }
    }

    @Override
    public StadBaseVehicleBrandInfoDO getStadBaseVehicleBrandInfo(Integer id) {
        return stadBaseVehicleBrandInfoMapper.selectById(id);
    }

    @Override
    public PageResult<StadBaseVehicleBrandInfoDO> getStadBaseVehicleBrandInfoPage(StadBaseVehicleBrandInfoPageReqVO pageReqVO) {
        return stadBaseVehicleBrandInfoMapper.selectPage(pageReqVO);
    }

}