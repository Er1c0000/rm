package top.rangming.dt.module.dt.controller.admin.record.vo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Schema(description = "管理后台 -每分钟日志 Response VO")
@Data
@ToString(callSuper = true)
public class RecordTimeVO {


    /** 学时记录编号 */
    //@Excel(name = "学时记录编号")
    private String recnum;

    private String recMin;//每分钟编号
    /** 课程编码 */
    //@Excel(name = "课程编码")
    private String subjcode;

    /** 状态 0:正常记录 1:异常记录 */
    // @Excel(name = "状态 0:正常记录 1:异常记录")
    private Long status;



    /** 最大速度 1min内车辆达到的最大卫星定位速度，1/10km/h */
    //@Excel(name = "最大速度 1min内车辆达到的最大卫星定位速度，1/10km/h")
    private String maxspeed;

    /** 里程	车辆1min内行驶的总里程，1/10km */
    //@Excel(name = "里程	车辆1min内行驶的总里程，1/10km")
    private String mileage;

    /** 发动机转速 */
    // @Excel(name = "发动机转速")
    private Long engineSpeed;

    /** GPS地图纬度 */
    //@Excel(name = "GPS地图纬度")
    private Long latitude;

    /** GPS地图经度 */
    // @Excel(name = "GPS地图经度")
    private Long longitude;

    private String remark;

    private Integer isResend;

    /** 上报时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    // @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime checkedAt;

    /** 上传时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

}
