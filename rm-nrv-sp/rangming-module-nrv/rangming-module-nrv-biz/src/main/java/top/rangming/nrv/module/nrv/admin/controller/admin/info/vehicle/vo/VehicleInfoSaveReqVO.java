package top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 网约车车辆基本信息新增/修改 Request VO")
@Data
public class VehicleInfoSaveReqVO {

    @Schema(description = "车辆id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13534")
    private Long id;

    @Schema(description = "公司标识", example = "12044")
    private String companyId;

    @Schema(description = "注册地行政区划")
    private Integer address;

    @Schema(description = "车牌号码")
    private String vehicleNo;

    @Schema(description = "车牌颜色")
    private String plateColor;

    @Schema(description = "核定载客数")
    private Integer seats;

    @Schema(description = "车辆厂牌")
    private String brand;

    @Schema(description = "车辆型号")
    private String model;

    @Schema(description = "车辆类型", example = "1")
    private String vehicleType;

    @Schema(description = "车辆所有人", example = "赵六")
    private String ownerName;

    @Schema(description = "车身颜色")
    private String vehicleColor;

    @Schema(description = "发动机号", example = "8210")
    private String engineId;

    @Schema(description = "车辆VIN码")
    private String vin;

    @Schema(description = "车辆注册日期")
    private Long certifyDateA;

    @Schema(description = "车辆燃料类型", example = "2")
    private String fuelType;

    @Schema(description = "发动机排量")
    private String engineDisplace;

    @Schema(description = "车辆照片文件编号", example = "26463")
    private String photoId;

    @Schema(description = "运输证字号")
    private String certificate;

    @Schema(description = "车辆运输证发证机构")
    private String transAgency;

    @Schema(description = "车辆经营区域")
    private String transArea;

    @Schema(description = "运输证有效期起")
    private Long transDateStart;

    @Schema(description = "运输证有效期止")
    private Long transDateStop;

    @Schema(description = "车辆初次登记日期")
    private Long certifyDateB;

    @Schema(description = "车辆检修状态")
    private String fixState;

    @Schema(description = "车辆下次年检时间")
    private Long nextFixDate;

    @Schema(description = "车辆年度审验状态")
    private String checkState;

    @Schema(description = "发票打印设备序列号", example = "8058")
    private String feePrintId;

    @Schema(description = "卫星定位装置品牌")
    private String gpsBrand;

    @Schema(description = "卫星定位装置型号")
    private String gpsModel;

    @Schema(description = "卫星定位装置IMEI码")
    private String gpsImei;

    @Schema(description = "卫星定位装置安装时间")
    private Long gpsInstallDate;

    @Schema(description = "报备日期")
    private Long registerDate;

    @Schema(description = "服务类型", example = "2")
    private Integer commercialType;

    @Schema(description = "运价类型编号", example = "2")
    private String fareType;

    @Schema(description = "状态（0：有效，1：失效）")
    private Integer state;

    @Schema(description = "操作标识（1：新增，2：更新，3：删除）")
    private Integer flag;

    @Schema(description = "是否许可(1许可、2未许可)")
    private Integer isAllow;

    @Schema(description = "更新时间")
    private Long updateTime;

    @Schema(description = "保留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据库更新时间")
    private LocalDateTime modifyTime;

}