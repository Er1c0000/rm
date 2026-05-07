package top.rangming.nrv.module.nrv.admin.dal.dataobject.position;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexType;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "positionVehicle")
@Data
public class PositionVehicleDO {

    @Id
    private String vehicleNo;  // 对应 _id

    // 业务状态
    private Integer bizStatus;
    private String companyId;
    // 方向角
    private Integer direction;
    // 海拔高度
    private Integer elevation;

    private Integer encrypt;
    // 里程数
    private Double mileage;
    private String orderId;

    @GeoSpatialIndexed(type = GeoSpatialIndexType.GEO_2DSPHERE)
    private GeoJsonPoint position; // 对应 position.coordinates + position.type

    // 速度
    private Integer speed;
    private Integer vehStatus;
    // 行政区域代码
    private Integer vehicleRegionCode;
    private Integer warnStatus;

    @Field("_class")
    private String className; // 对应 _class

    // 定位时间
    private Long positionTime;
}