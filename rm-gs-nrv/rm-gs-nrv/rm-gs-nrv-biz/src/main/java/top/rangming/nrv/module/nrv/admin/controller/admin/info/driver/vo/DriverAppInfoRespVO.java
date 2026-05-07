package top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo;

import lombok.Data;


@Data
public class DriverAppInfoRespVO {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

    private String companyName;

    private String companyNameAlias;

    /**
     * 注册地行政区划
     */
    private Integer address;

    /**
     * 机动车驾驶证号
     */
    private String licenseId;

    /**
     * 驾驶员手机号
     */
    private String driverPhone;

    /**
     * 手机运营商
     */
    private Integer netType;

    /**
     * 使用 APP 版本号
     */
    private String appVersion;

    /**
     * 使用地图类型
     */
    private Integer mapType;

    /**
     * 状态（0：有效，1：失效）
     */
    private Integer state;

}
