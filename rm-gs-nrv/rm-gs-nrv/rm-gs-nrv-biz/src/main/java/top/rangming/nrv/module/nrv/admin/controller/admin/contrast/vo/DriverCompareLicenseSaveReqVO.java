package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 司机有无资格证统计新增/修改 Request VO")
@Data
public class DriverCompareLicenseSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24361")
    private Long id;

    @Schema(description = "驾驶证号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "驾驶证号不能为空")
    private String licenseNo;

    @Schema(description = "司机姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "司机姓名不能为空")
    private String driverName;

    @Schema(description = "比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））不能为空")
    private Integer resultCode;

    @Schema(description = "是否有资格证", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否有资格证不能为空")
    private Boolean hasQualification;

}