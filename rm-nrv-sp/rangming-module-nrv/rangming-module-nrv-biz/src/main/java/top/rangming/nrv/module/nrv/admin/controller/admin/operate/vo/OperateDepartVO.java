package top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OperateDepartVO {

    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

    private String companyName;

    private String companyNameAlias;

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
