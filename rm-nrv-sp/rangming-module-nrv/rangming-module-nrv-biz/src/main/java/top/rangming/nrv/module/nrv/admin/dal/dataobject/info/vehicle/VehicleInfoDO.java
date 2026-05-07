package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle;

import lombok.*;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 网约车车辆基本信息 DO
 *
 * @author adminRm01
 */
@TableName("base_info_vehicle")
@KeySequence("base_info_vehicle_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class VehicleInfoDO {

    /**
     * 车辆id
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    @TableField(exist = false)
    private String companyName;
    private String companyId;
    /**
     * 注册地行政区划
     */
    private Integer address;
    /**
     * 车牌号码
     */
    private String vehicleNo;
    /**
     * 车牌颜色
     */
    private String plateColor;
    /**
     * 核定载客数
     */
    private Integer seats;
    /**
     * 车辆厂牌
     */
    private String brand;
    /**
     * 车辆型号
     */
    private String model;
    /**
     * 车辆类型
     */
    private String vehicleType;
    /**
     * 车辆所有人
     */
    private String ownerName;
    /**
     * 车身颜色
     */
    private String vehicleColor;
    /**
     * 发动机号
     */
    private String engineId;
    /**
     * 车辆VIN码
     */
    private String vin;
    /**
     * 车辆注册日期
     */
    private Long certifyDateA;
    /**
     * 车辆燃料类型
     */
    private String fuelType;
    /**
     * 发动机排量
     */
    private String engineDisplace;
    /**
     * 车辆照片文件编号
     */
    private String photoId;
    /**
     * 运输证字号
     */
    private String certificate;
    /**
     * 车辆运输证发证机构
     */
    private String transAgency;
    /**
     * 车辆经营区域
     */
    private String transArea;
    /**
     * 运输证有效期起
     */
    private Long transDateStart;
    /**
     * 运输证有效期止
     */
    private Long transDateStop;
    /**
     * 车辆初次登记日期
     */
    private Long certifyDateB;
    /**
     * 车辆检修状态
     */
    private String fixState;
    /**
     * 车辆下次年检时间
     */
    private Long nextFixDate;
    /**
     * 车辆年度审验状态
     */
    private String checkState;
    /**
     * 发票打印设备序列号
     */
    private String feePrintId;
    /**
     * 卫星定位装置品牌
     */
    private String gpsBrand;
    /**
     * 卫星定位装置型号
     */
    private String gpsModel;
    /**
     * 卫星定位装置IMEI码
     */
    private String gpsImei;
    /**
     * 卫星定位装置安装时间
     */
    private Long gpsInstallDate;
    /**
     * 报备日期
     */
    private Long registerDate;
    /**
     * 服务类型
     */
    private Integer commercialType;
    /**
     * 运价类型编号
     */
    private String fareType;
    /**
     * 状态（0：有效，1：失效）
     */
    private Integer state;
    /**
     * 操作标识（1：新增，2：更新，3：删除）
     */
    private Integer flag;
    /**
     * 是否许可(1许可、2未许可)
     */
    private Integer isAllow;

    private Long updateTime;

    /**
     * 保留字段
     */
    private String reserved;
    /**
     * 数据库插入时间
     */
    private LocalDateTime insertTime;
    /**
     * 数据库更新时间
     */
    private LocalDateTime modifyTime;

}