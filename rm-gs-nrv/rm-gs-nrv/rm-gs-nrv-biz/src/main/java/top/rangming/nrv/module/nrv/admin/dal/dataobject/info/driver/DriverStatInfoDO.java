package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;

@TableName("base_info_driver_stat")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DriverStatInfoDO {
    /**
     * 主键 ID
     */
    @TableId
    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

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
     * 统计周期
     */
    private Long cycle;

    /**
     * 完成订单次数
     */
    private Integer orderCount;

    /**
     * 交通违章次数
     */
    private Integer trafficViolationCount;

    /**
     * 被投诉次数
     */
    private Integer complainedCount;

    /**
     * 操作标识（1：新增，2：更新，3：删除）
     */
    private Integer flag;

    /**
     * 更新时间（时间戳）
     */
    private Long updateTime;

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
}
