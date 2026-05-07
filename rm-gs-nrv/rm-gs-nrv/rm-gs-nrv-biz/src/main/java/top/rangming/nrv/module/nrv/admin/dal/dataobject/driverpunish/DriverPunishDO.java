package top.rangming.nrv.module.nrv.admin.dal.dataobject.driverpunish;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 驾驶员处罚信息 DO
 *
 * @author adminRm01
 */
@TableName("rated_driver_punish")
@Data
@TenantIgnore
public class DriverPunishDO{

    /**
     * 处罚ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;


    @TableField(exist = false)
    private  String companyName;
    /**
     * 机动车驾驶证号
     */
    private String licenseId;
    /**
     * 处罚时间
     */
    private Long punishTime;
    /**
     * 处罚原因
     */
    private String punishReason;
    /**
     * 处罚结果
     */
    private String punishResult;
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