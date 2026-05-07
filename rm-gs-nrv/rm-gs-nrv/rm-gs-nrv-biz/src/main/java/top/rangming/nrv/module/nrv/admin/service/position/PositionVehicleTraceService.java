package top.rangming.nrv.module.nrv.admin.service.position;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleTraceReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleTraceDO;

import java.util.List;

public interface PositionVehicleTraceService {

    List<PositionVehicleTraceDO> getTraceByVehicleNo(PositionVehicleTraceReqVO reqVO);
}
