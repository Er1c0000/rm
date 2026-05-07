package top.rangming.nrv.module.nrv.admin.controller.admin.position.vo;

import lombok.Data;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import top.rangming.nrv.framework.common.pojo.PageParam;

@Data
public class PositionVehicleReqVO extends PageParam {

    private String companyId;

    private String vehicleNo;

    private String carType;

}
