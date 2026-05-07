package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;

/**
 * 网约车平台公司运价信息 DO
 *
 * @author rena
 */
@TableName("base_info_company_fare")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailFareDO{

    /**
     * 运价ID
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 行政区划代码
     */
    private Integer address;
    /**
     * 运价类型编码
     */
    private String fareType;
    /**
     * 运价类型说明
     */
    private String fareTypeNote;
    /**
     * 运价有效期起
     */
    private Long fareValidOn;
    /**
     * 运价有效期止
     */
    private Long fareValidOff;
    /**
     * 起步价
     */
    private Double startFare;
    /**
     * 起步里程
     */
    private Double startMile;
    /**
     * 计程单价（按公里）
     */
    private Double unitPricePerMile;
    /**
     * 计时单价（按分钟）
     */
    private Double unitPricePerMinute;
    /**
     * 单程加价单价
     */
    private Double upPrice;
    /**
     * 单程加价里程
     */
    private Double upPriceStartMile;
    /**
     * 营运早高峰时间起
     */
    private String morningPeakTimeOn;
    /**
     * 营运早高峰时间止
     */
    private String morningPeakTimeOff;
    /**
     * 营运晚高峰时间起
     */
    private String eveningPeakTimeOn;
    /**
     * 营运晚高峰时间止
     */
    private String eveningPeakTimeOff;
    /**
     * 其他营运高峰时间起
     */
    private String otherPeakTimeOn;
    /**
     * 其他营运高峰时间止
     */
    private String otherPeakTimeOff;
    /**
     * 高峰时间单程加价单价
     */
    private Double peakUnitPrice;
    /**
     * 高峰时间单程加价里程
     */
    private Double peakPriceStartMile;
    /**
     * 低速计时加价（按分钟）
     */
    private Double lowSpeedPricePerMinute;
    /**
     * 夜间费（按公里）
     */
    private Double nightPricePerMile;
    /**
     * 夜间费（按分钟）
     */
    private Double nightPricePerMinute;
    /**
     * 其它加价金额
     */
    private Double otherPrice;
    /**
     * 状态（0：有效，1：失效）
     */
    private Integer state;
    /**
     * 操作标识（1：新增，2：更新，3：删除）
     */
    private Integer flag;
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