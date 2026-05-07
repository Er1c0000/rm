package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 城市支付订单月数据统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_operate_pay_month")
@KeySequence("t_stad_operate_pay_month_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadOperatePayMonthDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 展示日期
     */
    private Long showDate;
    /**
     * 公司id
     */
    private String companyId;
    /**
     * 公司名称简称
     */
    private String companyName;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 企业是否许可 1为许可，2为不许可
     */
    private Integer isAllowCompany;
    /**
     * 接单车辆总数
     */
    private Integer allSumVehicleCount;
    /**
     * 许可接单车辆总数
     */
    private Integer allowVehicleCount;
    /**
     * 未许可接单车辆总数
     */
    private Integer noAllowVehicleCount;
    /**
     * 接单驾驶员总数
     */
    private Integer allSumDriverCount;
    /**
     * 许可接单驾驶员总数
     */
    private Integer allowDriverCount;
    /**
     * 未许可接单驾驶员总数
     */
    private Integer noAllowDriverCount;
    /**
     * 订单总数
     */
    private Integer allOrderCount;
    /**
     * 双许可订单总数
     */
    private Integer allowAllOrderCount;
    /**
     * 双未许可订单总数
     */
    private Integer allNoAllowOrderCount;
    /**
     * 许可车辆订单总数
     */
    private Integer allowDriverOrderCount;
    /**
     * 许可驾驶员订单总数
     */
    private Integer allowVehicleOrderCount;
    /**
     * 营收总额
     */
    private Double allFactPrice;
    /**
     * 空驶里程总数
     */
    private Double allWaitMile;
    /**
     * 载客里程总数
     */
    private Double allDriveMile;
    /**
     * 载客时间总数
     */
    private Double allDriveTime;
    /**
     * 部平台传输车辆总数
     */
    private Integer allBaseVehicleCount;
    /**
     * 取消的订单总数
     */
    private Integer allCancelOrderCount;
    /**
     * 当天出车车辆总数
     */
    private Integer allDayVehicleCount;
    /**
     * 许可车辆营收金额
     */
    private Double allowVehicleFactPrice;
    /**
     * 未许可车辆营收金额
     */
    private Double noAllowVehicleFactPrice;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}