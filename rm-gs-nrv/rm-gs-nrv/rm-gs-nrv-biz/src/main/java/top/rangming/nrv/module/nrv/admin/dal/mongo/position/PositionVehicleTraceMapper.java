package top.rangming.nrv.module.nrv.admin.dal.mongo.position;

import org.springframework.stereotype.Repository;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleTraceDO;
import top.rangming.nrv.module.nrv.admin.dal.mongo.MongoBaseMapper;

@Repository
public class PositionVehicleTraceMapper extends MongoBaseMapper<PositionVehicleTraceDO> {
    @Override
    protected String getCollection() {
        return "PositionVehicleTrace";
    }

}
