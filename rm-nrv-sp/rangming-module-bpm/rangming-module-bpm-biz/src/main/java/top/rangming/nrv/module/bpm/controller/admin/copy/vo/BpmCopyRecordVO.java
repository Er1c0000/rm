package top.rangming.nrv.module.bpm.controller.admin.copy.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Schema(description = "管理后台 - 流程复制记录 Response VO")
@Data
public class BpmCopyRecordVO {

    @Schema(description = "记录ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "来源租户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "tenant1")
    private String tenant_Id;

    @Schema(description = "目标租户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "tenant2")
    private String targetTenant;

    @Schema(description = "PROCESS-流程，FORM-表单", requiredMode = Schema.RequiredMode.REQUIRED, example = "PROCESS")
    private String definitionType;

    @Schema(description = "被复制的定义ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "proc-def-001")
    private String definitionId;

    @Schema(description = "被复制的定义名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "请假流程")
    private String definitionName;

    @Schema(description = "复制时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private Date copyTime;

    @Schema(description = "操作人用户名", requiredMode = Schema.RequiredMode.REQUIRED, example = "admin")
    private String operator;

    @Schema(description = "来源租户名称", example = "主租户")
    private String sourceTenantName;

    @Schema(description = "目标租户名称", example = "上海分公司")
    private String targetTenantName;

}
