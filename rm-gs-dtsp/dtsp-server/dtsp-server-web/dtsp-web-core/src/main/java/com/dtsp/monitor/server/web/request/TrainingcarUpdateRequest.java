package com.dtsp.monitor.server.web.request;

import lombok.Data;

@Data
public class TrainingcarUpdateRequest {
    /**
     * 自增id
     */
    private String id;

    /**
     * 培训机构编号
     */
    private String inscode;

    /**
     * 教练车编号
     */
    private String carnum;
    /**
     * 车架号
     */
    private String franum;
    /**
     * 发动机号
     */
    private String engnum;
    /**
     * 车辆牌号
     */
    private String licnum;
    /**
     * 车牌颜色
     */
    private String platecolor;
    /**
     * 照片文件ID
     */
    private Long photo;
    /**
     * 准许文件照片文件ID
     */
    private Long photo1;
    /**
     * 行驶证文件照片文件ID
     */
    private Long drilicenseprint;
    /**
     * 生产厂家
     */
    private String manufacture;
    /**
     * 车辆品牌
     */
    private String brand;
    /**
     * 车辆型号
     */
    private String model;
    /**
     * 培训车型
     */
    private String perdritype;
    /**
     * 购买日期
     */
    private String buydate;


}
