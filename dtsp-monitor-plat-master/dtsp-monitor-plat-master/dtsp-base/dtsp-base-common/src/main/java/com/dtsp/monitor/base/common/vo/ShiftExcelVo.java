package com.dtsp.monitor.base.common.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

/**
 * 班次对象 t_repair_shift
 * 
 * @author sh
 * @date 2022-11-10
 */
@Data
@ToString
public class ShiftExcelVo implements Serializable
{
    private Long shiftid;

    private String shiftname;

    /** 状态：1-正常 2-请假 3-休假 4-无效 */
    private Long sstate;

    @JsonFormat(pattern = "HH:mm:ss")
    private String starttime;

    @JsonFormat(pattern = "HH:mm:ss")
    private String endtime;

    private Long hours;

    private Long custid;
}
