package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 从业人员月排名 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_driver_rank")
@KeySequence("t_stad_driver_rank_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadDriverRankDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 统计时间
     */
    private Long showDate;
    /**
     * 企业id
     */
    private String companyId;
    /**
     * 统计名称
     */
    private String name;
    /**
     * 统计数据值
     */
    private Double orderData;
    /**
     * 1.收入 2 接单  3里程
     */
    private Integer type;
    /**
     * 类型
     */
    private String address;
    /**
     * 证件id
     */
    private String licenseId;

}