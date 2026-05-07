package top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sun.xml.bind.v2.TODO;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 驾驶员信息 DO
 *
 * @author adminRm01
 */
@DS("nrvgs")
@TableName("nrv_adl_driver_new")
@KeySequence("nrv_adl_driver_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdlDriverDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 姓名
     */
    private String name;

    private String idcardNo;

    /**
     * 注册地行政区划代码
     *
     * 枚举 {@link TODO region_code 对应的类}
     */
    private Integer regionCode;
    /**
     * 国籍
     */
    private String nationality;
    /**
     * 民族
     */
    private String ethnicity;
    /**
     * 籍贯
     */
    private String nativePlace;
    /**
     * 驾驶员通讯地址
     */
    private String address;
    /**
     * 驾驶员手机号
     */
    private String phone;
    /**
     * 学历
     */
    private String education;
    /**
     * 婚姻状况
     */
    private String maritalStatus;
    /**
     * 外语能力
     *
     * 枚举 {@link TODO foreign_language_ability 对应的类}
     */
    private String languageSkill;
    /**
     * 是否专职驾驶员
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean isFulltime;
    /**
     * 紧急情况联系人
     */
    private String emergencyContact;
    /**
     * 紧急情况联系人电话
     */
    private String emergencyContactPhone;
    /**
     * 公司名称
     *
     * 枚举 {@link TODO edu_bg 对应的类}
     */
    private String companyName;
    /**
     * 从业类别
     *
     * 枚举 {@link TODO business_scope 对应的类}
     */
    private String employmentType;
    /**
     * 机动车驾驶证号
     */
    private String licenseNo;
    /**
     * 驾驶员资格证号
     */
    private String qualificationNo;
    /**
     * 初次领取驾驶证日期
     */
    private LocalDate firstLicenseDate;
    /**
     * 驾驶证有效期限起
     */
    private LocalDate licenseValidFrom;
    /**
     * 驾驶证有效期限止
     */
    private String licenseValidTo;
    /**
     * 准驾车型
     *
     * 枚举 {@link TODO permit_vehicle_type 对应的类}
     */
    private String licenseClass;
    /**
     * 网络预约出租汽车驾驶员证发证机构
     */
    private String onlineTaxiCertOrg;
    /**
     * 资格证发证日期
     */
    private LocalDate qualificationIssueDate;
    /**
     * 初次领取资格证日期
     */
    private LocalDate firstQualificationDate;
    /**
     * 资格证有效起始日期
     */
    private LocalDate qualificationValidFrom;
    /**
     * 资格证有效截止日期
     */
    private LocalDate qualificationValidTo;
    /**
     * 报备日期
     */
    private LocalDate recordDate;
    /**
     * 合同(或协议)有效期起
     */
    private LocalDate contractValidFrom;
    /**
     * 合同(或协议)有效期止
     */
    private LocalDate contractValidTo;
    /**
     * 驾驶证照片URL
     */
    private String licensePhotoUrl;
    /**
     * 驾驶资格证照片URL
     */
    private String qualificationPhotoUrl;
    /**
     * 身份证照片URL
     */
    private String idcardPhotoUrl;
    /**
     * 证件照URL
     */
    private String portraitPhotoUrl;
    /**
     * 状态（0正常 1停用）
     *
     * 枚举 {@link TODO common_status 对应的类}
     */
    private Integer status;

}