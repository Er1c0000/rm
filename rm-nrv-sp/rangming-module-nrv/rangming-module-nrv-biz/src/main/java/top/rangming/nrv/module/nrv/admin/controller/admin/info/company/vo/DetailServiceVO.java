package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import lombok.Data;

/**
 * 网约车平台公司服务机构 VO
 *
 * @author rena
 */
@Data
public class DetailServiceVO{

    /**
     * 服务ID
     */
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 行政区划代码
     */
    private Integer address;
    /**
     * 服务机构名称
     */
    private String serviceName;
    /**
     * 服务机构代码
     */
    private String serviceNo;
    /**
     * 服务机构地址
     */
    private String detailAddress;
    /**
     * 负责人姓名
     */
    private String responsibleName;
    /**
     * 负责人联系电话
     */
    private String responsiblePhone;
    /**
     * 服务机构管理者姓名
     */
    private String managerName;
    /**
     * 管理人联系电话
     */
    private String managerPhone;
    /**
     * 服务机构紧急联系电话
     */
    private String contactPhone;
    /**
     * 行政文书送达邮寄地址
     */
    private String mailAddress;
    /**
     * 服务机构设立日期
     */
    private Long createDate;
    /**
     * 状态（0：有效，1：无效）
     */
    private Integer state;

}