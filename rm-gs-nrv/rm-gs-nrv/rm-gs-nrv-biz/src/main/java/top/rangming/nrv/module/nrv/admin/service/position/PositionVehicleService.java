package top.rangming.nrv.module.nrv.admin.service.position;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;

public interface PositionVehicleService {

    PositionVehicleDO getPositionByVehicleNo(String vehicleNo);

    PageResult<PositionVehicleDO> page(PositionVehicleReqVO reqVO);
}
