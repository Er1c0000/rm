package top.rangming.nrv.module.bpm.service.copy.dto;

import lombok.Data;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class BatchFormCopyDTO {
    
    @NotEmpty(message = "表单ID列表不能为空")
    private List<Long> formIds;

    @NotEmpty(message = "目标租户列表不能为空")
    private List<String> targetTenants;
}
