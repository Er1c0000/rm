package top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo;


import lombok.*;

/**
 * 网约车车辆保险信息 VO
 *
 * @author adminRm01
 */
@Data

public class DetailInsuranceVO {

    /**
     * 保险信息Id
     */

    private Long id;

    /**
     * 车牌号码
     */
    private String vehicleNo;
    /**
     * 保险公司名称
     */
    private String insurCom;
    /**
     * 保险号
     */
    private String insurNum;
    /**
     * 保险类型
     */
    private String insurType;
    /**
     * 保险金额
     */
    private Double insurCount;
    /**
     * 保险生效时间
     */
    private Long insurEff;
    /**
     * 保险到期时间
     */
    private Long insurExp;

}
