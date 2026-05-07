package top.rangming.nrv.module.system.dal.dataobject.customcategory;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;

/**
 * 系统自定义分类值 DO
 *
 * @author 陈厚来
 */
@TableName("system_customcategory_value")
@KeySequence("system_customcategory_value_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomcategoryValueDO extends BaseDO {

    /**
     * 自定义分类值编号
     */
    @TableId
    private Long id;
    /**
     * 自定义分类编号
     */
    private Long customcategoryId;
    /**
     * 分类值名称
     */
    private String label;
    /**
     * 开启状态
     */
    private Integer status;

}