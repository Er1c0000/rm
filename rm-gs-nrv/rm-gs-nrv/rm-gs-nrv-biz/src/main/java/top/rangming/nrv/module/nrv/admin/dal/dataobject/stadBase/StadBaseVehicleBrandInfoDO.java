package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadBase;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 平台车辆品牌统计分析月 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_base_vehicle_brand_info")
@KeySequence("t_stad_base_vehicle_brand_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadBaseVehicleBrandInfoDO{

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
     * 车辆品牌名称
     */
    private String brandName;
    /**
     * 车辆品牌数量
     */
    private Integer brandCount;

}