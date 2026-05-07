package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 车辆日营运情况统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_vehicle_run_day")
@KeySequence("t_stad_vehicle_run_day_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadVehicleRunDayDO{

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 统计日期
     */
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
     * 日载客里程（公里）
     */
    private Double driveMile;
    /**
     * 日载客时间（分钟）
     */
    private Integer driveTime;
    /**
     * 日营收金额（元）
     */
    private Double factPrice;
    /**
     * 车辆在线时长（分钟）
     */
    private Integer onLineTime;

}