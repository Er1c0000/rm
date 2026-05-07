package top.rangming.nrv.module.system.controller.admin.customcategory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import top.rangming.nrv.module.system.dal.dataobject.customcategory.CustomcategoryValueDO;

@Schema(description = "管理后台 - 系统自定义分类新增/修改 Request VO")
@Data
public class CustomcategorySaveReqVO {

    @Schema(description = "自定义分类编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "系统业务表编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "系统业务表编号不能为空")
    private Integer serviceTableId;

    @Schema(description = "分类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "支付方式")
    @NotEmpty(message = "分类名称不能为空")
    private String name;

}