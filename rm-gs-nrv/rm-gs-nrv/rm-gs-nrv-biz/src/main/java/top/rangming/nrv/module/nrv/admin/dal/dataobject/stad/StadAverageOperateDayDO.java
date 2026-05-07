package top.rangming.nrv.module.nrv.admin.dal.dataobject.stad;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 网约车运营情况汇总日 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_run_day")
@KeySequence("t_stad_run_day_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadAverageOperateDayDO {
    /**
     * 主键
     */
    @TableId
    private Integer id;
    /**
     * 统计日期（形式：yyyyMM、yyyyMMdd）
     */
    private Long showDate;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 许可类型（2、所有车辆，3、所有驾驶员，4、车辆许可，5、驾驶员许可、6、双许可，7、车辆未许可，8、驾驶员未许可，9、双未许可）
     */
    private Integer type;
    /**
     * 日均接单0-5单数量
     */
    @TableField("order0_5")
    private Integer order05;
    /**
     * 日均接单5-10单数量
     */
    @TableField("order5_10")
    private Integer order510;
    /**
     * 日均接单10-15单数量
     */
    @TableField("order10_15")
    private Integer order1015;
    /**
     * 日均接单15-20单数量
     */
    @TableField("order15_20")
    private Integer order1520;
    /**
     * 日均接单20单以上数量
     */
    private Integer order20;
    /**
     * 日均收入0-100元数量
     */
    @TableField("money0_100")
    private Integer money0100;
    /**
     * 日均收入100-200元数量
     */
    @TableField("money100_200")
    private Integer money100200;
    /**
     * 日均收入200-300元数量
     */
    @TableField("money200_300")
    private Integer money200300;
    /**
     * 日均收入300-400元数量
     */
    @TableField("money300_400")
    private Integer money300400;
    /**
     * 日均收入400-500元数量
     */
    @TableField("money400_500")
    private Integer money400500;
    /**
     * 日均收入500元以上数量
     */
    @TableField("money500")
    private Integer money500;
    /**
     * 日均载客0-50公里数量
     */
    @TableField("mile0_50")
    private Integer mile050;
    /**
     * 日均载客50-100公里数量
     */
    @TableField("mile50_100")
    private Integer mile50100;
    /**
     * 日均载客100-150公里数量
     */
    @TableField("mile100_150")
    private Integer mile100150;
    /**
     * 日均载客150-200公里数量
     */
    @TableField("mile150_200")
    private Integer mile150200;
    /**
     * 日均载客200公里以上数量
     */
    private Integer mile200;
}