package top.rangming.gs.dt169.dal.dataobject.qualityevaluation;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;

/**
 * 质量信誉考核 DO
 *
 * @author adminRm01
 */
@TableName("dt_quality_evaluation")
@KeySequence("dt_quality_evaluation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
//@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QualityEvaluationDO  {

    /**
     * 驾校简称
     */
    private String schoolShortName;
    /**
     * 月份
     */
    private String month;
    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 考试人数
     */
    private Integer numOfExaminer;
    /**
     * 合格人数
     */
    private Integer numOfPasser;
    /**
     * 合格率
     */
    private String passRate;
    /**
     * 科目类型
     */
    private String type;

    private Integer schoolId;

}