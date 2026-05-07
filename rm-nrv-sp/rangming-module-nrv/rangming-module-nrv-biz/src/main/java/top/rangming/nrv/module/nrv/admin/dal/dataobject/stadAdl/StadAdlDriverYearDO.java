package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 行政审批驾驶员年龄汇总 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_adl_driver_year")
@KeySequence("t_stad_adl_driver_year_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadAdlDriverYearDO{

    /**
     * 主键
     */
    @TableId
    private Integer id;
    /**
     * 按天
     */
    private Long showDate;
    /**
     * 18岁以下
     */
    @TableField("age0_17")
    private Integer age017;
    /**
     * 18到28岁
     */
    @TableField("age18_28")
    private Integer age1828;
    /**
     * 29到38岁
     */
    @TableField("age29_38")
    private Integer age2938;
    /**
     * 39到48岁
     */
    @TableField("age39_48")
    private Integer age3948;
    /**
     * 49到58岁
     */
    @TableField("age49_58")
    private Integer age4958;
    /**
     * 59岁以上
     */
    private Integer age59;

}