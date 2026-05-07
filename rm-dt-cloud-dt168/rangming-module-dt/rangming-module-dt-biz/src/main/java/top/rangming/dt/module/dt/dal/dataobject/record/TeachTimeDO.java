package top.rangming.dt.module.dt.dal.dataobject.record;

import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;

/**
 * 学员教学日志学时记录对象 dt_teach_time
 * 
 * @author sh
 * @date 2024-07-13
 */
@Data
@TableName("dt_teach_time")
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class TeachTimeDO extends BaseDO
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String recMin;//每分钟的编号
    /** 学时记录编号 */
    //@Excel(name = "学时记录编号")
    private String recnum;

    /** 阶段id */
    //@Excel(name = "阶段id")
    private Integer subjectid;

    /** 学员编号 */
    //@Excel(name = "学员编号")
    private String stunum;

    /** 教练员编号 */
    //@Excel(name = "教练员编号")
    private String coachnum;

    /** 课堂ID 标识学员的一次培训过程 */
   // @Excel(name = "课堂ID 标识学员的一次培训过程")
    private String classId;

    /** 课程编码 */
    //@Excel(name = "课程编码")
    private String subjcode;

    /** 状态 0:正常记录 1:异常记录 */
   // @Excel(name = "状态 0:正常记录 1:异常记录")
    private Long status;

    /** 上传类型 1自主上传 2应中心要求上传 */
    //@Excel(name = "上传类型 1自主上传 2应中心要求上传")
    private Long upType;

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

    /** 审核状态：0待审核 1审核成功 2审核不通过 */
    //@Excel(name = "审核状态：0待审核 1审核成功 2审核不通过")
    private Long checkStatus;

    /** 监管审核不合格原因 */
    //@Excel(name = "监管审核不合格原因")
    private String reason;
    private String remark;

    private Integer isResend;
    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
   // @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime checkedAt;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    //@Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deletedAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

}
