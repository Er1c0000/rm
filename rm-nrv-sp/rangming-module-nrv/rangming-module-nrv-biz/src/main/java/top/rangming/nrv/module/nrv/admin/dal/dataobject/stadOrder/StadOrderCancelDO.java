package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 删除订单统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_order_cancel")
@KeySequence("t_stad_order_cancel_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadOrderCancelDO{

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 上车地点行政区划代码
     */
    private Integer address;
    /**
     * 订单编号
     */
    private String orderId;
    /**
     * 订单时间
     */
    private Long orderTime;
    /**
     * 订单撤销时间
     */
    private Long cancelTime;
    /**
     * 撤销发起方
     */
    private String operator;
    /**
     * 撤销类型代码
     */
    private String cancelTypeCode;
    /**
     * 撤销或违约原因
     */
    private String cancelReason;
    /**
     * 保留字段
     */
    private String reserved;
    /**
     * 数据插入时间
     */
    private LocalDateTime insertTime;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 机动车驾驶员标识
     */
    private String licenseId;
    /**
     * 机动车驾驶员姓名
     */
    private String driverName;
    /**
     * 营运证号
     */
    private String certificate;
    /**
     * 车牌
     */
    private String vehicleNo;

}