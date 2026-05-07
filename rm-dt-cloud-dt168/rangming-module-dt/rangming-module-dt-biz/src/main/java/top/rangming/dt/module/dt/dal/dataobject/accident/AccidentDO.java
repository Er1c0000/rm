package top.rangming.dt.module.dt.dal.dataobject.accident;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 交通违法和事故 DO
 *
 * @author adminRm01
 */
@TableName("dt_accident")
@KeySequence("dt_accident_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
//@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class AccidentDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 学校简称
     */
    private String schoolShortName;
    /**
     * 三年总人数
     */
    private Integer numOfPeople;
    /**
     * 三年违法人数
     */
    private Integer numOfViolation;
    /**
     * 三年事故人数
     */
    private Integer numOfAccident;
    /**
     * 违法率
     */
    private String rateOfViolation;
    /**
     * 事故率
     */
    private String rateOfAccident;
    /**
     * 月份
     */
    private String month;

    private Integer schoolId;

}