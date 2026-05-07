package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 公司信息有无统计新增/修改 Request VO")
@Data
public class CompanyCompareUsccSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "958")
    private Long id;

    @Schema(description = "公司ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12975")
    @NotEmpty(message = "公司ID不能为空")
    private String companyId;

    @Schema(description = "公司名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "公司名称不能为空")
    private String companyName;

    @Schema(description = "比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））不能为空")
    private Integer resultCode;

    @Schema(description = "统一社会信用代码")
    private String uscc;

}