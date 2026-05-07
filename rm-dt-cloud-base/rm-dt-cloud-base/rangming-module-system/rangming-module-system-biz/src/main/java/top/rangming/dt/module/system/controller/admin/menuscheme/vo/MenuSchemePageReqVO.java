package top.rangming.dt.module.system.controller.admin.menuscheme.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import top.rangming.dt.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - 菜单方案分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MenuSchemePageReqVO extends PageParam {

    @Schema(description = "方案名称", example = "赵六")
    private String schemeName;

    @Schema(description = "关联的租户套餐ID", example = "19289")
    private Long tenantPackageId;

}