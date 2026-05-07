package top.rangming.nrv.module.nrv.admin.dal.mongo.position;

import org.springframework.stereotype.Repository;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.position.vo.PositionVehicleReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.mongo.MongoBaseMapper;

import java.util.List;

@Repository
public class PositionVehicleMapper extends MongoBaseMapper<PositionVehicleDO> {
    @Override
    protected String getCollection() {
        return "positionVehicle";
    }

}
