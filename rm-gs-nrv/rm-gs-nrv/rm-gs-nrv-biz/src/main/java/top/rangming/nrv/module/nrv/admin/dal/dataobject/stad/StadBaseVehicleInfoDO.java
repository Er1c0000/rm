package top.rangming.nrv.module.nrv.admin.dal.dataobject.stad;

import lombok.*;

import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 平台驾驶员统计分析月 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_base_vehicle_info")
@KeySequence("t_stad_base_vehicle_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadBaseVehicleInfoDO{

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
     * 许可类型（2、所有车辆，4、许可车辆，7、未许可车辆）
     */
    private Integer type;
    /**
     * 所属公司
     */
    private String companyId;
    /**
     * A燃料类型车的数量
     */
    @TableField("a_count")
    private Integer aCount;
    /**
     * E燃料类型车的数量
     */
    @TableField("e_count")
    private Integer eCount;
    /**
     * C燃料类型车的数量
     */
    @TableField("c_count")
    private Integer cCount;
    /**
     * O燃料类型车的数量
     */
    @TableField("o_count")
    private Integer oCount;
    /**
     * 其他燃料类型车的数量
     */
    @TableField("q_count")
    private Integer qCount;
    /**
     * 燃油车
     */
    private Integer fuelCount;
    /**
     * 新能源车
     */
    private Integer newEnergyCount;
    /**
     * 车龄一年以下
     */
    private Integer age0;
    /**
     * 车龄1年到2年
     */
    @TableField("age1_2")
    private Integer age12;
    /**
     * 车龄2年到3年
     */
    @TableField("age2_3")
    private Integer age23;
    /**
     * 车龄3年到4年
     */
    @TableField("age3_4")
    private Integer age34;
    /**
     * 车龄4年以上
     */
    private Integer age4;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}