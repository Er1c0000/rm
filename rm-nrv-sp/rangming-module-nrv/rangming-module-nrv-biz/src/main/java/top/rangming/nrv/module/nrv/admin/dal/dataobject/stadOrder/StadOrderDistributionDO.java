package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 订单和时长维度统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_order_distribution")
@KeySequence("t_stad_order_distribution_seq")
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadOrderDistributionDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 按天
     */
    @TableField("show_date")
    private Long showDate;
    /**
     * 车辆接单0到5单
     */
    @TableField("vehicle_order0_5")
    private Integer vehicleOrder05;
    /**
     * 车辆接单6到10单
     */
    @TableField("vehicle_order6_10")
    private Integer vehicleOrder610;
    /**
     * 车辆接单11到15单
     */
    @TableField("vehicle_order11_15")
    private Integer vehicleOrder1115;
    /**
     * 车辆接单16到20单
     */
    @TableField("vehicle_order16_20")
    private Integer vehicleOrder1620;
    /**
     * 车辆接单20单以上
     */
    @TableField("vehicle_order21")
    private Integer vehicleOrder21;
    /**
     * 驾驶员接单0到5单
     */
    @TableField("driver_order0_5")
    private Integer driverOrder05;
    /**
     * 驾驶员接单6到10单
     */
    @TableField("driver_order6_10")
    private Integer driverOrder610;
    /**
     * 驾驶员接单11到15单
     */
    @TableField("driver_order11_15")
    private Integer driverOrder1115;
    /**
     * 驾驶员接单15单以上
     */
    @TableField("driver_order16_20")
    private Integer driverOrder1620;
    /**
     * 驾驶员接单20单以上
     */
    @TableField("driver_order21")
    private Integer driverOrder21;
    /**
     * 接单车辆总数
     */
    @TableField("vehicle_count")
    private Integer vehicleCount;
    /**
     * 车辆载客时长0到2小时
     */
    @TableField("vehicle_time_count02")
    private Integer vehicleTimeCount02;
    /**
     * 车辆载客时长2到4小时
     */
    @TableField("vehicle_time_count24")
    private Integer vehicleTimeCount24;
    /**
     * 车辆载客时长4到6小时
     */
    @TableField("vehicle_time_count46")
    private Integer vehicleTimeCount46;
    /**
     * 车辆载客时长6到8小时
     */
    @TableField("vehicle_time_count68")
    private Integer vehicleTimeCount68;
    /**
     * 车辆载客时长8到10小时
     */
    @TableField("vehicle_time_count810")
    private Integer vehicleTimeCount810;
    /**
     * 车辆载客时长10小时以上
     */
    @TableField("vehicle_time_count10")
    private Integer vehicleTimeCount10;
    /**
     * 接单驾驶员总数
     */
    @TableField("driver_count")
    private Integer driverCount;
    /**
     * 驾驶员载客时长0到2小时
     */
    @TableField("driver_time_count02")
    private Integer driverTimeCount02;
    /**
     * 驾驶员载客时长2到4小时
     */
    @TableField("driver_time_count24")
    private Integer driverTimeCount24;
    /**
     * 驾驶员载客时长4到6小时
     */
    @TableField("driver_time_count46")
    private Integer driverTimeCount46;
    /**
     * 驾驶员载客时长6到8小时
     */
    @TableField("driver_time_count68")
    private Integer driverTimeCount68;
    /**
     * 驾驶员载客时长8到10小时
     */
    @TableField("driver_time_count810")
    private Integer driverTimeCount810;
    /**
     * 驾驶员载客时长10小时以上
     */
    @TableField("driver_time_count10")
    private Integer driverTimeCount10;
}