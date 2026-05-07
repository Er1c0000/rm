package top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 驾驶员信誉信息统计 DO
 *
 * @author adminRm01
 */
@TableName("t_stad_rated_driver")
@KeySequence("t_stad_rated_driver_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StadRatedDriverDO{

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 机动车驾驶证编号
     */
    private String licenseId;
    /**
     * 服务质量信誉等级
     */
    private Integer level;
    /**
     * 服务质量信誉考核日期
     */
    private Long testDate;
    /**
     * 服务质量信誉考核机构
     */
    private String testDepartment;
    /**
     * 预留字段
     */
    private String reserved;
    /**
     * 数据库插入时间
     */
    private LocalDateTime insertTime;
    /**
     * 数据库更新时间
     */
    private LocalDateTime modifyTime;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 上车位置行政区划编号
     */
    private Integer onArea;
    /**
     * 机动车驾驶员姓名
     */
    private String driverName;
    /**
     * 驾驶员资格证号
     */
    private String certificateNo;

}