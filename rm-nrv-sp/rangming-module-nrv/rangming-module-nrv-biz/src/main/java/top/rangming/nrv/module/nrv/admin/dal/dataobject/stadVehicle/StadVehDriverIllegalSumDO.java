package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 非法驾驶员数和车辆数统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_veh_driver_illegal_sum")
@KeySequence("t_stad_veh_driver_illegal_sum_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadVehDriverIllegalSumDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 按天
     */
    private Long showDate;
    /**
     * 企业id
     */
    private String companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 车辆数
     */
    private Integer vehicleCount;
    /**
     * 驾驶员数
     */
    private Integer driverCount;

}