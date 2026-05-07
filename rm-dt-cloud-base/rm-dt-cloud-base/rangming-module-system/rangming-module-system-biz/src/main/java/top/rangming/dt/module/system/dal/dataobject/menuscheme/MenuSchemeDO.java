package top.rangming.dt.module.system.dal.dataobject.menuscheme;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 菜单方案 DO
 *
 * @author adminRm01
 */
@TableName("system_menu_scheme")
@KeySequence("system_menu_scheme_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class MenuSchemeDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 方案名称
     */
    private String schemeName;
    /**
     * 关联的租户套餐ID
     */
    private Long tenantPackageId;

}