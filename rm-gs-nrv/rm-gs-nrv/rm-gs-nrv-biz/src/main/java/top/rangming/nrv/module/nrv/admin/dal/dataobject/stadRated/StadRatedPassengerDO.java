package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 乘客评价信息 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_rated_passenger")
@KeySequence("t_stad_rated_passenger_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadRatedPassengerDO{

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 订单号
     */
    private String orderId;
    /**
     * 评价时间
     */
    private Long evaluateTime;
    /**
     * 服务满意度
     */
    private Integer serviceScore;
    /**
     * 驾驶员满意度
     */
    private Integer driverScore;
    /**
     * 车辆满意度
     */
    private Integer vehicleScore;
    /**
     * 评价内容
     */
    private String detail;
    /**
     * 预留字段
     */
    private String reserved;
    /**
     * 数据库插入时间
     */
    private LocalDateTime insertTime;
    /**
     * 数据库更新时间
     */
    private LocalDateTime modifyTime;
    /**
     * 上车位置行政区划编号
     */
    private Integer onArea;
    /**
     * 机动车驾驶员姓名
     */
    private String driverName;
    /**
     * 机动车驾驶证号
     */
    private String licenseId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 经营许可证号
     */
    private String certificate;
    /**
     * 车牌号
     */
    private String vehicleNo;
    /**
     * 驾驶员资格证号
     */
    private String certificateNo;

}