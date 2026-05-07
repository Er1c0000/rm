package com.dtsp.monitor.data.system.pub.Vo.student;

import com.baomidou.mybatisplus.annotation.TableField;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 学员合同信息对象 dt_student_contract
 * 
 * @author sh
 * @date 2024-09-17
 */
@Data
public class DtStudentContractQuery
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

    private String studentName;
    private String schoolname;
    private Integer busitype;
    private String idcard;
    private String traintype;
    private Integer status;
    private Long jurid;

    private List<Long> jurids;

    private List<Long> schoolids;

    @TableField(exist = false)
    private String district;
}
