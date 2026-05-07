package top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sun.xml.bind.v2.TODO;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 营运车辆信息 DO
 *
 * @author adminRm01
 */
@DS("nrvgs")
@TableName("nrv_adl_vehicle_new")
@KeySequence("nrv_adl_vehicle_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdlVehicleDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 车辆号牌
     */
    private String plateNo;
    /**
     * 车牌颜色
     */
    private String plateColor;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 绑定驾驶员姓名
     */
    private String driverName;
    /**
     * 经营范围
     *
     * 枚举 {@link TODO business_scope 对应的类}
     */
    private String businessScope;
    /**
     * 车辆品牌
     */
    private String brand;
    /**
     * 车辆型号
     */
    private String model;
    /**
     * 车辆燃料类型
     */
    private String fuelType;
    /**
     * 运输证字号
     */
    private String transportCertNo;
    /**
     * 车辆运输证发证机构
     */
    private String transportCertOrg;
    /**
     * 初次发证日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstIssueDate;
    /**
     * 有效起始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;
    /**
     * 有效截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;
    /**
     * 注册地行政区划代码
     *
     * 枚举 {@link TODO region_code 对应的类}
     */
    private Integer regionCode;
    /**
     * 车辆所有人
     */
    private String owner;
    /**
     * 车身颜色
     */
    private String bodyColor;
    /**
     * 发动机号
     */
    private String engineNo;
    /**
     * 车辆VIN码
     */
    private String vin;
    /**
     * 车辆注册日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registerDate;
    /**
     * 发动机排量
     */
    private String displacement;
    /**
     * 核定载客数
     */
    private String seats;
    /**
     * 车辆检修状态（0正常 1需检修）
     */
    private Boolean inspectStatus;
    /**
     * 最近一次年检时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate lastAnnualInspect;
    /**
     * 车辆下次年检时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate nextAnnualInspect;
    /**
     * 车辆年度审验状态（0正常 1异常）
     *
     * 枚举 {@link TODO common_status 对应的类}
     */
    private Boolean annualStatus;
    /**
     * 发票打印设备序列号
     */
    private String invoiceDeviceSn;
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
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate gpsInstallTime;
    /**
     * 营运车辆照片URL
     */
    private String photoUrl;

    private String qrUrl;
    /**
     * 状态（0正常 1停用）
     *
     * 枚举 {@link TODO common_status 对应的类}
     */
    private Integer status;

}