package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 营运订单数据统计分析 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_order_operate")
@KeySequence("t_stad_order_operate_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadOrderOperateDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 统计日期（形式：yyyyMM、yyyyMMdd）
     */
    private Long showDate;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 企业是否许可（1、许可；2、未许可）
     */
    private Integer companyAllowType;
    /**
     * 订单总数（单）
     */
    private Integer orderCount;
    /**
     * 营收总额（元）
     */
    private Double factPrice;
    /**
     * 里程总数（公里）
     */
    private Double driveMile;
    /**
     * 载客时间（分）
     */
    private Double driveTime;
    /**
     * 空驶里程
     */
    private Double waitMile;
    /**
     * 许可车辆订单总数
     */
    private Integer allowVehicleOrderCount;
    /**
     * 许可车辆营收总额
     */
    private Double allowVehicleFactPrice;
    /**
     * 许可车辆里程总数
     */
    private Double allowVehicleDriveMile;
    /**
     * 许可车辆载客时间（分）
     */
    private Double allowVehicleDriveTime;
    /**
     * 许可车辆空驶里程
     */
    private Double allowVehicleWaitMile;
    /**
     * 许可驾驶员订单总数
     */
    private Integer allowDriverOrderCount;
    /**
     * 许可驾驶员营收总额
     */
    private Double allowDriverFactPrice;
    /**
     * 许可驾驶员里程总数
     */
    private Double allowDriverDriveMile;
    /**
     * 许可驾驶员载客时间（分）
     */
    private Double allowDriverDriveTime;
    /**
     * 许可驾驶员空驶里程
     */
    private Double allowDriverWaitMile;
    /**
     * 双许可订单总数
     */
    private Integer allAllowOrderCount;
    /**
     * 双许可营收总额
     */
    private Double allAllowFactPrice;
    /**
     * 双许可里程总数
     */
    private Double allAllowDriveMile;
    /**
     * 双许可载客时间（分）
     */
    private Double allAllowDriveTime;
    /**
     * 双许可（人或车）空驶里程
     */
    private Double allAllowWaitMile;
    /**
     * 未许可车辆订单总数
     */
    private Integer noAllowVehicleOrderCount;
    /**
     * 未许可车辆营收总额
     */
    private Double noAllowVehicleFactPrice;
    /**
     * 未许可车辆里程总数
     */
    private Double noAllowVehicleDriveMile;
    /**
     * 未许可车辆载客时间（分）
     */
    private Double noAllowVehicleDriveTime;
    /**
     * 未许可车辆空驶里程
     */
    private Double noAllowVehicleWaitMile;
    /**
     * 未许可驾驶员订单总数
     */
    private Integer noAllowDriverOrderCount;
    /**
     * 未许可驾驶员营收总额
     */
    private Double noAllowDriverFactPrice;
    /**
     * 未许可驾驶员里程总数
     */
    private Double noAllowDriverDriveMile;
    /**
     * 未许可驾驶员载客时间（分）
     */
    private Double noAllowDriverDriveTime;
    /**
     * 未许可驾驶员空驶里程
     */
    private Double noAllowDriverWaitMile;
    /**
     * 双未许可订单总数
     */
    private Integer noAllAllowOrderCount;
    /**
     * 双未许可营收总额
     */
    private Double noAllAllowFactPrice;
    /**
     * 双未许可里程总数
     */
    private Double noAllAllowDriveMile;
    /**
     * 双未许可载客时间（分）
     */
    private Double noAllAllowDriveTime;
    /**
     * 双未许可（人或车）空驶里程
     */
    private Double noAllAllowWaitMile;
    /**
     * 接单驾驶员数
     */
    private Integer driverCount;
    /**
     * 接单车辆数
     */
    private Integer vehicleCount;
    /**
     * 接单许可驾驶员数
     */
    private Integer allowDriverCount;
    /**
     * 接单许可车辆数
     */
    private Integer allowVehicleCount;

}