package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 车辆日营收情况统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_vehicle_day_revenue")
@KeySequence("t_stad_vehicle_day_revenue_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadVehicleDayRevenueDO{

    /**
     * 统计日期
     */
    @TableId(type = IdType.INPUT)
    private String showDate;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 车牌号
     */
    private String vehicleNo;
    /**
     * 车辆是否许可
     */
    private Integer isAllowVehicle;
    /**
     * 日接单数
     */
    private Integer orderCount;
    /**
     * 日载客里程
     */
    private Double driveMile;
    /**
     * 日载客时间（分钟）
     */
    private Integer driveTime;
    /**
     * 日营收金额
     */
    private Double factPrice;
    /**
     * 车辆在线时长
     */
    private Integer onLineTime;
    /**
     * 近一周接单数
     */
    @TableField("order_count_7")
    private Integer orderCount7;
    /**
     * 近一周载客里程
     */
    @TableField("drive_mile_7")
    private Double driveMile7;
    /**
     * 近一周载客时间（分钟）
     */
    @TableField("drive_time_7")
    private Integer driveTime7;
    /**
     * 近一周营收金额
     */
    @TableField("fact_price_7")
    private Double factPrice7;
    /**
     * 近30日接单数
     */
    @TableField("order_count_30")
    private Integer orderCount30;
    /**
     * 近30日载客里程
     */
    @TableField("drive_mile_30")
    private Double driveMile30;
    /**
     * 近30日载客时间（分钟）
     */
    @TableField("drive_time_30")
    private Integer driveTime30;
    /**
     * 近30日营收金额
     */
    @TableField("fact_price_30")
    private Double factPrice30;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}