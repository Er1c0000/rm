package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.util.Date;

/**
 * 网约车驾驶员培训信息 DO
 *
 * 对应表：base_info_driver_educate
 */
@TableName("base_info_driver_educate")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DriverEducateInfoDO {

    /**
     * 主键 ID
     */
    @TableId
    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

    @TableField(exist = false)
    private String companyName;

    /**
     * 注册地行政区划
     */
    private Integer address;

    /**
     * 机动车驾驶证号
     */
    private String licenseId;

    /**
     * 培训课程名称
     */
    private String courseName;

    /**
     * 培训课程日期（bigint 类型，通常为时间戳）
     */
    private Long courseDate;

    /**
     * 培训开始时间
     */
    private String startTime;

    /**
     * 培训结束时间
     */
    private String stopTime;

    /**
     * 培训时长
     */
    private Integer duration;

    /**
     * 操作标识（1：新增，2：更新，3：删除）
     */
    private Integer flag;

    /**
     * 更新时间（bigint 类型，时间戳）
     */
    private Long updateTime;

    /**
     * 保留字段
     */
    private String reserved;

    /**
     * 数据库插入时间
     */
    private Date insertTime;

    /**
     * 数据库更新时间
     */
    private Date modifyTime;
}
