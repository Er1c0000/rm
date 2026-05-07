package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 从业人员月排名中间处理 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_driver_rank_middle")
@KeySequence("t_stad_driver_rank_middle_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadDriverRankMiddleDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 统计日期
     */
    private Long payDate;
    /**
     * 上车位置行政区划编号
     */
    private String address;
    /**
     * 企业标识
     */
    private String companyId;
    /**
     * 驾驶证号
     */
    private String licenseId;
    /**
     * 驾驶员姓名
     */
    private String driverName;
    /**
     * 单日接单量
     */
    private Integer orderCount;
    /**
     * 单日载客里程
     */
    private Double driveMile;
    /**
     * 单日实收金额
     */
    private Double factPrice;

}