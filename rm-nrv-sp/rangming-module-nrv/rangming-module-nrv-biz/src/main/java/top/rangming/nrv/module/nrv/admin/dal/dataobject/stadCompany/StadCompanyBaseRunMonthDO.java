package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 平台基本运行情况月 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_company_base_run_month")
@KeySequence("t_stad_company_base_run_month_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadCompanyBaseRunMonthDO{

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 统计时间月
     */
    private Long showMonth;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 经营范围（1、网约车 2、出租车）
     */
    private Integer businessScope;
    /**
     * 累计许可平台数
     */
    private Integer allAllowCompanyCount;
    /**
     * 新增许可平台数
     */
    private Integer addAllowCompanyCount;
    /**
     * 新增许可平台名称，用逗号隔开
     */
    private String addAllowCompanyNames;
    /**
     * 累计许可的驾驶员数
     */
    private Integer allAllowDriverCount;
    /**
     * 申请中的驾驶员数
     */
    private Integer applyingDriverCount;
    /**
     * 累计许可的车辆数
     */
    private Integer allAllowVehicleCount;
    /**
     * 申请中的车辆数
     */
    private Integer applyingVehicleCount;
    /**
     * 接单平台数
     */
    private Integer companyCount;
    /**
     * 当月订单数
     */
    private Integer orderCount;
    /**
     * 当月接单驾驶员数
     */
    private Integer driverCount;
    /**
     * 当月接单车辆数
     */
    private Integer vehicleCount;
    /**
     * 当月合规接单驾驶员数
     */
    private Integer allowDriverCount;
    /**
     * 当月合规接单车辆数
     */
    private Integer allowVehicleCount;
    /**
     * 当月合规接单驾驶员完成的订单数
     */
    private Integer allowDriverOrderCount;
    /**
     * 当月合规接单车辆完成的订单数
     */
    private Integer allowVehicleOrderCount;
    /**
     * 当月双合规完成的订单数
     */
    private Integer allAllowOrderCount;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}