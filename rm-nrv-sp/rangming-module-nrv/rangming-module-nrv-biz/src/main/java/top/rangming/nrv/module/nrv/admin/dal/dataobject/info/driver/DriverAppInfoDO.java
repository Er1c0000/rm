package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.util.Date;

@TableName("base_info_driver_app")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DriverAppInfoDO {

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

    @TableField(exist = false)
    private String companyNameAlias;

    /**
     * 注册地行政区划
     */
    private Integer address;

    /**
     * 机动车驾驶证号
     */
    private String licenseId;

    /**
     * 驾驶员手机号
     */
    private String driverPhone;

    /**
     * 手机运营商
     */
    private Integer netType;

    /**
     * 使用 APP 版本号
     */
    private String appVersion;

    /**
     * 使用地图类型
     */
    private Integer mapType;

    /**
     * 状态（0：有效，1：失效）
     */
    private Integer state;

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
