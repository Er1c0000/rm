package top.rangming.dt.module.system.controller.admin.menuscheme.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 菜单方案 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MenuSchemeRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12259")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "方案名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("方案名称")
    private String schemeName;

    @Schema(description = "关联的租户套餐ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19289")
    @ExcelProperty("关联的租户套餐ID")
    private Long tenantPackageId;

}