package top.rangming.nrv.module.nrv.admin.dal.dataobject.stad;

import lombok.Data;
import java.time.LocalDate;

/**
 * 月度营运数据统计DO
 */
@Data
public class StadMonthlyOperateDO {

    /**
     * 月份 (格式: yyyy-MM)
     */
    private String showMonth;

    /**
     * 年份
     */
    private Integer showYear;

    /**
     * 月份数字
     */
    private Integer showMonthNum;

    /**
     * 该月的天数
     */
    private Integer dayCount;

    /**
     * 月开始日期
     */
    private LocalDate monthStartDate;

    /**
     * 月结束日期
     */
    private LocalDate monthEndDate;

    // 收入区间字段 - 月平均值
    private Double money0100;        // 0-100元
    private Double money100200;      // 100-200元
    private Double money200300;      // 200-300元
    private Double money300400;      // 300-400元
    private Double money400500;      // 400-500元
    private Double money500;         // 500元以上

    // 订单区间字段 - 月平均值
    private Double order05;          // 0-5单
    private Double order510;         // 5-10单
    private Double order1015;        // 10-15单
    private Double order1520;        // 15-20单
    private Double order20;          // 20单以上

    // 里程区间字段 - 月平均值
    private Double mile050;          // 0-50公里
    private Double mile50100;        // 50-100公里
    private Double mile100150;       // 100-150公里
    private Double mile150200;       // 150-200公里
    private Double mile200;          // 200公里以上
}