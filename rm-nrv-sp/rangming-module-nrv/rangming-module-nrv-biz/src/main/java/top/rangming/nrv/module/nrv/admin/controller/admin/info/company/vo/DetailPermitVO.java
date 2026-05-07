package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import lombok.Data;

/**
 * 网约车平台公司经营许可信息 VO
 *
 * @author rena
 */
@Data
public class DetailPermitVO {

    /**
     * 许可ID
     */
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 许可地行政区划代码
     */
    private Integer address;
    /**
     * 网络预约出租汽车经营许可证号
     */
    private String certificate;
    /**
     * 经营区域
     */
    private String operationArea;
    /**
     * 公司名称
     */
    private String ownerName;
    /**
     * 发证机构名称
     */
    private String organization;
    /**
     * 有效期起
     */
    private Long startDate;
    /**
     * 有效期止
     */
    private Long stopDate;
    /**
     * 初次发证日期
     */
    private Long certifyDate;
    /**
     * 证照状态
     */
    private String state;

}