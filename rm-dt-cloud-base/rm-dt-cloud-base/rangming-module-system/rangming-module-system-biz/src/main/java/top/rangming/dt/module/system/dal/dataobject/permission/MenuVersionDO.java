package top.rangming.dt.module.system.dal.dataobject.permission;

import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@TableName(value = "system_menu_version", autoResultMap = true)
@KeySequence("system_menu_version_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@TenantIgnore
public class MenuVersionDO {

    @TableId
    private Long id;

    private String versionName;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<MenuSchemeItem> menu;

    private Long creator;

    private LocalDateTime createTime;

    private Long menuSchemeId;
}
