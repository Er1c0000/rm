package top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 驾驶员信息新增/修改 Request VO")
@Data
public class AdlDriverSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4543")
    private Long id;

    @Schema(description = "身份证号", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456784198892856858")
    private String idcardNo;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "姓名不能为空")
    private String name;

    @Schema(description = "注册地行政区划代码")
    private Integer regionCode;

    @Schema(description = "国籍")
    private String nationality;

    @Schema(description = "民族")
    private String ethnicity;

    @Schema(description = "籍贯")
    private String nativePlace;

    @Schema(description = "驾驶员通讯地址")
    private String address;

    @Schema(description = "驾驶员手机号")
    private String phone;

    @Schema(description = "学历")
    private String education;

    @Schema(description = "婚姻状况", example = "1")
    private String maritalStatus;

    @Schema(description = "外语能力")
    private String languageSkill;

    @Schema(description = "是否专职驾驶员")
    private Boolean isFulltime;

    @Schema(description = "紧急情况联系人")
    private String emergencyContact;

    @Schema(description = "紧急情况联系人电话")
    private String emergencyContactPhone;

    @Schema(description = "公司名称", example = "张三")
    private String companyName;

    @Schema(description = "从业类别", example = "1")
    private String employmentType;

    @Schema(description = "机动车驾驶证号")
    private String licenseNo;

    @Schema(description = "驾驶员资格证号")
    private String qualificationNo;

    @Schema(description = "初次领取驾驶证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstLicenseDate;

    @Schema(description = "驾驶证有效期限起")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate licenseValidFrom;

    @Schema(description = "驾驶证有效期限止")
    private String licenseValidTo;

    @Schema(description = "准驾车型")
    private String licenseClass;

    @Schema(description = "网络预约出租汽车驾驶员证发证机构")
    private String onlineTaxiCertOrg;

    @Schema(description = "资格证发证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate qualificationIssueDate;

    @Schema(description = "初次领取资格证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstQualificationDate;

    @Schema(description = "资格证有效起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate qualificationValidFrom;

    @Schema(description = "资格证有效截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate qualificationValidTo;

    @Schema(description = "报备日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate recordDate;

    @Schema(description = "合同(或协议)有效期起")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate contractValidFrom;

    @Schema(description = "合同(或协议)有效期止")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate contractValidTo;

    @Schema(description = "驾驶证照片URL", example = "https://www.iocoder.cn")
    private String licensePhotoUrl;

    @Schema(description = "驾驶资格证照片URL", example = "https://www.iocoder.cn")
    private String qualificationPhotoUrl;

    @Schema(description = "身份证照片URL", example = "https://www.iocoder.cn")
    private String idcardPhotoUrl;

    @Schema(description = "证件照URL", example = "https://www.iocoder.cn")
    private String portraitPhotoUrl;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0正常 1停用）不能为空")
    private Integer status;

}