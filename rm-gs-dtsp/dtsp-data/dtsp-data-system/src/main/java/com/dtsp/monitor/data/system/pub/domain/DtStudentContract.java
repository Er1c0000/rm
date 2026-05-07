package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 学员合同信息对象 dt_student_contract
 * 
 * @author sh
 * @date 2024-09-17
 */
@Data
@TableName("dt_student_contract")
public class DtStudentContract extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 培训机构编号 */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 学员编号 */
    @Excel(name = "学员编号")
    private String stunum;

    /** 合同文件ID */
    @Excel(name = "合同文件ID")
    private String fileId;

    /** 合同文件网络地址 */
    @Excel(name = "合同文件网络地址")
    private String fileUrl;

    /** 合同生效日期：yyyyMMdd */
    @Excel(name = "合同生效日期：yyyyMMdd")
    private String effectiveDate;

    /** 合同过期日期：yyyyMMdd */
    @Excel(name = "合同过期日期：yyyyMMdd")
    private String expDate;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deletedAt;

    @TableField(exist = false)
    private String district;

}
