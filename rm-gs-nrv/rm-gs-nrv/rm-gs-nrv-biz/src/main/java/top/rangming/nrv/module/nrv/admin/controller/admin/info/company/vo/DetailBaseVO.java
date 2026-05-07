package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import lombok.Data;

/**
 * 基础信息VO
 *
 * @author rena
 */

@Data
public class DetailBaseVO{

    /**
     * 企业ID
     */
    private Long id;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 统一社会信用代码
     */
    private String identifier;
    /**
     * 经营范围
     */
    private String businessScope;
    /**
     * 注册地行政区划代码
     */
    private Integer address;
    /**
     * 通讯地址
     */
    private String contactAddress;
    /**
     * 经营业户经济类型
     */
    private String economicType;
    /**
     * 注册资本
     */
    private String regCapital;
    /**
     * LegalName
     */
    private String legalName;
    /**
     * 法人代表身份证号
     */
    private String legalId;
    /**
     * 法人代表电话
     */
    private String legalPhone;
    /**
     * 法人代表身份证扫描件文件编号
     */
    private String legalPhoto;
    /**
     * 状态
     */
    private Integer state;

    /**
     * 公司简称
     */
    private String companyNameAlias;


}