package top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo;


import lombok.*;

import java.time.LocalDateTime;

/**
 * 网约车车辆里程信息 VO
 *
 * @author adminRm01
 */
@Data

public class DetailMileVO {

    /**
     * 里程信息Id
     */
    private Long id;
    private String companyName;//需要联表
    /**
     * 注册地行政区划代码
     */
    private Integer address;
    /**
     * 车牌号码
     */
    private String vehicleNo;
    /**
     * 行驶总里程
     */
    private Double totalMile;

    /**
     * 数据库更新时间
     */
    private LocalDateTime modifyTime;

}