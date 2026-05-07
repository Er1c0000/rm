package top.rangming.nrv.module.nrv.admin.controller.admin.position.vo;

import lombok.Data;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

@Data
public class PositionVehicleTraceRespVO {

    private String vehicleNo;
    // 业务状态
    private Integer bizStatus;
    // 方向角
    private Integer direction;
    // 海拔高度
    private Integer elevation;
    // 里程数
    private Double mileage;
    // 速度
    private Integer speed;
    // 行政区域代码
    private Integer vehicleRegionCode;
    // 定位时间
    private Long positionTime;

    private GeoJsonPoint position;
}
