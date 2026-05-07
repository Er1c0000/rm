package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 企业营运数据 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_company_service")
@KeySequence("t_stad_company_service_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadCompanyServiceDO{

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 订单id
     */
    private String orderId;
    /**
     * 公司id
     */
    private String companyId;
    /**
     * 乘客id
     */
    private String passengerId;
    /**
     * 驾驶员id
     */
    private String driverId;
    /**
     * 上车地点
     */
    private String departure;
    /**
     * 下车地点
     */
    private String destination;
    /**
     * 订单发起时间
     */
    private Long orderTime;
    /**
     * 订单支付时间
     */
    private Long payTime;
    /**
     * 地区编码
     */
    private String address;
    /**
     * 预留字段
     */
    private String reserved;
    /**
     * 预留字段
     */
    private String reserved2;

}