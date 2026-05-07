package top.rangming.nrv.module.nrv.admin.dal.dataobject.ops;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;

import java.util.Date;

@Data
@TableName("base_info_vehicle")
public class BaseInfoVehicle extends Model<BaseInfoVehicle> {

    @TableId(
            value = "id",
            type = IdType.AUTO
    )
    private Long id;
    @TableField("company_id")
    private String companyId;
    private Integer address;
    @TableField("vehicle_no")
    private String vehicleNo;
    @TableField("plate_color")
    private String plateColor;
    private Integer seats;
    private String brand;
    private String model;
    @TableField("vehicle_type")
    private String vehicleType;
    @TableField("owner_name")
    private String ownerName;
    @TableField("vehicle_color")
    private String vehicleColor;
    @TableField("engine_id")
    private String engineId;
    private String vin;
    @TableField("certify_date_a")
    private Long certifyDateA;
    @TableField("fuel_type")
    private String fuelType;
    @TableField("engine_displace")
    private String engineDisplace;
    @TableField("photo_id")
    private String photoId;
    private String certificate;
    @TableField("trans_agency")
    private String transAgency;
    @TableField("trans_area")
    private String transArea;
    @TableField("trans_date_start")
    private Long transDateStart;
    @TableField("trans_date_stop")
    private Long transDateStop;
    @TableField("certify_date_b")
    private Long certifyDateB;
    @TableField("fix_state")
    private String fixState;
    @TableField("next_fix_date")
    private Long nextFixDate;
    @TableField("check_state")
    private String checkState;
    @TableField("fee_print_id")
    private String feePrintId;
    @TableField("gps_brand")
    private String gpsBrand;
    @TableField("gps_model")
    private String gpsModel;
    @TableField("gps_imei")
    private String gpsImei;
    @TableField("gps_install_date")
    private Long gpsInstallDate;
    @TableField("register_date")
    private Long registerDate;
    @TableField("commercial_type")
    private Integer commercialType;
    @TableField("fare_type")
    private String fareType;
    private Integer state;
    private Integer flag;
    @TableField("update_time")
    private Long updateTime;
    private String reserved;
    @TableField("insert_time")
    private Date insertTime;
    @TableField("modify_time")
    private Date modifyTime;



//    protected Serializable pkVal() {
//        return this.id;
//    }
}
