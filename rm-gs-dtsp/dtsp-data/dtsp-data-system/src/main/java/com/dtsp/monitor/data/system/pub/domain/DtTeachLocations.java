package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 培训过程位置数据对象 dt_teach_locations
 * 
 * @author sh
 * @date 2024-07-27
 */
@Data
@TableName("dt_teach_locations")
public class DtTeachLocations extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 类型：0学时记录 1照片 2学员登录 3学员登出 4教练登录 5教练登出 */
    @Excel(name = "类型：0学时记录 1照片 2学员登录 3学员登出 4教练登录 5教练登出")
    private Long type;

    /** 终端编号 */
    @Excel(name = "终端编号")
    private String devnum;

    /** 学时记录编号 */
    @Excel(name = "学时记录编号")
    private String recnum;

    /** 学员编号 */
    @Excel(name = "学员编号")
    private String stunum;

    /** 标记：对应type字段所指表的主键 */
    @Excel(name = "标记：对应type字段所指表的主键")
    private String markId;

    /** 设备时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "设备时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deviceTime;

    /** 手机号 */
    @Excel(name = "手机号")
    private String mobileNo;

    /** 车牌号 */
    @Excel(name = "车牌号")
    private String plateNo;

    /** 报警标志 */
    @Excel(name = "报警标志")
    private Long warningMark;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    /** GPS地图纬度 */
    @Excel(name = "GPS地图纬度")
    private Long latitude;

    /** GPS地图经度 */
    @Excel(name = "GPS地图经度")
    private Long longitude;

    /** 行驶速度 */
    @Excel(name = "行驶速度")
    private Long driveSpeed;

    /** 卫星速度 */
    @Excel(name = "卫星速度")
    private Long starSpeed;

    /** 发动机转速 */
    @Excel(name = "发动机转速")
    private Long engineSpeed;

    /** 方向 */
    @Excel(name = "方向")
    private Long direction;

    /** 围栏ID */
    @Excel(name = "围栏ID")
    private Long mapFenceId;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deletedAt;

}
