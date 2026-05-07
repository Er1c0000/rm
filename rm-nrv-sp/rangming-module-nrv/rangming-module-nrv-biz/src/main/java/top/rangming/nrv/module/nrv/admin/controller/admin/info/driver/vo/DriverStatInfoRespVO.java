package top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo;

import lombok.Data;

@Data
public class DriverStatInfoRespVO {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

    private String companyName;

    /**
     * 注册地行政区划
     */
    private Integer address;

    /**
     * 机动车驾驶证号
     */
    private String licenseId;

    /**
     * 统计周期
     */
    private Long cycle;

    /**
     * 完成订单次数
     */
    private Integer orderCount;

    /**
     * 交通违章次数
     */
    private Integer trafficViolationCount;

    /**
     * 被投诉次数
     */
    private Integer complainedCount;


    /**
     * 更新时间（时间戳）
     */
    private Long updateTime;
}
