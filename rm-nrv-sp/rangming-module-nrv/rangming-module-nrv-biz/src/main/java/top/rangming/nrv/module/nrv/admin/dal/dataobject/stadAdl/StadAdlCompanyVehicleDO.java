package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 平台许可车辆数汇总 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_adl_company_vehicle")
@KeySequence("t_stad_adl_company_vehicle_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadAdlCompanyVehicleDO{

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
     * 企业标识
     */
    private String companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 车辆数量
     */
    private Integer vehicleCount;

}