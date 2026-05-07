package top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.company;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sun.xml.bind.v2.TODO;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;

/**
 * 企业信息 DO
 *
 * @author adminRm01
 */
@DS("nrvgs")
@TableName("nrv_adl_company")
@KeySequence("nrv_adl_company_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdlCompanyDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 企业名称
     */
    private String name;
    /**
     * 企业简称
     */
    private String shortName;
    /**
     * 法人代表姓名
     */
    private String legalName;
    /**
     * 法人代表身份证号
     */
    private String legalIdcard;
    /**
     * 法人代表电话
     */
    private String legalPhone;
    /**
     * 统一社会信用代码
     */
    private String uscc;
    /**
     * 注册地行政区划代码
     *
     * 枚举 {@link TODO region_code 对应的类}
     */
    private Integer regionCode;
    /**
     * 详细地址
     */
    private String address;
    /**
     * 注册资本（元）
     */
    private String regCapital;
    /**
     * 经营许可证号码
     */
    private String licenseNo;
    /**
     * 经营许可证颁发机构
     */
    private String licenseOrg;
    /**
     * 初次发证日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstIssueDate;
    /**
     * 许可证有效起始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;
    /**
     * 许可证有效截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;
    /**
     * 公司经营范围
     *
     * 枚举 {@link TODO business_scope 对应的类}
     */
    private String businessScope;
    /**
     * 营业执照照片URL
     */
    private String licenseUrl;
    /**
     * 道路运输许可证URL
     */
    private String transLicenseUrl;
    /**
     * 状态（0正常 1停用）
     *
     * 枚举 {@link TODO common_status 对应的类}
     */
    private Integer status;

}