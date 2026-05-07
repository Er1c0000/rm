package top.rangming.nrv.module.bpm.service.copy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class BatchProcessCopyDTO {
    @NotEmpty(message = "流程定义ID列表不能为空")
    private List<String> processDefIds;
    @NotEmpty(message = "目标租户列表不能为空")
    private List<String> targetTenants;

    @Schema(description = "租户对应的管理员用户id，如165租户对应的用户dezhou  Id为167")
    private Integer contact_user_id;
}
