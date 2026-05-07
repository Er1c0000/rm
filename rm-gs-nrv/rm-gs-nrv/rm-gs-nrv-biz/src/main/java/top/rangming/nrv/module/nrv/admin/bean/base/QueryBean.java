package top.rangming.nrv.module.nrv.admin.bean.base;

import cn.hutool.core.util.StrUtil;
import lombok.Data;

import java.io.Serializable;

@Data
public class QueryBean extends BaseQueryBean implements Serializable {

    private String licenseId;          // 驾驶证号
    private Integer year;              // 年份
    private Long startTime;            // 开始时间，格式 yyyyMMddHHmmss
    private Long endTime;              // 结束时间，格式 yyyyMMddHHmmss
    private String operatingId;        // 营运证号
    private String driverName;         // 驾驶员姓名
    private String vehicleNo;          // 车牌号
    private String cityDistractCode;   // 行政区划代码

    // --- 时间处理工具方法 ---

    /**
     * 设置开始时间（自动拼接 000000，表示当天开始）
     */
    public void setStartTime1(String time) {
        if (StrUtil.isNotBlank(time)) {
            this.startTime = parse(time + "000000");
        }
    }

    /**
     * 设置结束时间（自动拼接 235959，表示当天结束）
     */
    public void setEndTime1(String time) {
        if (StrUtil.isNotBlank(time)) {
            this.endTime = parse(time + "235959");
        }
    }

    /**
     * 将时间字符串转为 Long 类型，格式 yyyyMMddHHmmss
     */
    public static Long parse(String time) {
        if (StrUtil.isNotBlank(time)) {
            String item = time.replaceAll("-", "");
            try {
                return Long.parseLong(item);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    /**
     * 将已有的 startTime / endTime 转换成带时分秒的格式
     */
    public static <T extends QueryBean> void convertTime(T item) {
        if (item.getStartTime() != null) {
            item.setStartTime1(String.valueOf(item.getStartTime()));
        }
        if (item.getEndTime() != null) {
            item.setEndTime1(String.valueOf(item.getEndTime()));
        }
    }

    /**
     * 对查询条件进行过滤并转换
     */
    public static <T extends QueryBean> void filterAndConvertItem(T item) {
        filterCompanyId(item); // 应该是 BaseQueryBean 提供的静态工具方法
        convertTime(item);
    }
}
