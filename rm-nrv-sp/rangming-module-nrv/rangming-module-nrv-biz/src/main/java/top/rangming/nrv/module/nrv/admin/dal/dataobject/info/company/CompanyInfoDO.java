package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company;

import lombok.*;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 网约车平台公司信息 DO
 *
 * @author adminRm01
 */
@TableName("base_info_company")
@KeySequence("base_info_company_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class CompanyInfoDO {

    /**
     * 企业ID
     */
    @TableId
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
     * 操作标识
     */
    private Integer flag;
    /**
     * 保留字段
     */
    private String reserved;
    /**
     * 公司简称
     */
    private String companyNameAlias;
    /**
     * 数据库插入时间
     */
    private LocalDateTime updateTime;
    private LocalDateTime insertTime;
    /**
     * 数据更新时间
     */
    private LocalDateTime modifyTime;
    /**
     * 是否许可(1许可、2未许可)
     */
    private Integer isAllow;

    @TableField(exist = false)
    private String regionName;

}