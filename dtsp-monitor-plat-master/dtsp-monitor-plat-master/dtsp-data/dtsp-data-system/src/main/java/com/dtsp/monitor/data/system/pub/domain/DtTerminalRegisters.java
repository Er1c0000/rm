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
 * tcp终端注册数据对象 dt_terminal_registers
 * 
 * @author sh
 * @date 2024-07-29
 */
@Data
@TableName("dt_terminal_registers")
public class DtTerminalRegisters extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 手机号 */
    @Excel(name = "手机号")
    private String mobileNo;

    /** 省id */
    @Excel(name = "省id")
    private String provinceId;

    /** 市id */
    @Excel(name = "市id")
    private String cityId;

    /** 制造商编码 */
    @Excel(name = "制造商编码")
    private String venderId;

    /** 型号 */
    @Excel(name = "型号")
    private String modelName;

    /** 序列号 */
    @Excel(name = "序列号")
    private String sn;

    /** imei号 */
    @Excel(name = "imei号")
    private String imei;

    /** 牌照颜色 */
    @Excel(name = "牌照颜色")
    private String plateColor;

    /** 牌照标志 */
    @Excel(name = "牌照标志")
    private String plateNo;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime createdAt;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime updatedAt;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deletedAt;

}
