package top.rangming.nrv.module.nrv.admin.controller.admin.position.vo;

import lombok.Data;
import top.rangming.nrv.framework.common.pojo.PageParam;

import java.time.LocalDateTime;

@Data
public class PositionVehicleTraceReqVO extends PageParam {

    private String companyId;

    private String vehicleNo;

    private String carType;

    private String startTime;

    private String endTime;

}
