package top.rangming.dt.module.system.controller.admin.menuscheme.vo;

import lombok.Data;

import java.util.Set;

@Data
public class MenuSchemeAllocateVO {

    private Long schemeId;

    private Set<Long> tenantIds;
}
