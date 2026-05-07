package top.rangming.nrv.module.nrv.admin.dal.dataobject.stad;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 平台驾驶员统计分析月 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_base_driver_info")
@KeySequence("t_stad_base_driver_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadBaseDriverInfoDO{

    /**
     * 主键
     */
    @TableId
    private Integer id;
    /**
     * 统计时间月
     */
    private Long showDate;
    /**
     * 所属地区
     */
    private String address;
    /**
     * 许可类型（3、所有驾驶员，5、许可驾驶员，8，未许可驾驶员）
     */
    private Integer type;
    /**
     * 所属公司
     */
    private String companyId;
    /**
     * 年龄大于等于18小于等于24数量
     */
    @TableField("age18_24_count")
    private Integer age1824Count;
    /**
     * 年龄大于等于25小于等于34数量
     */
    @TableField("age25_34_count")
    private Integer age2534Count;
    /**
     * 年龄大于等于35小于等于44数量
     */
    @TableField("age35_44_count")
    private Integer age3544Count;
    /**
     * 年龄大于等于45小于等于54数量
     */
    @TableField("age45_54_count")
    private Integer age4554Count;
    /**
     * 年龄大于等于55数量
     */
    @TableField("age55_count")
    private Integer age55Count;
    /**
     * 巡游车数量
     */
    private Integer taxiCount;
    /**
     * 非巡游车数量
     */
    private Integer noTaxiCount;
    /**
     * 男性数量
     */
    private Integer sexManCount;
    /**
     * 女性数量
     */
    private Integer sexWomanCount;
    /**
     * 驾驶员数量
     */
    private Integer driverCount;

}