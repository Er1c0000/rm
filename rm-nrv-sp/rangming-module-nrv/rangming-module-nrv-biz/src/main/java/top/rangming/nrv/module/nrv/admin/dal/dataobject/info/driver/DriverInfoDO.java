package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver;

import lombok.*;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 网约车驾驶员基本信息 DO
 *
 * @author adminRm01
 */
@TableName("base_info_driver")
@KeySequence("base_info_driver_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DriverInfoDO{

    /**
     * 从业人员id
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 公司标识
     */
    @TableField(exist = false)
    private String companyName;

    @TableField(exist = false)
    private String companyNameAlias;

    /**
     * 注册地行政区划
     */
    private Integer address;
    /**
     * 机动车驾驶员姓名
     */
    private String driverName;
    /**
     * 驾驶员手机号
     */
    private String driverPhone;
    /**
     * 驾驶员性别
     */
    private String driverGender;
    /**
     * 驾驶员出生日期
     */
    private Long driverBirthday;
    /**
     * 驾驶员国籍
     */
    private String driverNationality;
    /**
     * 驾驶员民族
     */
    private String driverNation;
    /**
     * 驾驶员婚姻状况
     */
    private String driverMaritalStatus;
    /**
     * 驾驶员外语能力
     */
    private String driverLanguageLevel;
    /**
     * 驾驶员学历
     */
    private String driverEducation;
    /**
     * 户口登记机关名称
     */
    private String driverCensus;
    /**
     * 户口住址或长住地址
     */
    private String driverAddress;
    /**
     * 驾驶员通讯地址
     */
    private String driverContactAddress;
    /**
     * 驾驶员照片文件编号
     */
    private String photoId;
    /**
     * 机动车驾驶证号
     */
    private String licenseId;
    /**
     * 机动车驾驶证扫描件文件编号
     */
    private String licensePhotoId;
    /**
     * 准驾车型
     */
    private String driverType;
    /**
     * 初次领取驾驶证日期
     */
    private Long getDriverLicenseDate;
    /**
     * 驾驶证有效期起
     */
    private Long driverLicenseOn;
    /**
     * 驾驶证有效期止
     */
    private Long driverLicenseOff;
    /**
     * 是否巡游出租汽车驾驶员
     */
    private Integer taxiDriver;
    /**
     * 网络预约出租汽车驾驶员资格证号
     */
    private String certificateNo;
    /**
     * 网络预约出租汽车驾驶员证发证机后
     */
    private String networkCarIssueOrganization;
    /**
     * 资格证发证日期
     */
    private Long networkCarIssueDate;
    /**
     * 初次领取资格证日期
     */
    private Long getNetworkCarProofDate;
    /**
     * 资格证有效起始日期
     */
    private Long networkCarProofOn;
    /**
     * 资格证有效截止日期
     */
    private Long networkCarProofOff;
    /**
     * 报备日期
     */
    private Long registerDate;
    /**
     * 是否专职驾驶员
     */
    private Integer fullTimeDriver;
    /**
     * 是否在驾驶员黑名单内
     */
    private Integer inDriverBlacklist;
    /**
     * 服务类型
     */
    private Integer commercialType;
    /**
     * 驾驶员合同（或协议）签署公司
     */
    private String contractCompany;
    /**
     * 合同（或协议）有效期起
     */
    private Long contractOn;
    /**
     * 合同（或协议）有效期止
     */
    private Long contractOff;
    /**
     * 紧急情况联系人
     */
    private String emergencyContact;
    /**
     * 紧急情况联系人电话
     */
    private String emergencyContactPhone;
    /**
     * 紧急情况联系人通讯地址
     */
    private String emergencyContactAddress;
    /**
     * 状态（0：有效，1：失效）
     */
    private Integer state;
    /**
     * 操作标识（1：新增，2：更新，3：删除）
     */
    private Integer flag;
    /**
     * 是否许可(1许可、2未许可)
     */
    private Integer isAllow;
    /**
     * 数据库更新时间
     */
    private Long updateTime;
    /**
     * 保留字段
     */
    private String reserved;
    /**
     * 数据库插入时间
     */
    private LocalDateTime insertTime;
    /**
     * 数据库更新时间
     */
    private LocalDateTime modifyTime;

}