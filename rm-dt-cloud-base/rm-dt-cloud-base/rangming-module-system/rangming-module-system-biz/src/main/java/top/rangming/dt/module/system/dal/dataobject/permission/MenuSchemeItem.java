package top.rangming.dt.module.system.dal.dataobject.permission;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("system_menu_scheme_item")
public class MenuSchemeItem implements Serializable {

    @TableId(type = IdType.AUTO)
    @TableField(update = "false")
    private Long id;

    private Long menuSchemeId;

    private Long menuId;

    private String menuName;

    private Integer sort;

    private Long parentId;

    private Boolean visible;
}