package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 网约车平台公司信息新增/修改 Request VO")
@Data
public class CompanyInfoSaveReqVO {

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18668")
    private Long id;

    @Schema(description = "公司名称", example = "芋艿")
    private String companyName;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "16457")
    @NotEmpty(message = "公司标识不能为空")
    private String companyId;

    @Schema(description = "统一社会信用代码")
    private String identifier;

    @Schema(description = "经营范围")
    private String businessScope;

    @Schema(description = "注册地行政区划代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "注册地行政区划代码不能为空")
    private Integer address;

    @Schema(description = "通讯地址")
    private String contactAddress;

    @Schema(description = "经营业户经济类型", example = "2")
    private String economicType;

    @Schema(description = "注册资本")
    private String regCapital;

    @Schema(description = "LegalName", example = "王五")
    private String legalName;

    @Schema(description = "法人代表身份证号", example = "3564")
    private String legalId;

    @Schema(description = "法人代表电话")
    private String legalPhone;

    @Schema(description = "法人代表身份证扫描件文件编号")
    private String legalPhoto;

    @Schema(description = "状态")
    private Integer state;

    @Schema(description = "操作标识")
    private Integer flag;

    @Schema(description = "保留字段")
    private String reserved;

    @Schema(description = "公司简称")
    private String companyNameAlias;

    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "是否许可(1许可、2未许可)")
    private Integer isAllow;

}