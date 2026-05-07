package top.rangming.dt.module.dt.dal.dataobject.evaluation;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 评价信息 DO
 *
 * @author adminRm01
 */
@TableName("dt_evaluation")
@KeySequence("dt_evaluation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
//@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class EvaluationDO  {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 培训机构名称
     */
    private String schoolName;
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 评价对象编号：教练员或培训机构编号
     */
    private String evalobject;
    /**
     * 评价对象类型  1:教练员  2:培训机构
     */
    private Integer type;
    /**
     * 总体满意度  	1:一星	2:二星	3:三星	4:四星	5:五星（最满意）
     */
    private Integer overall;
    /**
     * 培训部分	1:第一部分	2:第二部分	3:第三部分	4:第四部分
     */
    private Integer part;
    /**
     * 评价时间
     */
    private LocalDateTime evaluatetime;
    /**
     * 评价用语列表,英文逗号分隔
     */
    private String srvmanner;
    /**
     * 个性化评价
     */
    private String teachlevel;
    /**
     * 创建人
     */
    private String createBy;
    /**
     * 更新人
     */
    private String updateBy;

    private Integer tenantId;
    //数据库表中没有该字段
    @TableField(exist = false)
    private Integer daysEvaluationAfterSign;

    private String content;

    @TableField(exist = false)
    private String StudentName;

}