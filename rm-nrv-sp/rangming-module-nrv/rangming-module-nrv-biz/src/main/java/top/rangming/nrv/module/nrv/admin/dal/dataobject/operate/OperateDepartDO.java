package top.rangming.nrv.module.nrv.admin.dal.dataobject.operate;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("operate_depart")
@TenantIgnore
public class OperateDepartDO implements Serializable {
    /**
     * 出发id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

    /**
     * 行政区域代码
     */
    private Integer address;

    /**
     * 订单号
     */
    private String orderId;

    /**
     * 机动车驾驶证号
     */
    private String licenseId;

    /**
     * 运价类型编号
     */
    private String fareType;

    /**
     * 车牌号码
     */
    private String vehicleNo;

    /**
     * 车辆出发经度
     */
    private Long depLongitude;

    /**
     * 车辆出发纬度
     */
    private Long depLatitude;

    /**
     * 坐标加密标识
     */
    private Integer encrypt;

    /**
     * 上车时间（时间戳）
     */
    private Long depTime;

    /**
     * 空驶里程
     */
    private Float waitMile;

    /**
     * 等待时间
     */
    private Integer waitTime;

    /**
     * 保留字段
     */
    private String reserved;

    /**
     * 数据插入时间
     */
    private LocalDateTime insertTime;
}
