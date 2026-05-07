package top.rangming.nrv.module.nrv.admin.dal.dataobject.evaluate;

import lombok.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 乘客评价信息 DO
 *
 * @author rena
 */
@TableName("rated_passenger")
@Data
@TenantIgnore
public class PassengerDO {
    /**
     * 评价主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;

    @TableField(exist = false)
    private String companyName;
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
     * 评价详情
     */
    private String detail;
    /**
     * 保留字段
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
     * 机动车驾驶证号
     */
    private String licenseId;
    /**
     * 驾驶员姓名
     */
    private String driverName;
    /**
     * 车牌号
     */
    private String vehicleNo;

}