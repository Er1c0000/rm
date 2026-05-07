package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 新增审批车辆品牌数量 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_adl_vehicle_brand")
@KeySequence("t_stad_adl_vehicle_brand_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadAdlVehicleBrandDO{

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
     * 品牌名称
     */
    private String brand;
    /**
     * 品牌数量
     */
    private Integer brandCount;

}