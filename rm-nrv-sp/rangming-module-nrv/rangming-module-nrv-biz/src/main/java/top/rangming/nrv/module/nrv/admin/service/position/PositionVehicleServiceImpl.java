package top.rangming.nrv.module.nrv.admin.service.position;

import org.springframework.stereotype.Service;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.mongo.position.PositionVehicleMapper;

import javax.annotation.Resource;

@Service
public class PositionVehicleServiceImpl implements PositionVehicleService {

    @Resource
    private PositionVehicleMapper positionVehicleMapper;

    @Override
    public PositionVehicleDO getPositionByVehicleNo(String vehicleNo) {
        return positionVehicleMapper.getByPrimaryKey(vehicleNo);
    }

    @Override
    public PageResult<PositionVehicleDO> page(PositionVehicleReqVO reqVO) {
        PositionVehicleDO positionVehicleDO = BeanUtils.toBean(reqVO, PositionVehicleDO.class);
        return positionVehicleMapper.findPage(positionVehicleDO, reqVO.getPageNo(), reqVO.getPageSize(), null);
    }
}
