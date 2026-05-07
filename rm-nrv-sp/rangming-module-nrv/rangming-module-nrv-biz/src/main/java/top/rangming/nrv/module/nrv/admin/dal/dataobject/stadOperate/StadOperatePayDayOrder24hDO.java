package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 24小时订单 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_operate_pay_day_order_24h")
@KeySequence("t_stad_operate_pay_day_order_24h_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadOperatePayDayOrder24hDO{

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 统计时间月
     */
    private Long showDate;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 0点到1点订单量
     */
    @TableField("ordertime0_1")
    private Integer ordertime01;
    /**
     * 1点到2点订单量
     */
    @TableField("ordertime1_2")
    private Integer ordertime12;
    /**
     * 2点到3点订单量
     */
    @TableField("ordertime2_3")
    private Integer ordertime23;
    /**
     * 3点到4点订单量
     */
    @TableField("ordertime3_4")
    private Integer ordertime34;
    /**
     * 4点到5点订单量
     */
    @TableField("ordertime4_5")
    private Integer ordertime45;
    /**
     * 5点到6点订单量
     */
    @TableField("ordertime5_6")
    private Integer ordertime56;
    /**
     * 6点到7点订单量
     */
    @TableField("ordertime6_7")
    private Integer ordertime67;
    /**
     * 7点到8点订单量
     */
    @TableField("ordertime7_8")
    private Integer ordertime78;
    /**
     * 8点到9点订单量
     */
    @TableField("ordertime8_9")
    private Integer ordertime89;
    /**
     * 9点到10点订单量
     */
    @TableField("ordertime9_10")
    private Integer ordertime910;
    /**
     * 10点到11点订单量
     */
    @TableField("ordertime10_11")
    private Integer ordertime1011;
    /**
     * 11点到12点订单量
     */
    @TableField("ordertime11_12")
    private Integer ordertime1112;
    /**
     * 12点到13点订单量
     */
    @TableField("ordertime12_13")
    private Integer ordertime1213;
    /**
     * 13点到14点订单量
     */
    @TableField("ordertime13_14")
    private Integer ordertime1314;
    /**
     * 14点到15点订单量
     */
    @TableField("ordertime14_15")
    private Integer ordertime1415;
    /**
     * 15点到16点订单量
     */
    @TableField("ordertime15_16")
    private Integer ordertime1516;
    /**
     * 16点到17点订单量
     */
    @TableField("ordertime16_17")
    private Integer ordertime1617;
    /**
     * 17点到18点订单量
     */
    @TableField("ordertime17_18")
    private Integer ordertime1718;
    /**
     * 18点到19点订单量
     */
    @TableField("ordertime18_19")
    private Integer ordertime1819;
    /**
     * 19点到20点订单量
     */
    @TableField("ordertime19_20")
    private Integer ordertime1920;
    /**
     * 20点到21点订单量
     */
    @TableField("ordertime20_21")
    private Integer ordertime2021;
    /**
     * 21点到22点订单量
     */
    @TableField("ordertime21_22")
    private Integer ordertime2122;
    /**
     * 22点到23点订单量
     */
    @TableField("ordertime22_23")
    private Integer ordertime2223;
    /**
     * 23点到24点订单量
     */
    @TableField("ordertime23_24")
    private Integer ordertime2324;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}