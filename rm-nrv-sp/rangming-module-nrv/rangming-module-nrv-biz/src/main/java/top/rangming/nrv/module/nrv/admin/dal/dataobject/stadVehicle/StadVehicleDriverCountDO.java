package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 接单车辆及驾驶员数量统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_vehicle_driver_count")
@KeySequence("t_stad_vehicle_driver_count_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadVehicleDriverCountDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 统计日期（形式：yyyyMM、yyyyMMdd）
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
     * 接单车辆数
     */
    private Integer vehicleCount;
    /**
     * 许可接单车辆数
     */
    private Integer allowVehicleCount;
    /**
     * 未许可接单车辆数
     */
    private Integer noAllowVehicleCount;
    /**
     * 接单驾驶员数
     */
    private Integer dirverCount;
    /**
     * 许可接单驾驶员数
     */
    private Integer allowDirverCount;
    /**
     * 未许可接单驾驶员数
     */
    private Integer noAllowDirverCount;

}