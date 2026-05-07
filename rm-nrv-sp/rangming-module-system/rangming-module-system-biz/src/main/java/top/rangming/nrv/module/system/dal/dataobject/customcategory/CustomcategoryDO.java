package top.rangming.nrv.module.system.dal.dataobject.customcategory;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;

/**
 * 系统自定义分类 DO
 *
 * @author 陈厚来
 */
@TableName("system_customcategory")
@KeySequence("system_customcategory_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomcategoryDO extends BaseDO {

    /**
     * 自定义分类编号
     */
    @TableId
    private Long id;
    /**
     * 系统业务表编号
     *
     * 枚举 {@link TODO system_service_table 对应的类}
     */
    private Integer serviceTableId;
    /**
     * 分类名称
     */
    private String name;

}