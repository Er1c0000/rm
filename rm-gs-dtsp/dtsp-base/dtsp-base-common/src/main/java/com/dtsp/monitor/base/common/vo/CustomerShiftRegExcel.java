package com.dtsp.monitor.base.common.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 维修员班次关联表对象 t_repair_customer_shift_reg
 * 
 * @author sh
 * @date 2022-11-10
 */
@Data
public class CustomerShiftRegExcel implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 校区代码 */
    private Long areacode;

    private String areaname;

    /** 维修员id */
    private Long custid;

    private String repairname;

    private String tel;
    /** 排班日期（yyyy-mm-dd） */

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date shiftdate;

    /** 班次序号 */
    private Long shiftid;

    /** 状态：1-正常 2-请假 3-休假 4-无效 */
    private Long state;

    private String remark;

    private String id;

    private String result;

    private List<ShiftExcelVo> shifts;

}
