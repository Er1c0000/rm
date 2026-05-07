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
 * tcp图片上传数据包对象 dt_photo_up_datas
 * 
 * @author sh
 * @date 2024-07-27
 */
@Data
@TableName("dt_photo_up_datas")
public class DtPhotoUpDatas extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 手机号 */
    @Excel(name = "手机号")
    private String mobileNo;

    /** 终端编号 */
    @Excel(name = "终端编号")
    private String terminalNo;

    /** 照片编号 */
    @Excel(name = "照片编号")
    private String photoNum;

    /** 照片编号 */
    @Excel(name = "照片编号")
    private Long fileId;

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
