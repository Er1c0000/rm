package top.rangming.nrv.module.nrv.admin.dal.dataobject.drivercredit;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 驾驶员信誉信息 DO
 *
 * @author adminRm01
 */
@TableName("rated_driver")
@Data
@TenantIgnore
public class DriverDO{

    /**
     * 信誉ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;

    @TableField(exist = false)
    private String companyName;

    /**
     * 机动车驾驶证号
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
     * 保留字段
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
     * 注册地行政区划编号
     */
    private Integer onArea;
    /**
     * 驾驶员姓名
     */
    private String driverName;

}