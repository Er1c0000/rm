package com.dtsp.monitor.data.system.pub.Vo.student;

import lombok.Data;

import java.io.Serializable;

@Data
public class DtSchoolStatusTotalVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 经营状态 */
    private String busistatus;

    /** 数量 */
    private String count;

}