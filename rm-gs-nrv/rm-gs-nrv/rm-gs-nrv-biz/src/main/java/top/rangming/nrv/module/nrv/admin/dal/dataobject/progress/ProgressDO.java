package top.rangming.nrv.module.nrv.admin.dal.dataobject.progress;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 订单过程 DO
 *
 * @author 让明开发
 */
@TableName("order_progress")
@KeySequence("order_progress_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class ProgressDO {

    /**
     * 订单编号
     */
    @TableId(type = IdType.INPUT)
    private String orderId;

    private String companyName;

    private String companyNameAlias;
    /**
     * 发起地行政区划代码(order_create)
     */
    private Integer address;
    /**
     * 公司标识（order_create）
     */
    private String companyId;
    /**
     * 订单发起时间（order_time）
     */
    private Long orderTime;
    /**
     * 预计用车时间（order_create）
     */
    private Long departTime;
    /**
     * 预计出发地点详细地址（order_create）
     */
    private String departure;
    /**
     * 预计目的地（order_create）
     */
    private String destination;
    /**
     * 机动车驾驶证号（operate_depart）
     */
    private String licenseId;
    /**
     * 车辆号牌(operate_depart)
     */
    private String vehicleNo;
    /**
     * 上车时间（operate_depart）
     */
    private Long depTime;
    /**
     * 下车时间（operate_arrive）
     */
    private Long destTime;
    /**
     * 是否订单创建（1是0否）
     */
    private Integer isOrderCreate;
    /**
     * 是否订单匹配（1是0否）
     */
    private Integer isOrderMatch;
    /**
     * 是否订单取消（1是0否）
     */
    private Integer isOrderCancel;
    /**
     * 是否经营出发（1是0否）
     */
    private Integer isOperateDepart;
    /**
     * 是否经营到达（1是0否）
     */
    private Integer isOperateArrive;
    /**
     * 是否经营支付（1是0否）
     */
    private Integer isOperatePay;
    /**
     * 预留字段
     */
    private String reserved;
    /**
     * 预留字段2
     */
    private String reserved1;

}