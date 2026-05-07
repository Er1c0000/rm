package top.rangming.nrv.module.bpm.dal.dataobject.copy;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;
@Data
@TableName("bpm_copy_record") // 对应复制操作记录表
public class BpmCopyRecord {
    @TableId(type = IdType.AUTO)
    private Long id; // 记录ID，自增

    private Integer tenantId; // 来源租户ID（固定为tenant1）

    private Integer targetTenant; // 目标租户ID

    private String definitionType; // 定义类型：PROCESS-流程，FORM-表单

    private String definitionId; // 被复制的定义ID

    private String definitionName; // 被复制的定义名称

    private Date copyTime; // 复制时间

    private String operator; // 操作人用户名
}