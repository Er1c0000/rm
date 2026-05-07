package top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 网约车驾驶员基本信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DriverInfoPageReqVO extends PageParam {

    @Schema(description = "公司标识", example = "17121")
    private List<String> companyIds;

    private String companyName;

    @Schema(description = "注册地行政区划")
    private Integer address;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    private String driverName;

    @Schema(description = "驾驶员手机号")
    private String driverPhone;

    @Schema(description = "驾驶员性别")
    private String driverGender;

    @Schema(description = "驾驶员出生日期")
    private Long driverBirthday;

    @Schema(description = "驾驶员国籍")
    private String driverNationality;

    @Schema(description = "驾驶员民族")
    private String driverNation;

    @Schema(description = "驾驶员婚姻状况", example = "2")
    private String driverMaritalStatus;

    @Schema(description = "驾驶员外语能力")
    private String driverLanguageLevel;

    @Schema(description = "驾驶员学历")
    private String driverEducation;

    @Schema(description = "户口登记机关名称")
    private String driverCensus;

    @Schema(description = "户口住址或长住地址")
    private String driverAddress;

    @Schema(description = "驾驶员通讯地址")
    private String driverContactAddress;

    @Schema(description = "驾驶员照片文件编号", example = "3842")
    private String photoId;

    @Schema(description = "机动车驾驶证号", example = "12639")
    private String licenseId;

    @Schema(description = "机动车驾驶证扫描件文件编号", example = "18043")
    private String licensePhotoId;

    @Schema(description = "准驾车型", example = "2")
    private String driverType;

    @Schema(description = "初次领取驾驶证日期")
    private Long getDriverLicenseDate;

    @Schema(description = "驾驶证有效期起")
    private Long driverLicenseOn;

    @Schema(description = "驾驶证有效期止")
    private Long driverLicenseOff;

    @Schema(description = "是否巡游出租汽车驾驶员")
    private Integer taxiDriver;

    @Schema(description = "网络预约出租汽车驾驶员资格证号")
    private String certificateNo;

    @Schema(description = "网络预约出租汽车驾驶员证发证机后")
    private String networkCarIssueOrganization;

    @Schema(description = "资格证发证日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] networkCarIssueDate;

    @Schema(description = "初次领取资格证日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] getNetworkCarProofDate;

    @Schema(description = "资格证有效起始日期")
    private Long networkCarProofOn;

    @Schema(description = "资格证有效截止日期")
    private Long networkCarProofOff;

    @Schema(description = "报备日期")
    private Long registerDate;

    @Schema(description = "是否专职驾驶员")
    private Integer fullTimeDriver;

    @Schema(description = "是否在驾驶员黑名单内")
    private Integer inDriverBlacklist;

    @Schema(description = "服务类型", example = "2")
    private Integer commercialType;

    @Schema(description = "驾驶员合同（或协议）签署公司")
    private String contractCompany;

    @Schema(description = "合同（或协议）有效期起")
    private Long contractOn;

    @Schema(description = "合同（或协议）有效期止")
    private Long contractOff;

    @Schema(description = "紧急情况联系人")
    private String emergencyContact;

    @Schema(description = "紧急情况联系人电话")
    private String emergencyContactPhone;

    @Schema(description = "紧急情况联系人通讯地址")
    private String emergencyContactAddress;

    @Schema(description = "状态（0：有效，1：失效）")
    private Integer state;

    @Schema(description = "操作标识（1：新增，2：更新，3：删除）")
    private Integer flag;

    @Schema(description = "是否许可(1许可、2未许可)")
    private Integer isAllow;

    @Schema(description = "更新时间")
    private Long updateTime;

    @Schema(description = "保留字段")
    private String reserved;

}