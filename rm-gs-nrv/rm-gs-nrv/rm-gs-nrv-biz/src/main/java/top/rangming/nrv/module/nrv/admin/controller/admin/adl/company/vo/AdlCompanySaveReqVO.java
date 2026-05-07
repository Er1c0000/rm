package top.rangming.nrv.module.nrv.admin.controller.admin.adl.company.vo;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 企业信息新增/修改 Request VO")
@Data
public class AdlCompanySaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6817")
    private Long id;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "企业名称不能为空")
    private String name;

    @Schema(description = "企业简称", example = "赵六")
    private String shortName;

    @Schema(description = "法人代表姓名", example = "芋艿")
    private String legalName;

    @Schema(description = "法人代表身份证号")
    private String legalIdcard;

    @Schema(description = "法人代表电话")
    private String legalPhone;

    @Schema(description = "统一社会信用代码")
    private String uscc;

    @Schema(description = "注册地行政区划代码")
    private Integer regionCode;

    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "注册资本（元）")
    private String regCapital;

    @Schema(description = "经营许可证号码")
    private String licenseNo;

    @Schema(description = "经营许可证颁发机构")
    private String licenseOrg;

    @Schema(description = "初次发证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstIssueDate;

    @Schema(description = "许可证有效起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;

    @Schema(description = "许可证有效截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;

    @Schema(description = "公司经营范围")
    private String businessScope;

    @Schema(description = "营业执照照片URL", example = "https://www.iocoder.cn")
    private String licenseUrl;

    @Schema(description = "道路运输许可证URL", example = "https://www.iocoder.cn")
    private String transLicenseUrl;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态（0正常 1停用）不能为空")
    private Integer status;

}