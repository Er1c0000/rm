package top.rangming.dt.dt174.dal.dataobject.record;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("dt_teach_record")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeachRecordDO extends BaseDO {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 训机构编码
     */
    private String inscode;

    /**
     * 学员编码
     */
    private String stunum;

    /**
     * 训阶段，即1、2、3、4
     */
    private Integer subjectid;

    /**
     * 累计培训时长，单位：分钟
     */
    private Integer totalTime;

    /**
     * 初审有效时长，单位：分钟
     */
    private Integer examValidtime;

    /**
     * 复审有效时长，单位：分钟
     */
    private Integer reexamValidtime;

    /**
     * 终审有效时长，单位：分钟
     */
    private Integer lastexamValidtime;

    /**
     * 有效里程，单位:km
     */
    private BigDecimal validMileage;

    /**
     * 最近一次培训时间
     */
    private LocalDateTime lastTraintime;

    /**
     * 创建时间，即日志上传时间
     */
    private LocalDateTime createTime;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 更新人
     */
    private String updateBy;
}
