package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 驾驶员均运营情况月报 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_driver_order_sum_month")
@KeySequence("t_stad_driver_order_sum_month_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadDriverOrderSumMonthDO{

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 统计时间月
     */
    private Long showMonth;
    /**
     * 驾驶员id
     */
    private String licenseId;
    /**
     * 驾驶员姓名
     */
    private String driverName;
    /**
     * 当月订单总数
     */
    private Integer allOrderCount;
    /**
     * 当月里程总数
     */
    private Double allDriverMile;
    /**
     * 当月营收总数
     */
    private Double allFactPrice;
    /**
     * 接单天数
     */
    private Integer orderDay;
    /**
     * 当月合规订单总数
     */
    private Integer allowOrderCount;
    /**
     * 当月不合规订单总数
     */
    private Integer noAllowOrderCount;
    /**
     * 当月合规营收总数
     */
    private Double allowFactPrice;
    /**
     * 当月不合规营收总数
     */
    private Double noAllowFactPrice;

}