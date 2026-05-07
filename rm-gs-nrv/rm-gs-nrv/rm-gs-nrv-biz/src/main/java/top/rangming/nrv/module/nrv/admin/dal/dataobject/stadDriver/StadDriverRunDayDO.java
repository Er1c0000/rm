package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 驾驶员日营运情况统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_driver_run_day")
@KeySequence("t_stad_driver_run_day_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadDriverRunDayDO{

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
     * 机动车驾驶员姓名
     */
    private String driverName;
    /**
     * 机动车驾驶证号
     */
    private String licenseId;
    /**
     * 驾驶员是否许可
     */
    private Integer isAllowPerson;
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
     * 驾驶员参营时长（分钟）
     */
    private Integer onLineTime;

}