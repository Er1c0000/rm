package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 订单许可情况月报 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_company_order_allow_month")
@KeySequence("t_stad_company_order_allow_month_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadCompanyOrderAllowMonthDO{

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 统计月份
     */
    private Long showMonth;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 企业id
     */
    private String companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 订单总数
     */
    private Integer orderCount;
    /**
     * 许可车辆接单数
     */
    private Integer vehicleAllowOrderCount;
    /**
     * 许可驾驶员接单数
     */
    private Integer driverAllowOrderCount;
    /**
     * 双许可接单数
     */
    private Integer allAllowOrderCount;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}