package top.rangming.dt.module.system.controller.admin.menuscheme.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 菜单方案新增/修改 Request VO")
@Data
public class MenuSchemeSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12259")
    private Long id;

    @Schema(description = "方案名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "方案名称不能为空")
    private String schemeName;

    @Schema(description = "关联的租户套餐ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19289")
    @NotNull(message = "关联的租户套餐ID不能为空")
    private Long tenantPackageId;

}