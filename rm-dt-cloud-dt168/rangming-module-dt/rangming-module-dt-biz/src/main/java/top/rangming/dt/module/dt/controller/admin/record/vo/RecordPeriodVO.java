package top.rangming.dt.module.dt.controller.admin.record.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 单个日志详情 Response VO")
public class RecordPeriodVO {
    //@Excel(name = "学员编号")
    private String stunum;

    /**
     * 教练员编号
     */
    //@Excel(name = "教练员编号")
    private String coachnum;

    /**
     * 教练名称
     */
    //@Excel(name = "教练名称")
    private String coachName;

    /**
     * 教练车编号
     */
    //@Excel(name = "教练车编号")
    private String carnum;

    /**
     * 车牌号码
     */
    // @Excel(name = "车牌号码")
    private String licnum;

    // @Excel(name = "电子教学日志编号")
    private String recnum;

    // @Excel(name = "课程编码")
    private String subjcode;

    //@Excel(name = "培训开始时间")
    private LocalDateTime starttime;

    /**
     * 培训结束时间
     */
    //@Excel(name = "培训结束时间")
    private LocalDateTime endtime;

    /**
     * 培训学时	单位：min
     */
    //@Excel(name = "培训学时(分钟)")
    private String duration;

    /**
     * 培训里程	单位：km，非实操时为0
     */
    //@Excel(name = "培训里程(公里)")
    private String mileage;

    /**
     * 培训平均速度	单位：km/h，非实操时为0
     */
    // @Excel(name = "培训平均速度")
    private String avevelocity;
    //@Excel(name = "监管审核有效里程(公里)")
    private String validMileage;
    //是否审核
    private Integer checkState;
}
