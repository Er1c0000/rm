package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 乘客服务满意度统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_rated_passenger_sum")
@KeySequence("t_stad_rated_passenger_sum_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadRatedPassengerSumDO{

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 统计日期
     */
    private Long showDate;
    /**
     * 不满意(服务满意度0分)
     */
    private Integer serviceScore0;
    /**
     * 满意(服务满意度1-3分)
     */
    private Integer serviceScore1;
    /**
     * 非常满意(服务满意度4-5分)
     */
    private Integer serviceScore2;
    /**
     * 不满意(驾驶员满意度0分)
     */
    private Integer driverScore0;
    /**
     * 满意(驾驶员满意度1-3分)
     */
    private Integer driverScore1;
    /**
     * 非常满意(驾驶员满意度4-5分)
     */
    private Integer driverScore2;
    /**
     * 不满意(车辆满意度0分)
     */
    private Integer vehicleScore0;
    /**
     * 满意(车辆满意度1-3分)
     */
    private Integer vehicleScore1;
    /**
     * 非常满意(车辆满意度4-5分)
     */
    private Integer vehicleScore2;

}