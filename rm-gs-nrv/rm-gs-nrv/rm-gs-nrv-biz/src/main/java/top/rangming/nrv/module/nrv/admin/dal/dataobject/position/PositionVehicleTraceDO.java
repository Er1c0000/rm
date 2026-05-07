package top.rangming.nrv.module.nrv.admin.dal.dataobject.position;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexType;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "PositionVehicleTrace")
public class PositionVehicleTraceDO {

    @Id
    private String _id;          // MongoDB 主键

    private String _class;       // MongoDB 内部类信息

    private Integer bizStatus;   // 业务状态
    private String companyId;    // 公司ID
    private Integer direction;   // 方向
    private Integer elevation;   // 海拔
    private Integer encrypt;     // 加密标识
    private Double mileage;      // 里程
    private String orderId;      // 订单ID
    private Long positionTime;   // 定位时间
    private Integer speed;       // 速度
    private Integer vehStatus;   // 车辆状态
    private Integer vehicleRegionCode; // 车辆区域编码
    private Integer warnStatus;  // 报警状态
    private Long latitude;       // 纬度（注意：这里是 Long，不是 Double）
    private String vehicleNo;    // 车牌号
    private Long longitude;      // 经度（注意：这里是 Long，不是 Double）
}