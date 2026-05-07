package top.rangming.nrv.module.system.dal.dataobject.permission;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("system_tenant_menu")
public class SystemTenantMenu implements Serializable {

    @TableId(type = IdType.AUTO)
    @TableField(update = "false")
    private Long id;

    private Long tenantId;

    private Long menuId;

    private String menuName;

    private Integer sort;

    private Long parentId;

    private Boolean visible;
}