package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import lombok.Data;

/**
 * 总公司简 VO
 *
 * @author rena
 */
@Data
public class DetailSimpleVO{

    /**
     * 简表ID
     */
    private Long id;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 公司简称
     */
    private String companyNameAlias;
    /**
     * 统一社会信用代码
     */
    private String identifier;
    /**
     * 公司名称
     */
    private String matchName;

}