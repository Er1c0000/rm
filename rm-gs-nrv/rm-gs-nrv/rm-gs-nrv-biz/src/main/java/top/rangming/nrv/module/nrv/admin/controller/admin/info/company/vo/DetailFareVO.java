package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import lombok.Data;


/**
 * 网约车平台公司运价信息 VO
 *
 * @author rena
 */
@Data
public class DetailFareVO{

    /**
     * 运价ID
     */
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

}